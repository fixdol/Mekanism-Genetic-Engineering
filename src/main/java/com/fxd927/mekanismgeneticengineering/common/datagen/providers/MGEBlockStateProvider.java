package com.fxd927.mekanismgeneticengineering.common.datagen.providers;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.states.BlockStateHelper;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MGEBlockStateProvider extends BlockStateProvider {
    private static final ResourceLocation STEEL_CASING = ResourceLocation.fromNamespaceAndPath("mekanism", "block/steel_casing");
    private static final ResourceLocation LIQUID_PARTICLE = ResourceLocation.fromNamespaceAndPath("mekanism", "liquid/liquid");

    public MGEBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MekanismGeneticEngineering.MODID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        cubeMachineWithBackPort(MGEBlocks.GENE_ANALYZER.get());
        machine(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.get(),
                MGEMachineModels.structuralRestorationSynthesisMachine(models()),
                MGEMachineModels.structuralRestorationSynthesisMachineActive(models()));
        machine(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE.get(),MGEMachineModels.nuclearAcidCentrifuge(models()));
        machine(MGEBlocks.DROPS_REPRODUCER.get(), MGEMachineModels.dropsReproducer(models()));
        fluidBlock(MGEFluids.METHANE.getBlock());
        fluidBlock(MGEFluids.PHENOL.getBlock());
        fluidBlock(MGEFluids.CHLOROFORM.getBlock());
    }

    private void machine(Block block, ModelFile inactiveModel, ModelFile activeModel) {
        ModelFile inactive = inactiveModel;
        ModelFile active = activeModel == null ? inactive : activeModel;
        boolean hasActiveModel = activeModel != null;
        getVariantBuilder(block).forAllStatesExcept(state -> ConfiguredModel.builder()
                        .modelFile(hasActiveModel && Attribute.isActive(state) ? active : inactive)
                        .rotationY(((int) Attribute.getFacing(state).toYRot() + 180) % 360)
                        .build(),
                BlockStateHelper.FLUID_LOGGED);
        simpleBlockItem(block, inactive);
    }

    private void machine(Block block, ModelFile model) {
        machine(block, model, null);
    }

    private void cubeMachineWithBackPort(Block block) {
        String name = name(block);
        String folder = "block/" + name + "/";

        BlockModelBuilder inactive = models().withExistingParent(name, ResourceLocation.fromNamespaceAndPath("mekanism", "block/machine_back_port"));
        inactive.texture("down", modLoc(folder + "bottom"));
        inactive.texture("up", modLoc(folder + "top"));
        inactive.texture("north", modLoc(folder + "front"));
        inactive.texture("south", modLoc(folder + "back"));
        inactive.texture("east", modLoc(folder + "side"));
        inactive.texture("west", modLoc(folder + "side"));
        inactive.texture("particle", STEEL_CASING);

        //稼働中：形は親から引き継ぎ、正面だけ差し替え
        BlockModelBuilder active = models().withExistingParent(name + "_active", modLoc("block/" + name));
        active.texture("north", modLoc(folder + "front_active"));

        getVariantBuilder(block).forAllStatesExcept(state -> ConfiguredModel.builder()
                        .modelFile(Attribute.isActive(state) ? active : inactive)
                        .rotationY(((int) Attribute.getFacing(state).toYRot() + 180) % 360)
                        .build(),
                BlockStateHelper.FLUID_LOGGED);
        simpleBlockItem(block, inactive);
    }

    private void cubeMachine(Block block) {
        String name = name(block);
        String folder = "block/" + name + "/";
        ModelFile inactive = models().cube(name, modLoc(folder + "bottom"), modLoc(folder + "top"), modLoc(folder + "front"),
                modLoc(folder + "back"), modLoc(folder + "side"), modLoc(folder + "side")).texture("particle", STEEL_CASING);
        ModelFile active = models().cube(name + "_active", modLoc(folder + "bottom"), modLoc(folder + "top"), modLoc(folder + "front_active"),
                modLoc(folder + "back"), modLoc(folder + "side"), modLoc(folder + "side")).texture("particle", STEEL_CASING);
        getVariantBuilder(block).forAllStatesExcept(state -> ConfiguredModel.builder()
                        .modelFile(Attribute.isActive(state) ? active : inactive)
                        .rotationY(((int) Attribute.getFacing(state).toYRot() + 180) % 360)
                        .build(),
                BlockStateHelper.FLUID_LOGGED);
        simpleBlockItem(block, inactive);
    }

    private void fluidBlock(Block block) {
        simpleBlock(block, models().getBuilder(name(block)).texture("particle", LIQUID_PARTICLE));
    }

    private static String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }
}
