package com.fxd927.mekanismgeneticengineering.common.datagen.model;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;

public final class MGEMachineModels {

    private static final Identifier PORTS = Identifier.fromNamespaceAndPath("mekanism", "block/models/ports");
    private static final Identifier PORTS_LED = Identifier.fromNamespaceAndPath("mekanism", "block/models/ports_led");
    private static final Identifier STEEL_CASING = Identifier.fromNamespaceAndPath("mekanism", "block/steel_casing");
    private static final Identifier BOTTOM = Identifier.fromNamespaceAndPath("mekanism", "block/bottom");

    private MGEMachineModels() {
    }

    public static MGEModelBuilder structuralRestorationSynthesisMachine() {
        return structuralRestorationSynthesisMachine("structural_restoration_synthesis_machine", false);
    }

    public static MGEModelBuilder structuralRestorationSynthesisMachineActive() {
        return structuralRestorationSynthesisMachine("structural_restoration_synthesis_machine_active", true);
    }

    private static MGEModelBuilder structuralRestorationSynthesisMachine(String name, boolean active) {
        Identifier texture = Identifier.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "block/models/structural_restoration_synthesis_machine");

        MGEModelBuilder cutout = MGEModelBuilder.nested();
        cutout.renderType("minecraft:cutout");
        cutout.texture("particle", STEEL_CASING);
        cutout.texture("m", texture);
        cutout.texture("port", PORTS);
        cutout.texture("port_led", PORTS_LED);
        cutout.texture("bottom", BOTTOM);

