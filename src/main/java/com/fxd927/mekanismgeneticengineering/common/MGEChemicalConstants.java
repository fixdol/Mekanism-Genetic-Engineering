package com.fxd927.mekanismgeneticengineering.common;

import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.Chemical;
import mekanism.common.base.IChemicalConstant;
import net.minecraft.resources.ResourceKey;

/**
 * 液体にもなるケミカル（メタン・クロロホルム・フェノール）。
 * 10.8 で IChemicalConstant が「名前」ではなく ResourceKey を返す形になり、粘度（viscosity）が増えた。
 */
public enum MGEChemicalConstants implements IChemicalConstant {

    //粘度の単位は µPa·s（Mekanism の ChemicalConstants と同じ。水は約 1,000）
    METHANE("methane", 0xFFE4EEF5, 0, 111.65F, 422.62F, 118),
    CHLOROFORM("chloroform", 0xFFF2E48A, 0, 334.33F, 1_489, 537),
    PHENOL("phenol", 0xFFF6DDD6, 0, 454.85F, 1_070, 1_000);

    private final ResourceKey<Chemical> key;
    private final int color;
    private final int lightLevel;
    private final float temperature;
    private final float density;
    private final int viscosity;

    /**
     * @param name        ケミカルの名前
     * @param color       色（ARGB）
     * @param lightLevel  明るさ
     * @param temperature 液体でいられる温度（ケルビン）
     * @param density     液体の密度（kg/m^3）
     * @param viscosity   液体の粘度（µPa·s）
     */
    MGEChemicalConstants(String name, int color, int lightLevel, float temperature, float density, int viscosity) {
        this.key = ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, MekanismGeneticEngineering.rl(name));
        this.color = color;
        this.lightLevel = lightLevel;
        this.temperature = temperature;
        this.density = density;
        this.viscosity = viscosity;
    }

    @Override
    public ResourceKey<Chemical> key() {
        return key;
    }

    @Override
    public int color() {
        return color;
    }

    @Override
    public float temperature() {
        return temperature;
    }

    @Override
    public float density() {
        return density;
    }

    @Override
    public int viscosity() {
        return viscosity;
    }

    @Override
    public int lightLevel() {
        return lightLevel;
    }
}
