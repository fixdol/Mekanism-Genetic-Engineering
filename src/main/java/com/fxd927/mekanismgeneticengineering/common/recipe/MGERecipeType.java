package com.fxd927.mekanismgeneticengineering.common.recipe;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory.DropsReproductionBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory.GeneAnalysisBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory.NuclearAcidCentrifugingBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory.StructuralRestorationBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.ItemBiChemicalRecipeInput;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.TriChemicalRecipeInput;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.NuclearAcidCentrifugeRecipeCache;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.StructuralRestorationRecipeCache;
import com.fxd927.mekanismgeneticengineering.common.registries.MGERecipeBookCategories;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.registration.impl.RecipeTypeDeferredRegister;
import mekanism.common.registration.impl.RecipeTypeRegistryObject;

/**
 * このmodのレシピの種類の登録。1.21.1 版では MGERecipeType という独自クラスを作っていたが、
 * Mekanism 10.8 では MekanismRecipeType がそのまま使えるようになったので、それを登録するだけにした。
 * <p>
 * 注意: MekanismRecipeType はレシピ本の種類（RecipeBookType）を「MEKANISMGENETICENGINEERING_GENE_ANALYSIS」のような名前で探す。
 * その名前は META-INF/enumextensions.json で追加している。
 */
public class MGERecipeType {

    private MGERecipeType() {
    }

    public static final RecipeTypeDeferredRegister RECIPE_TYPES = new RecipeTypeDeferredRegister(MGERecipeTypes.MODID);

    public static final RecipeTypeRegistryObject<SingleChemicalRecipeInput, GeneAnalysisBookCategory, GeneAnalysisBookInfo, GeneAnalysisRecipe, SingleChemical<GeneAnalysisRecipe>> GENE_ANALYSIS =
          RECIPE_TYPES.registerMek(MGERecipeTypes.NAME_GENE_ANALYSIS.getPath(), id -> new MekanismRecipeType<>(id, MGERecipeBookCategories.GENE_ANALYSIS,
                recipeType -> new SingleChemical<>(recipeType, GeneAnalysisRecipe::getInput)));

    public static final RecipeTypeRegistryObject<TriChemicalRecipeInput, StructuralRestorationBookCategory, StructuralRestorationBookInfo, StructuralRestorationSynthesisRecipe, StructuralRestorationRecipeCache> STRUCTURAL_RESTORATION_SYNTHESIS =
          RECIPE_TYPES.registerMek(MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS.getPath(), id -> new MekanismRecipeType<>(id, MGERecipeBookCategories.STRUCTURAL_RESTORATION_SYNTHESIS,
                StructuralRestorationRecipeCache::new));

    public static final RecipeTypeRegistryObject<ItemBiChemicalRecipeInput, NuclearAcidCentrifugingBookCategory, NuclearAcidCentrifugingBookInfo, NuclearAcidCentrifugeRecipe, NuclearAcidCentrifugeRecipeCache> NUCLEAR_ACID_CENTRIFUGE =
          RECIPE_TYPES.registerMek(MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE.getPath(), id -> new MekanismRecipeType<>(id, MGERecipeBookCategories.NUCLEAR_ACID_CENTRIFUGE,
                NuclearAcidCentrifugeRecipeCache::new));

    public static final RecipeTypeRegistryObject<SingleChemicalRecipeInput, DropsReproductionBookCategory, DropsReproductionBookInfo, DropsReproductionRecipe, SingleChemical<DropsReproductionRecipe>> DROPS_REPRODUCTION =
          RECIPE_TYPES.registerMek(MGERecipeTypes.NAME_DROPS_REPRODUCTION.getPath(), id -> new MekanismRecipeType<>(id, MGERecipeBookCategories.DROPS_REPRODUCTION,
                recipeType -> new SingleChemical<>(recipeType, DropsReproductionRecipe::getInput)));

    /**
     * レシピの再読み込みのときに、このmodのレシピの検索キャッシュを消す。
     */
    public static void clearCache() {
        MekanismRecipeType.clearCache(RECIPE_TYPES);
    }
}
