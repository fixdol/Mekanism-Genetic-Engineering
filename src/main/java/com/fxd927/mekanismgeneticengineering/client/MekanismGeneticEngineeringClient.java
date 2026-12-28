package com.fxd927.mekanismgeneticengineering.client;

import com.fxd927.mekanismgeneticengineering.client.registries.MGEMenuScreens;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.registries.MGERecipeBookCategories;
import mekanism.api.recipes.book.MekanismBookCategory;
import mekanism.client.ClientRegistrationUtil;
import mekanism.common.registration.impl.RecipeBookCategoryDeferredRegister.MekanismRecipeBookTypes;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterRecipeBookSearchCategoriesEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

/**
 * クライアント側だけの登録（画面・液体の見た目・レシピ本のタブ）。
 */
@Mod(value = MekanismGeneticEngineering.MODID, dist = Dist.CLIENT)
public class MekanismGeneticEngineeringClient {

    public MekanismGeneticEngineeringClient(ModContainer container, IEventBus modEventBus) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        MGEMenuScreens.SCREENS.register(modEventBus);
        modEventBus.addListener(RegisterClientExtensionsEvent.class, MekanismGeneticEngineeringClient::registerClientExtensions);
        modEventBus.addListener(RegisterFluidModelsEvent.class, event -> ClientRegistrationUtil.registerFluidModels(event, MGEFluids.FLUIDS));
        modEventBus.addListener(RegisterRecipeBookSearchCategoriesEvent.class, MekanismGeneticEngineeringClient::registerRecipeBookTabs);
        //サーバーからレシピが届いたら、このmodの機械のレシピ検索キャッシュを消す
        NeoForge.EVENT_BUS.addListener(RecipesReceivedEvent.class, event -> MGERecipeType.clearCache());
    }

    private static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        ClientRegistrationUtil.registerBlockExtensions(event, MGEBlocks.BLOCKS);
        ClientRegistrationUtil.registerFluidExtensions(event, MGEFluids.FLUIDS);
    }

    /**
     * 機械 GUI のレシピ本のタブ（Mekanism の ClientRegistration.registerRecipeBookTabs と同じ）。
     */
    private static void registerRecipeBookTabs(RegisterRecipeBookSearchCategoriesEvent event) {
        for (MekanismRecipeBookTypes type : MGERecipeBookCategories.RECIPE_BOOK_CATEGORIES.getTypes()) {
            event.register(type, type.categories().stream().map(MekanismBookCategory::toRecipeBookCategory).toArray(RecipeBookCategory[]::new));
        }
    }
}
