package com.fxd927.mekanismgeneticengineering.common.datagen.providers;

import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.base.TileEntityUpdateable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MGEBlockLootTables extends BlockLootSubProvider {
    protected MGEBlockLootTables(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {
        for (Block block : getKnownBlocks()) {
            dropSelfWithContents(block);
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return List.of(
                MGEBlocks.DROPS_REPRODUCER.get(),
                MGEBlocks.NUCLEAR_ACID_CENTRIFUGE.get(),
                MGEBlocks.GENE_ANALYZER.get(),
                MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.get());
    }

    /**
     * Mekanism の BaseBlockLootTables#dropSelfWithContents と同じ。
     * 壊したときに、機械の中身（アイテム・ケミカル・エネルギー）、アップグレード、サイド設定、セキュリティなどを
     * 落ちたアイテムに写す。これがないと、壊した時点で中身が全部消える。
     */
    private void dropSelfWithContents(Block block) {
        CopyComponentsFunction.Builder componentsBuilder = CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY);
        boolean hasComponents = false;
        //アイテムやケミカルが入っている機械は、爆発で壊れても消えないようにする（Mekanism と同じ）
        boolean hasContents = false;
        ItemStack stack = new ItemStack(block);
        LootPoolSingletonContainer.Builder<?> itemLootPool = LootItem.lootTableItem(block);

        BlockEntity tile = block instanceof EntityBlock entityBlock ? entityBlock.newBlockEntity(BlockPos.ZERO, block.defaultBlockState()) : null;
        if (tile instanceof TileEntityUpdateable updateable) {
            //アップグレード・サイド設定・セキュリティ・リダストーン設定など
            List<DataComponentType<?>> components = new ArrayList<>(updateable.getRemapEntries());
            //中身（アイテム・ケミカルなど）は下で数を確かめてから入れる
            Set<DataComponentType<?>> skipTypes = ContainerType.TYPES.stream().map(type -> type.getComponentType().get()).collect(Collectors.toSet());
            components.sort(Comparator.comparing(BuiltInRegistries.DATA_COMPONENT_TYPE::getKey, ResourceLocation::compareNamespaced));
            for (DataComponentType<?> component : components) {
                if (!skipTypes.contains(component)) {
                    componentsBuilder.include(component);
                    hasComponents = true;
                }
            }
        }
        if (tile instanceof TileEntityMekanism tileEntity) {
            if (tileEntity.isNameable()) {
                itemLootPool.apply(CopyNameFunction.copyName(CopyNameFunction.NameSource.BLOCK_ENTITY));
            }
            for (ContainerType<?, ?, ?> type : ContainerType.TYPES) {
                List<?> containers = tileEntity.persists(type) ? type.getContainers(tileEntity) : Collections.emptyList();
                if (containers.isEmpty()) {
                    continue;
                }
                int attachmentContainers = type.getContainerCount(stack);
                if (attachmentContainers == 0) {
                    //アイテム側にこの種類の入れ物が無いので写さない（Mekanism も同じく飛ばす）
                    continue;
                } else if (containers.size() != attachmentContainers) {
                    //機械とアイテムで入れ物の数が違うと、中身がずれて写されるので、datagen を止めて知らせる
                    throw new IllegalStateException("Container type " + type.getComponentName() + ": block " + BuiltInRegistries.BLOCK.getKey(block)
                            + " has " + containers.size() + " containers but its item has " + attachmentContainers + ". Fix the attachments in MGEBlocks.");
                }
                componentsBuilder.include(type.getComponentType().get());
                hasComponents = true;
                if (type != ContainerType.ENERGY && type != ContainerType.HEAT) {
                    hasContents = true;
                }
            }
        }
        if (hasComponents) {
            itemLootPool.apply(componentsBuilder);
        }
        LootPool.Builder pool = LootPool.lootPool()
                .name("main")
                .setRolls(ConstantValue.exactly(1))
                .add(itemLootPool);
        if (!hasContents) {
            pool.when(ExplosionCondition.survivesExplosion());
        }
        add(block, LootTable.lootTable().withPool(pool));
    }
}
