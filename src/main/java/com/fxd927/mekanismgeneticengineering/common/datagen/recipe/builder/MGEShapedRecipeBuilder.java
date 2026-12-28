package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe.CraftingBookInfo;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;

public class MGEShapedRecipeBuilder extends MekanismRecipeBuilder<CraftingBookCategory, CraftingBookInfo, MGEShapedRecipeBuilder> {

    private final ItemStackTemplate result;
    private final Map<Character, Ingredient> key = new LinkedHashMap<>();
    private List<String> rows = List.of();

    private MGEShapedRecipeBuilder(ItemStackTemplate result) {
        super(CraftingBookInfo::new, CraftingBookCategory.MISC);
        this.result = result;
    }

    public static MGEShapedRecipeBuilder shaped(Holder<Item> result) {
        return new MGEShapedRecipeBuilder(new ItemStackTemplate(result, 1));
    }

    public MGEShapedRecipeBuilder pattern(String... rows) {
        if (!this.rows.isEmpty()) {
            throw new IllegalStateException("Recipe pattern has already been set!");
        }
        this.rows = Arrays.asList(rows);
        return this;
    }

    public MGEShapedRecipeBuilder define(char symbol, Holder<Item> item) {
        return define(symbol, Ingredient.of(HolderSet.direct(item)));
    }

    public MGEShapedRecipeBuilder define(char symbol, HolderSet<Item> tag) {
        return define(symbol, Ingredient.of(tag));
    }

    public MGEShapedRecipeBuilder define(char symbol, Ingredient ingredient) {
        if (key.containsKey(symbol)) {
            throw new IllegalArgumentException("Symbol '" + symbol + "' is already defined!");
        } else if (symbol == ' ') {
            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
        }
        key.put(symbol, ingredient);
        return this;
    }

    @Override
    public MGEShapedRecipeBuilder experience(float experience) {
        throw new UnsupportedOperationException("Crafting recipes cannot have an experience value set");
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }

    @Override
    protected Recipe<?> asRecipe() {
        return new ShapedRecipe(commonInfo(), bookInfo(), ShapedRecipePattern.of(key, rows), result);
    }
}
