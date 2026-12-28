package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MGELang;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import mekanism.common.registries.MekanismCreativeTabs;
import net.minecraft.world.item.CreativeModeTab;

public class MGECreativeTabs {

    private MGECreativeTabs() {
    }

    public static final CreativeTabDeferredRegister CREATIVE_TABS = new CreativeTabDeferredRegister(MekanismGeneticEngineering.MODID);

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MEKANISM_GENETIC_ENGINEERING = CREATIVE_TABS.registerMain(MGELang.MEKANISM_GENETIC_ENGINEERING,
          MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.getItemHolder(), builder -> builder
                .withTabsBefore(MekanismCreativeTabs.MEKANISM.getId())
                .displayItems((displayParameters, output) -> {
                    CreativeTabDeferredRegister.addToDisplay(MGEItems.ITEMS, displayParameters, output);
                    CreativeTabDeferredRegister.addToDisplay(MGEBlocks.BLOCKS, displayParameters, output);
                    CreativeTabDeferredRegister.addToDisplay(MGEFluids.FLUIDS, displayParameters, output);
                })
    );
}
