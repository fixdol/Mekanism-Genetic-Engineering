package com.fxd927.mekanismgeneticengineering.common.config;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import mekanism.common.config.IConfigTranslation;
import mekanism.common.config.TranslationPreset;
import org.jspecify.annotations.Nullable;

public enum MGEConfigTranslations implements IConfigTranslation {
    ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE(TranslationPreset.ENERGY_USAGE, "Nuclear Acid Centrifuge"),
    ENERGY_USAGE_GENE_ANALYZER(TranslationPreset.ENERGY_USAGE, "Gene Analyzer"),
    ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE(TranslationPreset.ENERGY_USAGE, "Structural Restoration Synthesis Machine"),
    ENERGY_USAGE_DROPS_REPRODUCER(TranslationPreset.ENERGY_USAGE, "Drops Reproducer");

    private final String key;
    private final String title;
    private final String tooltip;
    @Nullable
    private final String button;

    MGEConfigTranslations(TranslationPreset preset, String type) {
        this(preset.path(type), preset.title(type), preset.tooltip(type));
    }

    MGEConfigTranslations(String path, String title, String tooltip) {
        this(path, title, tooltip, IConfigTranslation.getSectionTitle(title, false));
    }

    MGEConfigTranslations(String path, String title, String tooltip, @Nullable String button) {
        //Mekanism の名前空間ではなく、このmodの名前空間に置く（configuration.mekanismgeneticengineering.〇〇）
        this.key = MekanismGeneticEngineering.rl(path).toLanguageKey("configuration");
        this.title = title;
        this.tooltip = tooltip;
        this.button = button;
    }

    @Override
    public String getTranslationKey() {
        return key;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public String tooltip() {
        return tooltip;
    }

    @Nullable
    @Override
    public String button() {
        return button;
    }
}
