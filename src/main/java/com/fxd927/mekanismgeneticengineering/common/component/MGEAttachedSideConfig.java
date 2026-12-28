package com.fxd927.mekanismgeneticengineering.common.component;

import java.util.EnumMap;
import java.util.Map;
import mekanism.common.component.component.AttachedSideConfig;
import mekanism.common.component.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.config.DataType;
import mekanism.api.RelativeSide;
import net.minecraft.util.Util;

public final class MGEAttachedSideConfig {

    private MGEAttachedSideConfig() {
    }

    private static final LightConfigInfo THREE_OUTPUT = sides(true, Map.of(
          RelativeSide.FRONT, DataType.OUTPUT,
          RelativeSide.BACK, DataType.ENERGY
    ));

    private static final LightConfigInfo ONE_INPUT_THREE_OUTPUT = sides(true, Map.of(
          RelativeSide.LEFT, DataType.INPUT,
          RelativeSide.RIGHT, DataType.OUTPUT_1,
          RelativeSide.FRONT, DataType.OUTPUT_2,
          RelativeSide.TOP, DataType.OUTPUT
    ));

    private static final LightConfigInfo TWO_INPUT_ONE_OUTPUT = sides(true, Map.of(
          RelativeSide.LEFT, DataType.INPUT_1,
          RelativeSide.RIGHT, DataType.INPUT_2,
          RelativeSide.FRONT, DataType.OUTPUT
    ));

    private static final LightConfigInfo THREE_INPUT_ONE_OUTPUT = sides(true, Map.of(
          RelativeSide.LEFT, DataType.INPUT_1,
          RelativeSide.TOP, DataType.INPUT_2,
          RelativeSide.FRONT, DataType.INPUT,
          RelativeSide.RIGHT, DataType.OUTPUT
    ));

    private static final LightConfigInfo DRAIN_AND_ENERGY = sides(false, Map.of(
          RelativeSide.RIGHT, DataType.OUTPUT,
          RelativeSide.BACK, DataType.ENERGY
    ));

    public static final AttachedSideConfig NUCLEAR_ACID_CENTRIFUGE = Util.make(() -> {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.CHEMICAL, TWO_INPUT_ONE_OUTPUT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    });

    public static final AttachedSideConfig GENE_ANALYZER = Util.make(() -> {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.CHEMICAL, ONE_INPUT_THREE_OUTPUT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    });

    public static final AttachedSideConfig STRUCTURAL_RESTORATION_SYNTHESIS = Util.make(() -> {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.ITEM, DRAIN_AND_ENERGY);
        configInfo.put(TransmissionType.CHEMICAL, THREE_INPUT_ONE_OUTPUT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    });

    public static final AttachedSideConfig DROPS_REPRODUCTION = Util.make(() -> {
        Map<TransmissionType, LightConfigInfo> configInfo = new EnumMap<>(TransmissionType.class);
        configInfo.put(TransmissionType.CHEMICAL, LightConfigInfo.INPUT_ONLY);
        configInfo.put(TransmissionType.ITEM, THREE_OUTPUT);
        configInfo.put(TransmissionType.ENERGY, LightConfigInfo.INPUT_ONLY);
        return new AttachedSideConfig(configInfo);
    });

    private static LightConfigInfo sides(boolean ejecting, Map<RelativeSide, DataType> sides) {
        return new LightConfigInfo(new EnumMap<>(sides), ejecting);
    }
}
