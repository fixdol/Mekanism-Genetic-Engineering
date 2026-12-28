package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.item.Syringe;
import mekanism.common.component.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.component.containers.fluid.FluidTanksBuilder;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.config.MekanismConfig;
import mekanism.common.item.ItemGaugeDropper;
import mekanism.common.registration.impl.ItemDeferredRegister;
import mekanism.common.registration.impl.ItemRegistryObject;
import net.minecraft.world.item.Item;

public class MGEItems {

    private MGEItems() {
    }

    public static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(MekanismGeneticEngineering.MODID);

    public static final ItemRegistryObject<Item> COAL_TAR = ITEMS.register("coal_tar");
    //注射器の中身はゲージドロッパーと同じ作り（10.8 の MekanismItems.GAUGE_DROPPER と同じ書き方）
    public static final ItemRegistryObject<Syringe> SYRINGE = ITEMS.registerItem("syringe", Syringe::new)
          .addAttachedContainerCapabilities(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder()
                .addContainer((attachedAccess, containerIndex) -> ItemGaugeDropper.MERGED_TANK_CREATOR.create(attachedAccess, containerIndex).getChemicalTank())
                .build(), MekanismConfig.gear
          ).addAttachedContainerCapabilities(ContainerType.FLUID, () -> FluidTanksBuilder.builder()
                .addContainer((attachedAccess, containerIndex) -> ItemGaugeDropper.MERGED_TANK_CREATOR.create(attachedAccess, containerIndex).getFluidTank())
                .build(), MekanismConfig.gear
          );
}
