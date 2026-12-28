package com.fxd927.mekanismgeneticengineering.common;

import com.fxd927.mekanismgeneticengineering.common.config.MGEConfig;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEContainerTypes;
import com.fxd927.mekanismgeneticengineering.common.registries.MGECreativeTabs;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import com.fxd927.mekanismgeneticengineering.common.registries.MGERecipeBookCategories;
import com.fxd927.mekanismgeneticengineering.common.registries.MGERecipeDisplays;
import com.fxd927.mekanismgeneticengineering.common.registries.MGERecipeSerializersInternal;
import com.fxd927.mekanismgeneticengineering.common.registries.MGETileEntityTypes;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

@Mod(MekanismGeneticEngineering.MODID)
public class MekanismGeneticEngineering {

    public static final String MODID = "mekanismgeneticengineering";

    public MekanismGeneticEngineering(ModContainer modContainer, IEventBus modEventBus) {
        MGEConfig.registerConfigs(modContainer);
        modEventBus.addListener(ModConfigEvent.class, MGEConfig::onConfigLoad);
        //10.8 からケミカルはデータパックの登録。datagen で JSON を作るときに中身を渡す
        modEventBus.addListener(GatherDataRegistryEntriesEvent.class, MGEChemicals::bootstrap);
        addRegistrationListeners(modEventBus);

        //データ（レシピ・mob_dna）の再読み込み。Mekanism と同じく、他の mod がレシピを変えた後に動くよう優先度を低くする
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, AddServerReloadListenersEvent.class, this::addReloadListeners);
        //10.8 からレシピは必要なものだけクライアントに送られる。機械の GUI・JEI がレシピを使うので、このmodのレシピを全部送る
        NeoForge.EVENT_BUS.addListener(OnDatapackSyncEvent.class, event -> {
            for (Holder<RecipeType<?>> entry : MGERecipeType.RECIPE_TYPES.getEntries()) {
                event.sendRecipes(entry.value());
            }
        });
    }

    private void addRegistrationListeners(IEventBus modEventBus) {
        MGEItems.ITEMS.register(modEventBus);
        MGEBlocks.BLOCKS.register(modEventBus);
        MGEFluids.FLUIDS.register(modEventBus);
        MGEContainerTypes.CONTAINER_TYPES.register(modEventBus);
        MGETileEntityTypes.TILE_ENTITY_TYPES.register(modEventBus);
        MGECreativeTabs.CREATIVE_TABS.register(modEventBus);
        MGERecipeType.RECIPE_TYPES.register(modEventBus);
        MGERecipeSerializersInternal.RECIPE_SERIALIZERS.register(modEventBus);
        MGERecipeDisplays.RECIPE_DISPLAY_TYPE.register(modEventBus);
        MGERecipeBookCategories.RECIPE_BOOK_CATEGORIES.register(modEventBus);
    }

    private void addReloadListeners(AddServerReloadListenersEvent event) {
        //レシピが変わったら、このmodの機械のレシピ検索キャッシュを消す（Mekanism は自分の分しか消さない）
        event.addListener(rl("recipe_cache_manager"), (ResourceManagerReloadListener) resourceManager -> MGERecipeType.clearCache());
        //data/<名前空間>/mob_dna/*.json
        event.addListener(rl("mob_dna"), new CustomMobDNALoader());
    }

    public static Identifier rl(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
