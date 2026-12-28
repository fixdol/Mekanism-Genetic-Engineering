package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory.DropsReproductionBookInfo;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.Nullable;

public class DropsReproductionRecipeBuilder extends MekanismRecipeBuilder<DropsReproductionBookCategory, DropsReproductionBookInfo, DropsReproductionRecipeBuilder> {

    private final ChemicalStackIngredient input;
    private final ItemStackTemplate firstOutput;
    @Nullable
    private ItemStackTemplate secondOutput;
    private double secondChance;
    @Nullable
    private ItemStackTemplate thirdOutput;
    private double thirdChance;

    private DropsReproductionRecipeBuilder(ChemicalStackIngredient input, ItemStackTemplate firstOutput) {
        super(DropsReproductionBookInfo::new, DropsReproductionBookCategory.MISC);
        this.input = input;
        this.firstOutput = firstOutput;
    }

    public static DropsReproductionRecipeBuilder dropsReproduction(ChemicalStackIngredient input, ItemStackTemplate firstOutput) {
        return new DropsReproductionRecipeBuilder(input, firstOutput);
    }

    public DropsReproductionRecipeBuilder secondOutput(ItemStackTemplate output, double chance) {
        this.secondOutput = output;
        this.secondChance = chance;
        return this;
    }

    public DropsReproductionRecipeBuilder thirdOutput(ItemStackTemplate output, double chance) {
        if (secondOutput == null) {
            throw new IllegalStateException("A third output requires a second output.");
        }
        this.thirdOutput = output;
        this.thirdChance = chance;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(firstOutput);
    }

    @Override
    protected DropsReproductionRecipe asRecipe() {
        return new DropsReproductionRecipe(commonInfo(), bookInfo(), input, experience(), firstOutput, secondOutput, secondChance, thirdOutput, thirdChance);
    }
}
