package com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.vanilla_input.ChemicalRecipeInput;

/**
 * ケミカル3つの入力（構造修復合成機の3つのタンク）。
 */
public record TriChemicalRecipeInput(ChemicalStack first, ChemicalStack second, ChemicalStack third) implements ChemicalRecipeInput {

    @Override
    public ChemicalStack getChemical(int index) {
        return switch (index) {
            case 0 -> first;
            case 1 -> second;
            case 2 -> third;
            default -> throw new IllegalArgumentException("No chemical for index " + index);
        };
    }

    @Override
    public int size() {
        return 3;
    }

    @Override
    public boolean isEmpty() {
        //3つ目は空でもよいレシピがあるので、1つ目と2つ目だけ見る
        return first.isEmpty() || second.isEmpty();
    }
}
