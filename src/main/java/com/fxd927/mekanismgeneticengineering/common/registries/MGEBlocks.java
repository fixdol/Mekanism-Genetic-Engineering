package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.component.MGEAttachedSideConfig;
import com.fxd927.mekanismgeneticengineering.common.config.MGEConfig;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.NuclearAcidCentrifugeRecipeCache;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.StructuralRestorationRecipeCache;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityDropsReproducer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityGeneAnalyzer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityNuclearAcidCentrifuge;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityStructuralRestorationSynthesisMachine;
import mekanism.common.block.prefab.BlockTile;
import mekanism.common.block.prefab.BlockTile.BlockTileModel;
import mekanism.common.component.component.AttachedEjector;
import mekanism.common.component.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.component.containers.energy.EnergyContainerBuilder;
import mekanism.common.component.containers.item.ItemSlotsBuilder;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.config.MekanismConfig;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.item.block.MekanismBlockItem;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.resource.BlockResourceInfo;

/**
 * ブロックの登録。アイテム（手に持った機械）の中身の入れ物も、機械と同じ並びで登録する。
 * 1.21.1 版の MGEChemicalTanksBuilder / MGEItemSlotsBuilder は、10.8 の Mekanism 版がこのmodのレシピも受け付けるようになったので不要になった。
 */
public class MGEBlocks {

    private MGEBlocks() {
    }

    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(MekanismGeneticEngineering.MODID);

