package com.fxd927.mekanismgeneticengineering.common.datagen.builders;

import com.fxd927.mekanismgeneticengineering.api.recipes.ChemicalToTripleChemicalRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.basic.BasicGeneAnalysisRecipe;
import mekanism.api.annotations.NothingNullByDefault;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;

@NothingNullByDefault
public class GeneAnalysisRecipeBuilder extends MekanismRecipeBuilder<GeneAnalysisRecipeBuilder> {
    private final ChemicalStackIngredient input;
    private final ChemicalStack firstOutput;
    private final ChemicalStack secondOutput;
    private final ChemicalStack thirdOutput;

    protected GeneAnalysisRecipeBuilder(ChemicalStackIngredient input, ChemicalStack firstOutput, ChemicalStack secondOutput, ChemicalStack thirdOutput) {
        this.input = input;
        this.firstOutput = firstOutput;
        this.secondOutput = secondOutput;
        this.thirdOutput = thirdOutput;
    }

    public static GeneAnalysisRecipeBuilder gene_analysis(ChemicalStackIngredient input, ChemicalStack firstOutput, ChemicalStack secondOutput, ChemicalStack thirdOutput) {
        if (firstOutput.isEmpty() || secondOutput.isEmpty() || thirdOutput.isEmpty()) {
            throw new IllegalArgumentException("This drops reproduction recipe requires a non empty primary, and second output.");
        }
        return new GeneAnalysisRecipeBuilder(input, firstOutput, secondOutput, thirdOutput);
    }

    public static GeneAnalysisRecipeBuilder gene_analysis(ChemicalStackIngredient input, ChemicalStack firstOutput, ChemicalStack secondOutput) {
        if (firstOutput.isEmpty() || secondOutput.isEmpty()) {
            throw new IllegalArgumentException("This drops reproduction recipe requires a non empty primary, and second output.");
        }
        return new GeneAnalysisRecipeBuilder(input, firstOutput, secondOutput, ChemicalStack.EMPTY);
    }

    public static GeneAnalysisRecipeBuilder gene_analysis(ChemicalStackIngredient input, ChemicalStack firstOutput) {
        if (firstOutput.isEmpty()) {
            throw new IllegalArgumentException("This drops reproduction recipe requires a non empty primary, and second output.");
        }
        return new GeneAnalysisRecipeBuilder(input, firstOutput, ChemicalStack.EMPTY, ChemicalStack.EMPTY);
    }

    @Override
    protected ChemicalToTripleChemicalRecipe asRecipe() {
        return new BasicGeneAnalysisRecipe(input, firstOutput, secondOutput, thirdOutput) {
        };
    }
}
