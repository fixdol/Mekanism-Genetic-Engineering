package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MGEChemicalConstants;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import mekanism.common.fluid.MekanismFluid;
import mekanism.common.registration.impl.FluidDeferredRegister;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.block.LiquidBlock;

public class MGEFluids {

    private MGEFluids() {
    }

    public static final FluidDeferredRegister FLUIDS = new FluidDeferredRegister(MekanismGeneticEngineering.MODID);

    public static final FluidRegistryObject<MekanismFluid, LiquidBlock, BucketItem> METHANE = FLUIDS.registerLiquidChemical(MGEChemicalConstants.METHANE);
    public static final FluidRegistryObject<MekanismFluid, LiquidBlock, BucketItem> CHLOROFORM = FLUIDS.registerLiquidChemical(MGEChemicalConstants.CHLOROFORM);
    public static final FluidRegistryObject<MekanismFluid, LiquidBlock, BucketItem> PHENOL = FLUIDS.registerLiquidChemical(MGEChemicalConstants.PHENOL);
}
