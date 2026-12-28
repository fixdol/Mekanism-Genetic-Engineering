package com.fxd927.mekanismgeneticengineering.common;

import mekanism.api.text.ILangEntry;

public enum MGELang implements ILangEntry {

    MEKANISM_GENETIC_ENGINEERING("constants", "mod_name"),
    DESCRIPTION_NUCLEAR_ACID_CENTRIFUGE("description", "nuclear_acid_centrifuge"),
    DESCRIPTION_GENE_ANALYSIS("description", "gene_analyzer"),
    DESCRIPTION_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE("description", "structural_restoration_synthesis_machine"),
    DESCRIPTION_DROP_REPRODUCER("description", "drop_reproducer"),
    //10.8 から機械ごとにレシピ本（GUI 左のレシピ一覧）のボタンの説明文が要る
    RECIPE_BOOK_TOGGLE_GENE_ANALYSIS("gui", "recipe_book.toggle_recipes.gene_analysis"),
    RECIPE_BOOK_TOGGLE_STRUCTURAL_RESTORATION_SYNTHESIS("gui", "recipe_book.toggle_recipes.structural_restoration_synthesis"),
    RECIPE_BOOK_TOGGLE_NUCLEAR_ACID_CENTRIFUGE("gui", "recipe_book.toggle_recipes.nuclear_acid_centrifuge"),
    RECIPE_BOOK_TOGGLE_DROPS_REPRODUCTION("gui", "recipe_book.toggle_recipes.drops_reproduction");

    private final String key;

    MGELang(String type, String path) {
        this(MekanismGeneticEngineering.rl(path).toLanguageKey(type));
    }

    MGELang(String key) {
        this.key = key;
    }

    @Override
    public String getTranslationKey() {
        return key;
    }
}
