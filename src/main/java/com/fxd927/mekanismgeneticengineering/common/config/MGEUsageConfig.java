package com.fxd927.mekanismgeneticengineering.common.config;

import mekanism.common.config.BaseMekanismConfig;
import mekanism.common.config.value.CachedLongValue;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class MGEUsageConfig extends BaseMekanismConfig {
    private final ModConfigSpec configSpec;

    public final CachedLongValue nuclearAcidCentrifuge;
    public final CachedLongValue geneAnalyzer;
    public final CachedLongValue structuralRestorationSynthesisMachine;
    public final CachedLongValue dropsReproducer;

    MGEUsageConfig(){
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        nuclearAcidCentrifuge = CachedLongValue.definePositive(this, builder, MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE, "nuclearAcidCentrifuge", 200L);
        geneAnalyzer = CachedLongValue.definePositive(this, builder, MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER, "geneAnalyzer", 200L);
        structuralRestorationSynthesisMachine = CachedLongValue.definePositive(this, builder, MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "structuralRestorationSynthesisMachine", 200L);
        dropsReproducer = CachedLongValue.definePositive(this, builder, MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER, "dropsReproducer", 200L);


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
    public ModConfig.Type getConfigType() {
        return ModConfig.Type.SERVER;
    }
}
