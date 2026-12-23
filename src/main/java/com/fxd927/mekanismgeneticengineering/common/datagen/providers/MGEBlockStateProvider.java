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
    private static final ResourceLocation LIQUID_PARTICLE = ResourceLocation.fromNamespaceAndPath("mekanism", "liquid/liquid");
    private static final ResourceLocation PORT = ResourceLocation.fromNamespaceAndPath("mekanism", "block/models/ports");
    private static final ResourceLocation PORT_LED = ResourceLocation.fromNamespaceAndPath("mekanism", "block/models/ports_led");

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

        BlockModelBuilder inactive = models().withExistingParent(name, mcLoc("block/block"));
        inactive.renderType("minecraft:cutout");
        inactive.texture("down", modLoc(folder + "bottom"));
        inactive.texture("up", modLoc(folder + "top"));
        inactive.texture("north", modLoc(folder + "front"));
        inactive.texture("south", modLoc(folder + "back"));
        inactive.texture("east", modLoc(folder + "side"));
        inactive.texture("west", modLoc(folder + "side"));
        inactive.texture("particle", modLoc(folder + "side"));
        inactive.texture("port", PORT);
        inactive.texture("port_led", PORT_LED);

        inactive.element()
                .from(0F, 0F, 0F)
                .to(16F, 16F, 16F)
                .face(Direction.DOWN).texture("#down").cullface(Direction.DOWN).end()
                .face(Direction.UP).texture("#up").cullface(Direction.UP).end()
                .face(Direction.NORTH).texture("#north").cullface(Direction.NORTH).end()
                .face(Direction.SOUTH).texture("#south").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).texture("#west").cullface(Direction.WEST).end()
                .face(Direction.EAST).texture("#east").cullface(Direction.EAST).end()
                .end();

        inactive.element()
                .from(4F, 4F, 16F)
                .to(12F, 12F, 17F)
                .face(Direction.SOUTH).uvs(0F, 0F, 8F, 8F).texture("#port").end()
                .face(Direction.EAST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.WEST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.UP).uvs(0F, 0F, 8F, 1F).texture("#port").end()
                .face(Direction.DOWN).uvs(0F, 0F, 8F, 1F).texture("#port").end()
                .end();

        inactive.element()
                .from(5F, 5F, 17F)
                .to(11F, 11F, 17F)
                .emissivity(15, 15)
                .face(Direction.SOUTH).uvs(9F, 9F, 15F, 15F).texture("#port_led").end()
                .end();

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
                modLoc(folder + "back"), modLoc(folder + "side"), modLoc(folder + "side")).texture("particle", modLoc(folder + "side"));
        ModelFile active = models().cube(name + "_active", modLoc(folder + "bottom"), modLoc(folder + "top"), modLoc(folder + "front_active"),
                modLoc(folder + "back"), modLoc(folder + "side"), modLoc(folder + "side")).texture("particle", modLoc(folder + "side"));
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
