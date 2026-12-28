package com.fxd927.mekanismgeneticengineering.common.component;

import java.util.EnumMap;
import java.util.Map;
import mekanism.common.component.component.AttachedSideConfig;
import mekanism.common.component.component.AttachedSideConfig.LightConfigInfo;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.config.DataType;
import mekanism.api.RelativeSide;
import net.minecraft.util.Util;

/**
 * 機械を置いたときの面の設定（初期値）。中身は 1.21.1 版と同じ。
 * 10.8 では LightConfigInfo が Mekanism 側の record になったので、それをそのまま使う。
 */
public final class MGEAttachedSideConfig {

    private MGEAttachedSideConfig() {
    }

    /**
     * ドロップ生成機のアイテム。出力スロット3つは機械側で1つの区分（OUTPUT）にまとまっているので、
     * モデルのアイテムポートがある正面を OUTPUT にする。背面はエネルギーのスロット。
     */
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

    //核酸遠心分離機のケミカル。INPUT_1・INPUT_2（フェノールとクロロホルム）と OUTPUT（DNA）。Mekanism の化学混成機と同じ並び。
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

    /**
     * 構造修復合成機のアイテム。スロットは「出力タンクから抜く」と「エネルギー」だけ。
     * 1.21.1 版ではアイテムの初期設定が無く、置いた直後に面の設定が空になることがあったので足した。
     */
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
