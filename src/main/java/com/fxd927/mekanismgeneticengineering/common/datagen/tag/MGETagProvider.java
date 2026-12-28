package com.fxd927.mekanismgeneticengineering.common.datagen.tag;

import com.fxd927.mekanismgeneticengineering.common.MGETags;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.Tags;

public class MGETagProvider implements DataProvider {

    private final Map<ResourceKey<? extends Registry<?>>, Map<TagKey<?>, TagBuilder>> tagsByRegistry = new LinkedHashMap<>();
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;
    private final PackOutput output;

    public MGETagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.output = output;
        this.lookupProvider = lookupProvider;
    }

    @Override
    public String getName() {
        return "Tags: " + MekanismGeneticEngineering.MODID;
    }

    protected void registerTags() {
        add(BlockTags.MINEABLE_WITH_PICKAXE, MGEBlocks.NUCLEAR_ACID_CENTRIFUGE, MGEBlocks.GENE_ANALYZER,
              MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, MGEBlocks.DROPS_REPRODUCER);
        add(BlockTags.NEEDS_IRON_TOOL, MGEBlocks.NUCLEAR_ACID_CENTRIFUGE, MGEBlocks.GENE_ANALYZER,
              MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, MGEBlocks.DROPS_REPRODUCER);
        addFluid(MGETags.Fluids.METHANE, MGEFluids.METHANE);
        addFluid(MGETags.Fluids.CHLOROFORM, MGEFluids.CHLOROFORM);
        addFluid(MGETags.Fluids.PHENOL, MGEFluids.PHENOL);
        for (Holder<Block> block : MGEFluids.FLUIDS.getBlockEntries()) {
            add(BlockTags.REPLACEABLE, block);
        }
    }

    private void addFluid(TagKey<Fluid> tag, FluidRegistryObject<?, ?, ?> fluid) {
        add(tag, fluid);
        add(ItemTags.create(Tags.Items.BUCKETS.location().withSuffix("/" + fluid.getId().getPath())), fluid.getBucket());
    }

    @SafeVarargs
    private <TYPE> void add(TagKey<TYPE> tag, Holder<? extends TYPE>... values) {
        TagBuilder builder = tagsByRegistry.computeIfAbsent(tag.registry(), k -> new LinkedHashMap<>())
              .computeIfAbsent(tag, k -> TagBuilder.create());
        for (Holder<? extends TYPE> value : values) {
            builder.addElement(id(value));
        }
    }

    private static Identifier id(Holder<?> holder) {
        return holder.unwrapKey().orElseThrow().identifier();
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        return lookupProvider.thenCompose(lookup -> {
            tagsByRegistry.clear();
            registerTags();
            List<CompletableFuture<?>> futures = new ArrayList<>();
            for (Map.Entry<ResourceKey<? extends Registry<?>>, Map<TagKey<?>, TagBuilder>> entry : tagsByRegistry.entrySet()) {
                futures.add(createTagsProvider(entry.getKey(), entry.getValue()).run(cache));
            }
            return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
        });
    }

    @SuppressWarnings("unchecked")
    private <TYPE> TagsProvider<TYPE> createTagsProvider(ResourceKey<?> registry, Map<TagKey<?>, TagBuilder> tags) {
        return new TagsProvider<>(output, (ResourceKey<? extends Registry<TYPE>>) registry, lookupProvider) {
            @Override
            protected void addTags(HolderLookup.Provider provider) {
                for (Map.Entry<TagKey<?>, TagBuilder> tag : tags.entrySet()) {
                    builders.put(tag.getKey().location(), tag.getValue());
                }
            }
        };
    }
}
