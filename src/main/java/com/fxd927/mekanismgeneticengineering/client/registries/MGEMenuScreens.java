package com.fxd927.mekanismgeneticengineering.client.registries;

import com.fxd927.mekanismgeneticengineering.client.gui.GuiDropsReproducer;
import com.fxd927.mekanismgeneticengineering.client.gui.GuiGeneAnalyzer;
import com.fxd927.mekanismgeneticengineering.client.gui.GuiNuclearAcidCentrifuge;
import com.fxd927.mekanismgeneticengineering.client.gui.GuiStructuralRestorationSynthesisMachine;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEContainerTypes;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityDropsReproducer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityGeneAnalyzer;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityNuclearAcidCentrifuge;
import com.fxd927.mekanismgeneticengineering.common.tile.machine.TileEntityStructuralRestorationSynthesisMachine;
import mekanism.client.registration.MenuScreenDeferredRegister;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.registration.MekanismDeferredHolder;
import net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor;

public class MGEMenuScreens {

    private MGEMenuScreens() {
    }

    public static final MenuScreenDeferredRegister SCREENS = new MenuScreenDeferredRegister(MekanismGeneticEngineering.MODID);

    public static final MekanismDeferredHolder<ScreenConstructor<?, ?>, ScreenConstructor<MekanismTileContainer<TileEntityNuclearAcidCentrifuge>, GuiNuclearAcidCentrifuge>> NUCLEAR_ACID_CENTRIFUGE =
          SCREENS.register(MGEContainerTypes.NUCLEAR_ACID_CENTRIFUGE, GuiNuclearAcidCentrifuge::new);
    public static final MekanismDeferredHolder<ScreenConstructor<?, ?>, ScreenConstructor<MekanismTileContainer<TileEntityGeneAnalyzer>, GuiGeneAnalyzer>> GENE_ANALYZER =
          SCREENS.register(MGEContainerTypes.GENE_ANALYZER, GuiGeneAnalyzer::new);
    public static final MekanismDeferredHolder<ScreenConstructor<?, ?>, ScreenConstructor<MekanismTileContainer<TileEntityStructuralRestorationSynthesisMachine>, GuiStructuralRestorationSynthesisMachine>> STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE =
          SCREENS.register(MGEContainerTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, GuiStructuralRestorationSynthesisMachine::new);
    public static final MekanismDeferredHolder<ScreenConstructor<?, ?>, ScreenConstructor<MekanismTileContainer<TileEntityDropsReproducer>, GuiDropsReproducer>> DROPS_REPRODUCER =
          SCREENS.register(MGEContainerTypes.DROPS_REPRODUCER, GuiDropsReproducer::new);
}
