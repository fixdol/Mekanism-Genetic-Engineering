package com.fxd927.mekanismgeneticengineering.api.recipes;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * このmodのレシピの読み書き（シリアライザ）への参照。実際の登録は common.registries.MGERecipeSerializersInternal で行う。
 */
public class MGERecipeSerializers {

    private MGERecipeSerializers() {
    }

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<GeneAnalysisRecipe>> GENE_ANALYSIS =
          DeferredHolder.create(Registries.RECIPE_SERIALIZER, MGERecipeTypes.NAME_GENE_ANALYSIS);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<StructuralRestorationSynthesisRecipe>> STRUCTURAL_RESTORATION_SYNTHESIS =
          DeferredHolder.create(Registries.RECIPE_SERIALIZER, MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<NuclearAcidCentrifugeRecipe>> NUCLEAR_ACID_CENTRIFUGE =
          DeferredHolder.create(Registries.RECIPE_SERIALIZER, MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DropsReproductionRecipe>> DROPS_REPRODUCTION =
          DeferredHolder.create(Registries.RECIPE_SERIALIZER, MGERecipeTypes.NAME_DROPS_REPRODUCTION);
}
