package com.fxd927.mekanismgeneticengineering.common.datagen.builders;

import com.fxd927.mekanismgeneticengineering.api.recipes.ChemicalToTripleChemicalRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.TriChemicalToChemicalRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.basic.BasicGeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.basic.BasicStructuralRestorationSynthesisRecipe;
import mekanism.api.annotations.NothingNullByDefault;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.world.item.crafting.Ingredient;

@NothingNullByDefault
public class StructuralRestorationSynthesisRecipeBuilder extends MekanismRecipeBuilder<StructuralRestorationSynthesisRecipeBuilder> {
    private static ChemicalStackIngredient noThirdInput() {
        return new ChemicalStackIngredient(IngredientCreatorAccess.chemical().empty(), 1);
    }

    private final ChemicalStackIngredient firstInput;
    private final ChemicalStackIngredient secondInput;
    private final ChemicalStackIngredient thirdInput;
    private final ChemicalStack output;

    protected StructuralRestorationSynthesisRecipeBuilder(ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput,
                                                          ChemicalStackIngredient thirdInput, ChemicalStack output) {
        if (output.isEmpty()) {
            throw new IllegalArgumentException("This structural restoration synthesis recipe requires a non empty output.");
        }
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.thirdInput = thirdInput;
        this.output = output;
    }

    /**
     * 入力が3つのレシピ。
     */
    public static StructuralRestorationSynthesisRecipeBuilder structural_restoration_synthesis(ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput,
                                                                                               ChemicalStackIngredient thirdInput, ChemicalStack output) {
        return new StructuralRestorationSynthesisRecipeBuilder(firstInput, secondInput, thirdInput, output);
    }

    /**
     * 入力が2つのレシピ。third には「無し」の目印を入れる。
     */
    public static StructuralRestorationSynthesisRecipeBuilder structural_restoration_synthesis(ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput,
                                                                                               ChemicalStack output) {
        return new StructuralRestorationSynthesisRecipeBuilder(firstInput, secondInput, noThirdInput(), output);
    }

    // 入力1つのレシピは、レシピ側（TriChemicalRecipeInput / test）が first と second を必須にしているので作れない。

    @Override
    protected TriChemicalToChemicalRecipe asRecipe() {
        return new BasicStructuralRestorationSynthesisRecipe(firstInput, secondInput, thirdInput, output) {
        };
    }
}
