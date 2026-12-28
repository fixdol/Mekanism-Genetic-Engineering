package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory.StructuralRestorationBookInfo;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.Nullable;

public class StructuralRestorationSynthesisRecipeBuilder extends MekanismRecipeBuilder<StructuralRestorationBookCategory, StructuralRestorationBookInfo,
      StructuralRestorationSynthesisRecipeBuilder> {

    private final ChemicalStackIngredient firstInput;
    private final ChemicalStackIngredient secondInput;
    @Nullable
    private final ChemicalStackIngredient thirdInput;
    private final ChemicalStackTemplate output;

    private StructuralRestorationSynthesisRecipeBuilder(ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput, @Nullable ChemicalStackIngredient thirdInput,
          ChemicalStackTemplate output) {
        super(StructuralRestorationBookInfo::new, StructuralRestorationBookCategory.MISC);
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.thirdInput = thirdInput;
        this.output = output;
    }

    public static StructuralRestorationSynthesisRecipeBuilder structuralRestorationSynthesis(ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput,
          @Nullable ChemicalStackIngredient thirdInput, ChemicalStackTemplate output) {
        return new StructuralRestorationSynthesisRecipeBuilder(firstInput, secondInput, thirdInput, output);
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return getDefaultRecipeId(output);
    }

    @Override
    protected StructuralRestorationSynthesisRecipe asRecipe() {
        return new StructuralRestorationSynthesisRecipe(commonInfo(), bookInfo(), firstInput, secondInput, thirdInput, experience(), output);
    }
}