    public static final BlockRegistryObject<BlockTileModel<TileEntityNuclearAcidCentrifuge, Machine<TileEntityNuclearAcidCentrifuge>>, MekanismBlockItem> NUCLEAR_ACID_CENTRIFUGE =
          BLOCKS.register("nuclear_acid_centrifuge", properties -> new BlockTileModel<>(MGEBlockTypes.NUCLEAR_ACID_CENTRIFUGE, BlockTile.defaultProperties(properties).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                (block, properties) -> new MekanismBlockItem(block, properties
                      .component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)
                      .component(MekanismDataComponents.SIDE_CONFIG, MGEAttachedSideConfig.NUCLEAR_ACID_CENTRIFUGE)
                )
          ).forItemHolder(holder -> holder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                      .addBasic(TileEntityNuclearAcidCentrifuge.MAX_CHEMICAL, MGERecipeType.NUCLEAR_ACID_CENTRIFUGE, NuclearAcidCentrifugeRecipeCache::containsChemicalInput)
                      .addBasic(TileEntityNuclearAcidCentrifuge.MAX_CHEMICAL, MGERecipeType.NUCLEAR_ACID_CENTRIFUGE, NuclearAcidCentrifugeRecipeCache::containsChemicalInput)
                      .addBasic(TileEntityNuclearAcidCentrifuge.MAX_CHEMICAL)
                      .build()
                ).addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                      //機械側のスロットと同じ並び：アイテム入力、出力タンクから抜くスロット、エネルギー
                      .addInput(MGERecipeType.NUCLEAR_ACID_CENTRIFUGE, NuclearAcidCentrifugeRecipeCache::containsItemInput)
                      .addChemicalDrainSlot(2)
                      .addEnergy()
                      .build()
                ).addAttachedContainerCapabilities(ContainerType.ENERGY, () -> EnergyContainerBuilder.upgradeableUsageStorageCreator(MGEBlockTypes.NUCLEAR_ACID_CENTRIFUGE, false),
                      MGEConfig.usage, MekanismConfig.gear)
          );

    public static final BlockRegistryObject<BlockTileModel<TileEntityGeneAnalyzer, Machine<TileEntityGeneAnalyzer>>, MekanismBlockItem> GENE_ANALYZER =
          BLOCKS.register("gene_analyzer", properties -> new BlockTileModel<>(MGEBlockTypes.GENE_ANALYZER, BlockTile.defaultProperties(properties).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                (block, properties) -> new MekanismBlockItem(block, properties
                      .component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)
                      .component(MekanismDataComponents.SIDE_CONFIG, MGEAttachedSideConfig.GENE_ANALYZER)
                )
          ).forItemHolder(holder -> holder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                      .addBasic(TileEntityGeneAnalyzer.MAX_CHEMICAL, MGERecipeType.GENE_ANALYSIS, SingleChemical::containsInput)
                      .addBasic(TileEntityGeneAnalyzer.MAX_CHEMICAL)
                      .addBasic(TileEntityGeneAnalyzer.MAX_CHEMICAL)
                      .addBasic(TileEntityGeneAnalyzer.MAX_CHEMICAL)
                      .build()
                ).addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                      //機械側のスロットと同じ並び：入力タンクに入れるスロット、エネルギー
                      .addChemicalFillSlot(0)
                      .addEnergy()
                      .build()
                ).addAttachedContainerCapabilities(ContainerType.ENERGY, () -> EnergyContainerBuilder.upgradeableUsageStorageCreator(MGEBlockTypes.GENE_ANALYZER, false),
                      MGEConfig.usage, MekanismConfig.gear)
          );

    public static final BlockRegistryObject<BlockTileModel<TileEntityStructuralRestorationSynthesisMachine, Machine<TileEntityStructuralRestorationSynthesisMachine>>, MekanismBlockItem> STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE =
          BLOCKS.register("structural_restoration_synthesis_machine", properties -> new BlockTileModel<>(MGEBlockTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE,
                      BlockTile.defaultProperties(properties).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                (block, properties) -> new MekanismBlockItem(block, properties
                      .component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)
                      .component(MekanismDataComponents.SIDE_CONFIG, MGEAttachedSideConfig.STRUCTURAL_RESTORATION_SYNTHESIS)
                )
          ).forItemHolder(holder -> holder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                      .addBasic(TileEntityStructuralRestorationSynthesisMachine.MAX_CHEMICAL, MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS, StructuralRestorationRecipeCache::containsInput)
                      .addBasic(TileEntityStructuralRestorationSynthesisMachine.MAX_CHEMICAL, MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS, StructuralRestorationRecipeCache::containsInput)
                      .addBasic(TileEntityStructuralRestorationSynthesisMachine.MAX_CHEMICAL, MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS, StructuralRestorationRecipeCache::containsInput)
                      .addBasic(TileEntityStructuralRestorationSynthesisMachine.MAX_CHEMICAL)
                      .build()
                ).addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                      //機械側のスロットと同じ並び：出力タンクから抜くスロット、エネルギー
                      .addChemicalDrainSlot(3)
                      .addEnergy()
                      .build()
                ).addAttachedContainerCapabilities(ContainerType.ENERGY, () -> EnergyContainerBuilder.upgradeableUsageStorageCreator(MGEBlockTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, false),
                      MGEConfig.usage, MekanismConfig.gear)
          );

    public static final BlockRegistryObject<BlockTileModel<TileEntityDropsReproducer, Machine<TileEntityDropsReproducer>>, MekanismBlockItem> DROPS_REPRODUCER =
          BLOCKS.register("drops_reproducer", properties -> new BlockTileModel<>(MGEBlockTypes.DROPS_REPRODUCER, BlockTile.defaultProperties(properties).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                (block, properties) -> new MekanismBlockItem(block, properties
                      .component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)
                      .component(MekanismDataComponents.SIDE_CONFIG, MGEAttachedSideConfig.DROPS_REPRODUCTION)
                )
          ).forItemHolder(holder -> holder
                .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                      //機械側のタンクは DNA の入力タンク1つだけ
                      .addBasic(TileEntityDropsReproducer.MAX_CHEMICAL, MGERecipeType.DROPS_REPRODUCTION, SingleChemical::containsInput)
                      .build()
                ).addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder()
                      //機械側のスロットと同じ並び：入力タンクに入れるスロット、出力3つ、エネルギー
                      .addChemicalFillSlot(0)
                      .addOutput(3)
                      .addEnergy()
                      .build()
                ).addAttachedContainerCapabilities(ContainerType.ENERGY, () -> EnergyContainerBuilder.upgradeableUsageStorageCreator(MGEBlockTypes.DROPS_REPRODUCER, false),
                      MGEConfig.usage, MekanismConfig.gear)
          );
}
