package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory.GeneAnalysisBookInfo;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.Nullable;

public class GeneAnalysisRecipeBuilder extends MekanismRecipeBuilder<GeneAnalysisBookCategory, GeneAnalysisBookInfo, GeneAnalysisRecipeBuilder> {

    private final ChemicalStackIngredient input;
    private final ChemicalStackTemplate firstOutput;
    @Nullable
    private final ChemicalStackTemplate secondOutput;
    @Nullable
    private final ChemicalStackTemplate thirdOutput;

    private GeneAnalysisRecipeBuilder(ChemicalStackIngredient input, ChemicalStackTemplate firstOutput, @Nullable ChemicalStackTemplate secondOutput,
          @Nullable ChemicalStackTemplate thirdOutput) {
        super(GeneAnalysisBookInfo::new, GeneAnalysisBookCategory.MISC);
        this.input = input;
        this.firstOutput = firstOutput;
        this.secondOutput = secondOutput;
        this.thirdOutput = thirdOutput;
    }

    public static GeneAnalysisRecipeBuilder geneAnalysis(ChemicalStackIngredient input, ChemicalStackTemplate firstOutput, @Nullable ChemicalStackTemplate secondOutput,
          @Nullable ChemicalStackTemplate thirdOutput) {
        if (secondOutput == null && thirdOutput != null) {
            throw new IllegalArgumentException("A third output requires a second output.");
        }
        return new GeneAnalysisRecipeBuilder(input, firstOutput, secondOutput, thirdOutput);
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return getDefaultRecipeId(firstOutput);
    }

    @Override
    protected GeneAnalysisRecipe asRecipe() {
        return new GeneAnalysisRecipe(commonInfo(), bookInfo(), input, experience(), firstOutput, secondOutput, thirdOutput);
    }
}
