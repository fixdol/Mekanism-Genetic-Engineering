package com.fxd927.mekanismgeneticengineering.common.config;

import mekanism.common.config.BaseMekanismConfig;
import mekanism.common.config.value.CachedIntValue;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 機械の消費電力（1tick あたり）。
 * <p>
 * 10.8 でエネルギーの単位が変わり、数値が 1/25 になった（例: 同位体遠心分離機 200 → 8）。
 * 1.21.1 版の 200 は、ここでは 8 になる。
 */
public class MGEUsageConfig extends BaseMekanismConfig {

    private final ModConfigSpec configSpec;

    public final CachedIntValue nuclearAcidCentrifuge;
    public final CachedIntValue geneAnalyzer;
    public final CachedIntValue structuralRestorationSynthesisMachine;
    public final CachedIntValue dropsReproducer;

    MGEUsageConfig() {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        nuclearAcidCentrifuge = CachedIntValue.wrap(this, MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE.applyToBuilder(builder)
              .defineInRange("nuclearAcidCentrifuge", 8, 0, Integer.MAX_VALUE));
        geneAnalyzer = CachedIntValue.wrap(this, MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER.applyToBuilder(builder)
              .defineInRange("geneAnalyzer", 8, 0, Integer.MAX_VALUE));
        structuralRestorationSynthesisMachine = CachedIntValue.wrap(this, MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.applyToBuilder(builder)
              .defineInRange("structuralRestorationSynthesisMachine", 8, 0, Integer.MAX_VALUE));
        dropsReproducer = CachedIntValue.wrap(this, MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER.applyToBuilder(builder)
              .defineInRange("dropsReproducer", 8, 0, Integer.MAX_VALUE));

        configSpec = builder.build();
    }

    @Override
    public String getFileName() {
        return "mge-machine-usage";
    }

    @Override
    public String getTranslation() {
        return "MGE Usage Config";
    }

    @Override
    public ModConfigSpec getConfigSpec() {
        return configSpec;
    }

    @Override
    public Type getConfigType() {
        return Type.SYNCED;
    }
}