        cutout.element()
                .from(0F, 0F, 0F)
                .to(16F, 4F, 16F)
                .face(Direction.NORTH).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.NORTH).end()
                .face(Direction.EAST).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.WEST).end()
                .face(Direction.UP).uvs(12F, 0F, 16F, 4F).texture("#m").end()
                .face(Direction.DOWN).uvs(0F, 0F, 16F, 16F).texture("#bottom").cullface(Direction.DOWN).end()
                .end();
        cutout.element()
                .from(0F, 12F, 0F)
                .to(16F, 16F, 16F)
                .face(Direction.NORTH).uvs(0F, 2F, 4F, 3F).texture("#m").cullface(Direction.NORTH).end()
                .face(Direction.EAST).uvs(0F, 1F, 4F, 2F).texture("#m").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(0F, 1F, 4F, 2F).texture("#m").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 1F, 4F, 2F).texture("#m").cullface(Direction.WEST).end()
                .face(Direction.UP).uvs(4F, 0F, 8F, 4F).texture("#m").cullface(Direction.UP).end()
                .face(Direction.DOWN).uvs(8F, 0F, 12F, 4F).texture("#m").end()
                .end();
        cutout.element()
                .from(0F, 4F, 8F)
                .to(16F, 12F, 15F)
                .face(Direction.NORTH).uvs(0F, 4F, 4F, 6F).texture("#m").end()
                .face(Direction.EAST).uvs(0F, 8F, 1.75F, 10F).texture("#m").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(4F, 4F, 8F, 6F).texture("#m").end()
                .face(Direction.WEST).uvs(0F, 8F, 1.75F, 10F).texture("#m").cullface(Direction.WEST).end()
                .end();
        cutout.element()
                .from(4F, 4F, 15F)
                .to(12F, 12F, 16F)
                .face(Direction.EAST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.SOUTH).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        cutout.element()
                .from(5F, 5F, 16F)
                .to(11F, 11F, 16F)
                .emissivity(15, 15)
                .face(Direction.SOUTH).uvs(9F, 9F, 15F, 15F).texture("#port_led").cullface(Direction.SOUTH).end()
                .end();
        cutout.element()
                .from(0F, 4F, 0F)
                .to(1.5F, 12F, 1.5F)
                .face(Direction.NORTH).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.EAST).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.SOUTH).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.WEST).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .end();
        cutout.element()
                .from(14.5F, 4F, 0F)
                .to(16F, 12F, 1.5F)
                .face(Direction.NORTH).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.EAST).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.SOUTH).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .face(Direction.WEST).uvs(8F, 4F, 8.5F, 6F).texture("#m").end()
                .end();
        cutout.element()
                .from(1.5F, 4F, 1.75F)
                .to(5.5F, 5F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(1.5F, 11F, 1.75F)
                .to(5.5F, 12F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(2F, 5F, 2.25F)
                .to(5F, 11F, 5.25F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(11F, active ? 10F : 4F, 11.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(11F, active ? 10F : 4F, 11.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(11F, active ? 10F : 4F, 11.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(11F, active ? 10F : 4F, 11.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.UP).uvs(11F, active ? 11.75F : 5.75F, 11.75F, active ? 12.5F : 6.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(3F, 8.5F, 5.75F)
                .to(4F, 9.5F, 8F)
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(2.5F, 16F, 2F)
                .to(4.5F, 16.5F, 4F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(11F, active ? 6.75F : 7.5F, 11.5F, active ? 7.25F : 8F).texture("#m").end()
                .end();
        cutout.element()
                .from(6F, 4F, 1.75F)
                .to(10F, 5F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(6F, 11F, 1.75F)
                .to(10F, 12F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(6.5F, 5F, 2.25F)
                .to(9.5F, 11F, 5.25F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(12F, active ? 10F : 4F, 12.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(12F, active ? 10F : 4F, 12.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(12F, active ? 10F : 4F, 12.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(12F, active ? 10F : 4F, 12.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, active ? 11.75F : 5.75F, 12.75F, active ? 12.5F : 6.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(7.5F, 8.5F, 5.75F)
                .to(8.5F, 9.5F, 8F)
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(7F, 16F, 2F)
                .to(9F, 16.5F, 4F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, active ? 6.75F : 7.5F, 12.5F, active ? 7.25F : 8F).texture("#m").end()
                .end();
        cutout.element()
                .from(10.5F, 4F, 1.75F)
                .to(14.5F, 5F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(10.5F, 11F, 1.75F)
                .to(14.5F, 12F, 5.75F)
                .face(Direction.NORTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.EAST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.SOUTH).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.WEST).uvs(9F, 4F, 10F, 4.25F).texture("#m").end()
                .face(Direction.UP).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(9F, 4.5F, 10F, 5.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(11F, 5F, 2.25F)
                .to(14F, 11F, 5.25F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(13F, active ? 10F : 4F, 13.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(13F, active ? 10F : 4F, 13.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(13F, active ? 10F : 4F, 13.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(13F, active ? 10F : 4F, 13.75F, active ? 11.5F : 5.5F).texture("#m").end()
                .face(Direction.UP).uvs(13F, active ? 11.75F : 5.75F, 13.75F, active ? 12.5F : 6.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(12F, 8.5F, 5.75F)
                .to(13F, 9.5F, 8F)
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .end();
        cutout.element()
                .from(11.5F, 16F, 2F)
                .to(13.5F, 16.5F, 4F)
                .emissivity(active ? 15 : 0, active ? 15 : 0)
                .face(Direction.NORTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.EAST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(14F, 4F, 14.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(13F, active ? 6.75F : 7.5F, 13.5F, active ? 7.25F : 8F).texture("#m").end()
                .end();

        MGEModelBuilder translucent = MGEModelBuilder.nested();
        translucent.renderType("minecraft:translucent");
        translucent.texture("m", texture);

        translucent.element()
                .from(1.75F, 5F, 2F)
                .to(5.25F, 11F, 5.5F)
                .face(Direction.NORTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .end();
        translucent.element()
                .from(6.25F, 5F, 2F)
                .to(9.75F, 11F, 5.5F)
                .face(Direction.NORTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .end();
        translucent.element()
                .from(10.75F, 5F, 2F)
                .to(14.25F, 11F, 5.5F)
                .face(Direction.NORTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.EAST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .face(Direction.WEST).uvs(10F, 4F, 11F, 5.5F).texture("#m").end()
                .end();

        return composite(name, texture, cutout, translucent);
    }

    public static MGEModelBuilder nuclearAcidCentrifuge() {
        Identifier texture = Identifier.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "block/models/nuclear_acid_centrifuge");
        MGEModelBuilder model = MGEModelBuilder.withParent("minecraft:block/block");
        model.renderType("minecraft:cutout");
        model.texture("particle", STEEL_CASING);
        model.texture("m", texture);
        model.texture("port", PORTS);
        model.texture("port_led", PORTS_LED);
        model.texture("bottom", BOTTOM);

        model.element()
                .from(0F, 0F, 0F)
                .to(16F, 3F, 16F)
                .face(Direction.NORTH).uvs(0F, 0F, 4F, 0.75F).texture("#m").cullface(Direction.NORTH).end()
                .face(Direction.EAST).uvs(0F, 0F, 4F, 0.75F).texture("#m").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(0F, 0F, 4F, 0.75F).texture("#m").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 4F, 0.75F).texture("#m").cullface(Direction.WEST).end()
                .face(Direction.UP).uvs(8F, 0F, 12F, 4F).texture("#m").end()
                .face(Direction.DOWN).uvs(0F, 0F, 16F, 16F).texture("#bottom").cullface(Direction.DOWN).end()
                .end();
        model.element()
                .from(1F, 3F, 1F)
                .to(15F, 11F, 15F)
                .face(Direction.NORTH).uvs(0F, 1F, 3.5F, 3F).texture("#m").end()
                .face(Direction.EAST).uvs(0F, 3F, 3.5F, 5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(0F, 5F, 3.5F, 7F).texture("#m").end()
                .face(Direction.WEST).uvs(0F, 3F, 3.5F, 5F).texture("#m").end()
                .face(Direction.UP).uvs(4F, 0F, 7.5F, 3.5F).texture("#m").end()
                .end();
        model.element()
                .from(4F, 3F, 15F)
                .to(12F, 11F, 16F)
                .face(Direction.EAST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.SOUTH).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        model.element()
                .from(5F, 4F, 16F)
                .to(11F, 10F, 16F)
                .emissivity(15, 15)
                .face(Direction.SOUTH).uvs(9F, 9F, 15F, 15F).texture("#port_led").cullface(Direction.SOUTH).end()
                .end();
        model.element()
                .from(4F, 11F, 2F)
                .to(12F, 15F, 10F)
                .face(Direction.NORTH).uvs(8F, 4F, 10F, 5F).texture("#m").end()
                .face(Direction.EAST).uvs(8F, 4F, 10F, 5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(8F, 4F, 10F, 5F).texture("#m").end()
                .face(Direction.WEST).uvs(8F, 4F, 10F, 5F).texture("#m").end()
                .face(Direction.UP).uvs(10F, 4F, 12F, 6F).texture("#m").end()
                .end();
        model.element()
                .from(1.5F, 11F, 11F)
                .to(5.5F, 16F, 15F)
                .face(Direction.NORTH).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.EAST).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.WEST).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 2F, 13F, 3.5F).texture("#m").cullface(Direction.UP).end()
                .end();
        model.element()
                .from(10.5F, 11F, 11F)
                .to(14.5F, 16F, 15F)
                .face(Direction.NORTH).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.EAST).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.WEST).uvs(12F, 0F, 13F, 1.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 2F, 13F, 3.5F).texture("#m").cullface(Direction.UP).end()
                .end();
        model.element()
                .from(5.5F, 12.5F, 12.5F)
                .to(7F, 13.5F, 13.5F)
                .face(Direction.NORTH).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .end();
        model.element()
                .from(6F, 12.5F, 10F)
                .to(7F, 13.5F, 12.5F)
                .face(Direction.EAST).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .end();
        model.element()
                .from(9F, 12.5F, 12.5F)
                .to(10.5F, 13.5F, 13.5F)
                .face(Direction.NORTH).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .end();
        model.element()
                .from(9F, 12.5F, 10F)
                .to(10F, 13.5F, 12.5F)
                .face(Direction.EAST).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.WEST).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.UP).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .face(Direction.DOWN).uvs(12F, 4F, 12.5F, 4.5F).texture("#m").end()
                .end();
        return model;
    }

    public static MGEModelBuilder dropsReproducer() {
        Identifier texture = Identifier.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "block/models/drops_reproducer");
        MGEModelBuilder model = MGEModelBuilder.withParent("minecraft:block/block");
        model.renderType("minecraft:cutout");
        model.ao(false);
        model.texture("particle", STEEL_CASING);
        model.texture("m", texture);
        model.texture("port", PORTS);
        model.texture("port_led", PORTS_LED);
        model.texture("bottom", BOTTOM);

        model.element()
                .from(0F, 0F, 0F)
                .to(16F, 4F, 16F)
                .face(Direction.NORTH).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.NORTH).end()
                .face(Direction.EAST).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 4F, 1F).texture("#m").cullface(Direction.WEST).end()
                .face(Direction.UP).uvs(4F, 0F, 8F, 4F).texture("#m").end()
                .face(Direction.DOWN).uvs(0F, 0F, 16F, 16F).texture("#bottom").cullface(Direction.DOWN).end()
                .end();
        model.element()
                .from(1F, 4F, 1F)
                .to(15F, 14F, 15F)
                .face(Direction.NORTH).uvs(0F, 1F, 3.5F, 3.5F).texture("#m").end()
                .face(Direction.EAST).uvs(0F, 3.5F, 3.5F, 6F).texture("#m").end()
                .face(Direction.SOUTH).uvs(8F, 0F, 11.5F, 2.5F).texture("#m").end()
                .face(Direction.WEST).uvs(0F, 3.5F, 3.5F, 6F).texture("#m").end()
                .face(Direction.UP).uvs(4F, 4F, 7.5F, 7.5F).texture("#m").end()
                .end();
        model.element()
                .from(4F, 4F, 0F)
                .to(12F, 12F, 1F)
                .face(Direction.NORTH).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.NORTH).end()
                .face(Direction.EAST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.SOUTH).uvs(0F, 8F, 8F, 16F).texture("#port").end()
                .face(Direction.WEST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.UP).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.DOWN).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        model.element()
                .from(4F, 4F, 0F)
                .to(12F, 12F, 0F)
                .emissivity(15, 15)
                .face(Direction.NORTH).uvs(0F, 0F, 8F, 8F).texture("#port_led").cullface(Direction.NORTH).end()
                .end();
        model.element()
                .from(4F, 4F, 15F)
                .to(12F, 12F, 16F)
                .face(Direction.EAST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.SOUTH).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.SOUTH).end()
                .face(Direction.WEST).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        model.element()
                .from(4F, 4F, 16F)
                .to(12F, 12F, 16F)
                .emissivity(15, 15)
                .face(Direction.SOUTH).uvs(8F, 8F, 16F, 16F).texture("#port_led").cullface(Direction.SOUTH).end()
                .end();
        model.element()
                .from(4F, 14F, 4F)
                .to(12F, 28F, 12F)
                .face(Direction.NORTH).uvs(0F, 6F, 2F, 9.5F).texture("#m").end()
                .face(Direction.EAST).uvs(0F, 6F, 2F, 9.5F).texture("#m").end()
                .face(Direction.SOUTH).uvs(0F, 6F, 2F, 9.5F).texture("#m").end()
                .face(Direction.WEST).uvs(0F, 6F, 2F, 9.5F).texture("#m").end()
                .end();
        model.element()
                .from(1F, 14F, 1F)
                .to(3F, 28F, 3F)
                .face(Direction.NORTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.EAST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.SOUTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.WEST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .end();
        model.element()
                .from(13F, 14F, 1F)
                .to(15F, 28F, 3F)
                .face(Direction.NORTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.EAST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.SOUTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.WEST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .end();
        model.element()
                .from(1F, 14F, 13F)
                .to(3F, 28F, 15F)
                .face(Direction.NORTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.EAST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.SOUTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.WEST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .end();
        model.element()
                .from(13F, 14F, 13F)
                .to(15F, 28F, 15F)
                .face(Direction.NORTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.EAST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.SOUTH).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .face(Direction.WEST).uvs(4F, 7.5F, 4.5F, 11F).texture("#m").end()
                .end();
        model.element()
                .from(1F, 28F, 1F)
                .to(15F, 30F, 15F)
                .face(Direction.NORTH).uvs(5F, 7.5F, 8.5F, 8F).texture("#m").end()
                .face(Direction.EAST).uvs(5F, 7.5F, 8.5F, 8F).texture("#m").end()
                .face(Direction.SOUTH).uvs(5F, 7.5F, 8.5F, 8F).texture("#m").end()
                .face(Direction.WEST).uvs(5F, 7.5F, 8.5F, 8F).texture("#m").end()
                .face(Direction.UP).uvs(5F, 8.25F, 8.5F, 11.75F).texture("#m").end()
                .face(Direction.DOWN).uvs(8.5F, 8.25F, 12F, 11.75F).texture("#m").end()
                .end();
        model.element()
                .from(0F, 4F, 4F)
                .to(1F, 12F, 12F)
                .face(Direction.NORTH).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.EAST).uvs(0F, 8F, 8F, 16F).texture("#port").end()
                .face(Direction.SOUTH).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.WEST).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.WEST).end()
                .face(Direction.UP).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.DOWN).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        model.element()
                .from(0F, 4F, 4F)
                .to(0F, 12F, 12F)
                .emissivity(15, 15)
                .face(Direction.WEST).uvs(0F, 0F, 8F, 8F).texture("#port_led").cullface(Direction.WEST).end()
                .end();
        model.element()
                .from(15F, 4F, 4F)
                .to(16F, 12F, 12F)
                .face(Direction.NORTH).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.EAST).uvs(0F, 0F, 8F, 8F).texture("#port").cullface(Direction.EAST).end()
                .face(Direction.SOUTH).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.WEST).uvs(0F, 8F, 8F, 16F).texture("#port").end()
                .face(Direction.UP).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .face(Direction.DOWN).uvs(0F, 0F, 1F, 8F).texture("#port").end()
                .end();
        model.element()
                .from(16F, 4F, 4F)
                .to(16F, 12F, 12F)
                .emissivity(15, 15)
                .face(Direction.EAST).uvs(0F, 0F, 8F, 8F).texture("#port_led").cullface(Direction.EAST).end()
                .end();

        model.transforms()
                .transform("thirdperson_righthand").rotation(75F, 45F, 0F).translation(0F, 2.5F, 1.25F).scale(0.375F, 0.375F, 0.375F).end()
                .transform("thirdperson_lefthand").rotation(75F, 45F, 0F).translation(0F, 2.5F, 1.25F).scale(0.375F, 0.375F, 0.375F).end()
                .transform("firstperson_righthand").rotation(0F, 45F, 0F).scale(0.4F, 0.4F, 0.4F).end()
                .transform("firstperson_lefthand").rotation(0F, 225F, 0F).scale(0.4F, 0.4F, 0.4F).end()
                .transform("ground").translation(0F, 3F, 0F).scale(0.25F, 0.25F, 0.25F).end()
                .transform("gui").rotation(30F, 225F, 0F).translation(0F, -2.5F, 0F).scale(0.43F, 0.43F, 0.43F).end()
                .transform("head").translation(0F, 14F, 0F).end()
                .transform("fixed").translation(0F, -3.75F, 0F).scale(0.5F, 0.5F, 0.5F).end()
                .end();
        return model;
    }

    private static MGEModelBuilder composite(String name, Identifier texture, MGEModelBuilder cutout, MGEModelBuilder translucent) {
        MGEModelBuilder model = MGEModelBuilder.withParent("minecraft:block/block");
        model.texture("particle", STEEL_CASING);
        model.child("cutout", cutout)
                .child("translucent", translucent);
        return model;
    }
}
