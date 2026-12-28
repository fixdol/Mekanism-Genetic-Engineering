package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.DropsReproductionRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.GeneAnalysisRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.NuclearAcidCentrifugeRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.StructuralRestorationSynthesisRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.common.MGELang;
import mekanism.common.registration.impl.RecipeBookCategoryDeferredRegister;
import mekanism.common.registration.impl.RecipeBookCategoryDeferredRegister.MekanismRecipeBookTypes;

/**
 * レシピ本のカテゴリの登録（Mekanism 10.8 の MekanismRecipeBookCategories と同じ）。
 */
public class MGERecipeBookCategories {

    private MGERecipeBookCategories() {
    }

    public static final RecipeBookCategoryDeferredRegister RECIPE_BOOK_CATEGORIES = new RecipeBookCategoryDeferredRegister(MGERecipeTypes.MODID);

    public static final MekanismRecipeBookTypes GENE_ANALYSIS = RECIPE_BOOK_CATEGORIES.registerAll(MGERecipeTypes.NAME_GENE_ANALYSIS,
          MGELang.RECIPE_BOOK_TOGGLE_GENE_ANALYSIS, GeneAnalysisBookCategory.values(), display -> display instanceof GeneAnalysisRecipeDisplay);
    public static final MekanismRecipeBookTypes STRUCTURAL_RESTORATION_SYNTHESIS = RECIPE_BOOK_CATEGORIES.registerAll(MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS,
          MGELang.RECIPE_BOOK_TOGGLE_STRUCTURAL_RESTORATION_SYNTHESIS, StructuralRestorationBookCategory.values(), display -> display instanceof StructuralRestorationSynthesisRecipeDisplay);
    public static final MekanismRecipeBookTypes NUCLEAR_ACID_CENTRIFUGE = RECIPE_BOOK_CATEGORIES.registerAll(MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE,
          MGELang.RECIPE_BOOK_TOGGLE_NUCLEAR_ACID_CENTRIFUGE, NuclearAcidCentrifugingBookCategory.values(), display -> display instanceof NuclearAcidCentrifugeRecipeDisplay);
    public static final MekanismRecipeBookTypes DROPS_REPRODUCTION = RECIPE_BOOK_CATEGORIES.registerAll(MGERecipeTypes.NAME_DROPS_REPRODUCTION,
          MGELang.RECIPE_BOOK_TOGGLE_DROPS_REPRODUCTION, DropsReproductionBookCategory.values(), display -> display instanceof DropsReproductionRecipeDisplay);
}
