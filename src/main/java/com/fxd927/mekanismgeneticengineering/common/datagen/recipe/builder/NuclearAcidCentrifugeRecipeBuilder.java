package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder;

import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory.NuclearAcidCentrifugingBookInfo;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.datagen.recipe.MekanismRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

public class NuclearAcidCentrifugeRecipeBuilder extends MekanismRecipeBuilder<NuclearAcidCentrifugingBookCategory, NuclearAcidCentrifugingBookInfo,
      NuclearAcidCentrifugeRecipeBuilder> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient firstInput;
    private final ChemicalStackIngredient secondInput;
    private final ChemicalStackTemplate output;

    private NuclearAcidCentrifugeRecipeBuilder(ItemStackIngredient itemInput, ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput,
          ChemicalStackTemplate output) {
        super(NuclearAcidCentrifugingBookInfo::new, NuclearAcidCentrifugingBookCategory.MISC);
        this.itemInput = itemInput;
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.output = output;
    }

    public static NuclearAcidCentrifugeRecipeBuilder nuclearAcidCentrifuge(ItemStackIngredient itemInput, ChemicalStackIngredient firstInput,
          ChemicalStackIngredient secondInput, ChemicalStackTemplate output) {
        return new NuclearAcidCentrifugeRecipeBuilder(itemInput, firstInput, secondInput, output);
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return getDefaultRecipeId(output);
    }

    @Override
    protected NuclearAcidCentrifugeRecipe asRecipe() {
        return new NuclearAcidCentrifugeRecipe(commonInfo(), bookInfo(), itemInput, firstInput, secondInput, experience(), output);
    }
}
