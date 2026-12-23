package com.fxd927.mekanismgeneticengineering.common.datagen.providers;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.tags.MGETags;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class MGEFluidTagsProvider extends FluidTagsProvider {

    public MGEFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MekanismGeneticEngineering.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        addToTag(MGETags.Fluids.METHANE, MGEFluids.METHANE);
        addToTag(MGETags.Fluids.CHLOROFORM, MGEFluids.CHLOROFORM);
        addToTag(MGETags.Fluids.PHENOL, MGEFluids.PHENOL);
    }

    /**
     * 止まっている液体と流れている液体の両方をタグに入れる（Mekanism の BaseTagProvider#addToTag と同じ）。
     */
    private void addToTag(TagKey<Fluid> tag, FluidRegistryObject<?, ?, ?, ?, ?> fluid) {
        tag(tag).add(fluid.get(), fluid.getFlowingFluid().get());
    }
}
