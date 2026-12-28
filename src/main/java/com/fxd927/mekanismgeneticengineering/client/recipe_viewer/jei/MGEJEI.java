package com.fxd927.mekanismgeneticengineering.client.recipe_viewer.jei;

import com.fxd927.mekanismgeneticengineering.client.recipe_viewer.MGERecipeViewerRecipeType;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import mekanism.client.recipe_viewer.jei.CatalystRegistryHelper;
import mekanism.client.recipe_viewer.jei.MekanismJEI;
import mekanism.client.recipe_viewer.jei.RecipeRegistryHelper;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.resources.Identifier;

/**
 * JEI 連携。Mekanism 10.8 の JEI 用の部品（HolderRecipeCategory など）をそのまま使っている。
 * 機械 GUI の矢印クリックや、レシピの「＋」ボタンでの自動配置は Mekanism 側が全機械まとめて登録しているので、ここでは不要。
 */
@JeiPlugin
public class MGEJEI implements IModPlugin {

    @Override
    public Identifier getPluginUid() {
        //JEI がこのクラスを作る時点ではまだ他のクラスが読み込まれていないかもしれないので、文字列の定数を直接使う
        return Identifier.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registry) {
        //中身（ケミカルなど）が違う機械や注射器を、JEI で別のものとして扱う
        MekanismJEI.registerItemSubtypes(registry, MGEItems.ITEMS.getEntries());
        MekanismJEI.registerItemSubtypes(registry, MGEBlocks.BLOCKS.getSecondaryEntries());
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        registry.addRecipeCategories(
              new GeneAnalysisRecipeCategory(guiHelper, MGERecipeViewerRecipeType.GENE_ANALYSIS),
              new StructuralRestorationSynthesisRecipeCategory(guiHelper, MGERecipeViewerRecipeType.STRUCTURAL_RESTORATION_SYNTHESIS),
              new NuclearAcidCentrifugeRecipeCategory(guiHelper, MGERecipeViewerRecipeType.NUCLEAR_ACID_CENTRIFUGE),
              new DropsReproductionRecipeCategory(guiHelper, MGERecipeViewerRecipeType.DROPS_REPRODUCTION)
        );
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registry) {
        CatalystRegistryHelper.register(registry, MGERecipeViewerRecipeType.GENE_ANALYSIS, MGERecipeViewerRecipeType.STRUCTURAL_RESTORATION_SYNTHESIS,
              MGERecipeViewerRecipeType.NUCLEAR_ACID_CENTRIFUGE, MGERecipeViewerRecipeType.DROPS_REPRODUCTION);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registry) {
        RecipeRegistryHelper.register(registry, MGERecipeViewerRecipeType.GENE_ANALYSIS, MGERecipeType.GENE_ANALYSIS);
        RecipeRegistryHelper.register(registry, MGERecipeViewerRecipeType.STRUCTURAL_RESTORATION_SYNTHESIS, MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS);
        RecipeRegistryHelper.register(registry, MGERecipeViewerRecipeType.NUCLEAR_ACID_CENTRIFUGE, MGERecipeType.NUCLEAR_ACID_CENTRIFUGE);
        RecipeRegistryHelper.register(registry, MGERecipeViewerRecipeType.DROPS_REPRODUCTION, MGERecipeType.DROPS_REPRODUCTION);
    }
}
