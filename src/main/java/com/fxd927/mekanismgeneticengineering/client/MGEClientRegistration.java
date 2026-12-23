package com.fxd927.mekanismgeneticengineering.client;

import com.fxd927.mekanismgeneticengineering.client.gui.machine.GuiDropsReproducer;
import com.fxd927.mekanismgeneticengineering.client.gui.machine.GuiGeneAnalyzer;
import com.fxd927.mekanismgeneticengineering.client.gui.machine.GuiNuclearAcidCentrifuge;
import com.fxd927.mekanismgeneticengineering.client.gui.machine.GuiStructuralRestorationSynthesisMachine;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEContainerTypes;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import mekanism.client.ClientRegistrationUtil;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(
        modid = "mekanismgeneticengineering",
        value = {Dist.CLIENT}
)
public class MGEClientRegistration {

    private MGEClientRegistration() {
    }

    @SubscribeEvent
    public static void init(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (Holder<Fluid> fluid : MGEFluids.FLUIDS.getFluidEntries()) {
                ItemBlockRenderTypes.setRenderLayer(fluid.value(), RenderType.translucent());
            }
        });
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        ClientRegistrationUtil.registerScreen(event, MGEContainerTypes.NUCLEAR_ACID_CENTRIFUGE, GuiNuclearAcidCentrifuge::new);
        ClientRegistrationUtil.registerScreen(event, MGEContainerTypes.GENE_ANALYZER, GuiGeneAnalyzer::new);
        ClientRegistrationUtil.registerScreen(event, MGEContainerTypes.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, GuiStructuralRestorationSynthesisMachine::new);
        ClientRegistrationUtil.registerScreen(event, MGEContainerTypes.DROPS_REPRODUCER, GuiDropsReproducer::new);
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        ClientRegistrationUtil.registerBucketColorHandler(event, MGEFluids.FLUIDS);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        ClientRegistrationUtil.registerFluidExtensions(event, MGEFluids.FLUIDS);
        ClientRegistrationUtil.registerBlockExtensions(event, MGEBlocks.BLOCKS);
    }
}
