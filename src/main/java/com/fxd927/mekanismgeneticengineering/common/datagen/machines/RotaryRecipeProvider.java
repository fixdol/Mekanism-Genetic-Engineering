package com.fxd927.mekanismgeneticengineering.common.datagen.machines;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.tags.MGETags;
import mekanism.api.chemical.Chemical;
import mekanism.api.datagen.recipe.builder.RotaryRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registration.impl.DeferredChemical;
import net.minecraft.core.Holder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class RotaryRecipeProvider {

    private RotaryRecipeProvider() {
    }

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "rotary/";
        addRotaryCondensentratorRecipe(recipeOutput, basePath, MGEChemicals.METHANE, MGEFluids.METHANE, MGETags.Fluids.METHANE);
        addRotaryCondensentratorRecipe(recipeOutput, basePath, MGEChemicals.CHLOROFORM, MGEFluids.CHLOROFORM, MGETags.Fluids.CHLOROFORM);
        addRotaryCondensentratorRecipe(recipeOutput, basePath, MGEChemicals.PHENOL, MGEFluids.PHENOL, MGETags.Fluids.PHENOL);
    }

    private static void addRotaryCondensentratorRecipe(RecipeOutput recipeOutput, String basePath, DeferredChemical<Chemical> chemical, Holder<Fluid> fluidOutput, TagKey<Fluid> fluidInput) {
        RotaryRecipeBuilder.rotary(
                IngredientCreatorAccess.fluid().from(fluidInput, 1),
                IngredientCreatorAccess.chemicalStack().fromHolder(chemical, 1),
                chemical.asStack(1),
                new FluidStack(fluidOutput, 1)
        ).build(recipeOutput, MekanismGeneticEngineering.rl(basePath + chemical.getName()));
    }
}