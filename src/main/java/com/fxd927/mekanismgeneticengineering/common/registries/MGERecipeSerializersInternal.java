package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * レシピの読み書き（シリアライザ）の登録。26.x では RecipeSerializer が「MapCodec + StreamCodec を持つだけの入れ物」になった。
 */
public class MGERecipeSerializersInternal {

    private MGERecipeSerializersInternal() {
    }

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MGERecipeTypes.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<GeneAnalysisRecipe>> GENE_ANALYSIS = RECIPE_SERIALIZERS.register(
          MGERecipeTypes.NAME_GENE_ANALYSIS.getPath(), () -> new RecipeSerializer<>(GeneAnalysisRecipe.MAP_CODEC, GeneAnalysisRecipe.STREAM_CODEC));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<StructuralRestorationSynthesisRecipe>> STRUCTURAL_RESTORATION_SYNTHESIS = RECIPE_SERIALIZERS.register(
          MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS.getPath(),
          () -> new RecipeSerializer<>(StructuralRestorationSynthesisRecipe.MAP_CODEC, StructuralRestorationSynthesisRecipe.STREAM_CODEC));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<NuclearAcidCentrifugeRecipe>> NUCLEAR_ACID_CENTRIFUGE = RECIPE_SERIALIZERS.register(
          MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE.getPath(), () -> new RecipeSerializer<>(NuclearAcidCentrifugeRecipe.MAP_CODEC, NuclearAcidCentrifugeRecipe.STREAM_CODEC));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DropsReproductionRecipe>> DROPS_REPRODUCTION = RECIPE_SERIALIZERS.register(
          MGERecipeTypes.NAME_DROPS_REPRODUCTION.getPath(), () -> new RecipeSerializer<>(DropsReproductionRecipe.MAP_CODEC, DropsReproductionRecipe.STREAM_CODEC));
}
