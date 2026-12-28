package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MGELang;
import com.fxd927.mekanismgeneticengineering.common.config.MGEConfig;
import com.fxd927.mekanismgeneticengineering.common.content.blocktype.MGEBlockShapes;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityDropsReproducer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityGeneAnalyzer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityNuclearAcidCentrifuge;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityStructuralRestorationSynthesisMachine;
import mekanism.common.block.attribute.AttributeHasBounding;
import mekanism.common.block.attribute.AttributeUpgradeSupport;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.content.blocktype.Machine.MachineBuilder;
import mekanism.common.lib.transmitter.TransmissionType;
import net.minecraft.world.level.block.Block;

/**
 * 機械の性質（GUI・電力・面の設定・形など）。1.21.1 版の MGEMachine は Mekanism の Machine と同じ中身だったので、Machine を直接使う。
 */
public class MGEBlockTypes {

    private MGEBlockTypes() {
    }

    public static final Machine<TileEntityNuclearAcidCentrifuge> NUCLEAR_ACID_CENTRIFUGE = MachineBuilder
          .createMachine(() -> MGETileEntityTypes.NUCLEAR_ACID_CENTRIFUGE, MGELang.DESCRIPTION_NUCLEAR_ACID_CENTRIFUGE)
          .withGui(() -> MGEContainerTypes.NUCLEAR_ACID_CENTRIFUGE)
          .withEnergyUsage(MGEConfig.usage.nuclearAcidCentrifuge, TileEntityNuclearAcidCentrifuge.BASE_TICKS_REQUIRED)
          .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
          .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ITEM, TransmissionType.ENERGY)
          .withCustomShape(MGEBlockShapes.NUCLEAR_ACID_CENTRIFUGE).withFullBlockInteraction()
          .withComputerSupport("nuclearAcidCentrifuge")
          .build();

    public static final Machine<TileEntityGeneAnalyzer> GENE_ANALYZER = MachineBuilder
          .createMachine(() -> MGETileEntityTypes.GENE_ANALYZER, MGELang.DESCRIPTION_GENE_ANALYSIS)
          .withGui(() -> MGEContainerTypes.GENE_ANALYZER)
          .withEnergyUsage(MGEConfig.usage.geneAnalyzer, TileEntityGeneAnalyzer.BASE_TICKS_REQUIRED)
          .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
          .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ITEM, TransmissionType.ENERGY)
          .withComputerSupport("geneAnalyzer")
          .build();

    public static final Machine<TileEntityStructuralRestorationSynthesisMachine> STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE = MachineBuilder
          .createMachine(() -> MGETileEntityTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, MGELang.DESCRIPTION_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE)
          .withGui(() -> MGEContainerTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE)
          .withEnergyUsage(MGEConfig.usage.structuralRestorationSynthesisMachine, TileEntityStructuralRestorationSynthesisMachine.BASE_TICKS_REQUIRED)
          .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
          .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ITEM, TransmissionType.ENERGY)
          .withCustomShape(MGEBlockShapes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE).withFullBlockInteraction()
          .withComputerSupport("structuralRestorationSynthesis")
          .build();

    public static final Machine<TileEntityDropsReproducer> DROPS_REPRODUCER = MachineBuilder
          .createMachine(() -> MGETileEntityTypes.DROPS_REPRODUCER, MGELang.DESCRIPTION_DROP_REPRODUCER)
          .withGui(() -> MGEContainerTypes.DROPS_REPRODUCER)
          .withEnergyUsage(MGEConfig.usage.dropsReproducer, TileEntityDropsReproducer.BASE_TICKS_REQUIRED)
          .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
          .withSideConfig(TransmissionType.CHEMICAL, TransmissionType.ITEM, TransmissionType.ENERGY)
          //2ブロックの高さ。クリックの判定は上下2マス分の箱にする（Mekanism の同位体遠心分離機と同じ）
          .withCustomShape(MGEBlockShapes.DROPS_REPRODUCER, Block.box(0, 0, 0, 16, 32, 16))
          .with(AttributeHasBounding.ABOVE_ONLY)
          .withComputerSupport("dropsReproducer")
          .build();
}
