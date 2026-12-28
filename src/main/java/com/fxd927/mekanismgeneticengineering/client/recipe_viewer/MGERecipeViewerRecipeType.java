package com.fxd927.mekanismgeneticengineering.client.recipe_viewer;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import mekanism.client.recipe_viewer.type.RVRecipeTypeWrapper;

/**
 * JEI のカテゴリ（と機械 GUI の矢印をクリックしたときの行き先）。
 * 1.21.1 版の MGERVRecipeTypeWrapper は、10.8 の Mekanism 版がこのmodのレシピの種類も受け付けるようになったので不要になった。
 */
public class MGERecipeViewerRecipeType {

    private MGERecipeViewerRecipeType() {
    }

    public static final RVRecipeTypeWrapper<?, ?, ?, GeneAnalysisRecipe, ?> GENE_ANALYSIS =
          new RVRecipeTypeWrapper<>(MGERecipeType.GENE_ANALYSIS, GeneAnalysisRecipe.class, -3, -3, 170, 80, MGEBlocks.GENE_ANALYZER);
    public static final RVRecipeTypeWrapper<?, ?, ?, StructuralRestorationSynthesisRecipe, ?> STRUCTURAL_RESTORATION_SYNTHESIS =
          new RVRecipeTypeWrapper<>(MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS, StructuralRestorationSynthesisRecipe.class, -3, -3, 170, 80, MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE);
    public static final RVRecipeTypeWrapper<?, ?, ?, NuclearAcidCentrifugeRecipe, ?> NUCLEAR_ACID_CENTRIFUGE =
          new RVRecipeTypeWrapper<>(MGERecipeType.NUCLEAR_ACID_CENTRIFUGE, NuclearAcidCentrifugeRecipe.class, -3, -3, 170, 80, MGEBlocks.NUCLEAR_ACID_CENTRIFUGE);
    public static final RVRecipeTypeWrapper<?, ?, ?, DropsReproductionRecipe, ?> DROPS_REPRODUCTION =
          new RVRecipeTypeWrapper<>(MGERecipeType.DROPS_REPRODUCTION, DropsReproductionRecipe.class, -3, -3, 170, 80, MGEBlocks.DROPS_REPRODUCER);
}
