package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.AbstractCookingRecipe.CookingBookInfo;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmeltingRecipe;

public class MGECookingRecipeBuilder<RECIPE extends AbstractCookingRecipe> extends MekanismRecipeBuilder<CookingBookCategory, CookingBookInfo, MGECookingRecipeBuilder<RECIPE>> {

    private final AbstractCookingRecipe.Factory<RECIPE> factory;
    private final ItemStackTemplate result;
    private final Ingredient ingredient;
    private final int cookingTime;

    private MGECookingRecipeBuilder(Holder<Item> result, Ingredient ingredient, int cookingTime, AbstractCookingRecipe.Factory<RECIPE> factory) {
        super(CookingBookInfo::new, CookingBookCategory.MISC);
        this.result = new ItemStackTemplate(result, 1);
        this.ingredient = ingredient;
        this.cookingTime = cookingTime;
        this.factory = factory;
    }

    public static MGECookingRecipeBuilder<SmeltingRecipe> smelting(Holder<Item> result, Ingredient ingredient, int cookingTime) {
        return new MGECookingRecipeBuilder<>(result, ingredient, cookingTime, SmeltingRecipe::new);
    }

    public static MGECookingRecipeBuilder<BlastingRecipe> blasting(Holder<Item> result, Ingredient ingredient, int cookingTime) {
        return new MGECookingRecipeBuilder<>(result, ingredient, cookingTime, BlastingRecipe::new);
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }

    @Override
    protected RECIPE asRecipe() {
        return factory.create(commonInfo(), bookInfo(), ingredient, result, experience(), cookingTime);
    }
}
