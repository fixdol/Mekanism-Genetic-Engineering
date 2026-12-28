package com.fxd927.mekanismgeneticengineering.common.datagen.loot;

import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import java.util.Collections;
import java.util.Set;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.registries.MekanismDataComponents;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootContext.BlockEntityTarget;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class MGEBlockLootTables extends BlockLootSubProvider {

    private final Set<Block> knownBlocks = new ReferenceOpenHashSet<>();

    public MGEBlockLootTables(LootTableSubProvider.Context context) {
        super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {
        dropSelfWithContents(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE);
        dropSelfWithContents(MGEBlocks.GENE_ANALYZER);
        dropSelfWithContents(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE);
        dropSelfWithContents(MGEBlocks.DROPS_REPRODUCER);
    }

    private void dropSelfWithContents(BlockRegistryObject<?, ?> machine) {
        Block block = machine.value();
        add(block, LootTable.lootTable().withPool(LootPool.lootPool()
              .name("main")
              .setRolls(ContextIntProviders.exactly(1))
              .add(LootItem.lootTableItem(block)
                    .apply(CopyNameFunction.copyName(BlockEntityTarget.BLOCK_ENTITY))
                    .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(BlockEntityTarget.BLOCK_ENTITY.contextParam())
                          .include(MekanismDataComponents.EJECTOR.get())
                          .include(MekanismDataComponents.OWNER.get())
                          .include(MekanismDataComponents.REDSTONE_CONTROL.get())
                          .include(MekanismDataComponents.SECURITY.get())
                          .include(MekanismDataComponents.SIDE_CONFIG.get())
                          .include(MekanismDataComponents.UPGRADES.get())
                          .include(ContainerType.ENERGY.getComponentType().get())
                          .include(ContainerType.ITEM.getComponentType().get())
                          .include(ContainerType.CHEMICAL.getComponentType().get())
                    )
              )
        ));
    }

    @Override
    protected void add(Block block, LootTable.Builder table) {
        super.add(block, table);
        knownBlocks.add(block);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return knownBlocks;
    }
}
