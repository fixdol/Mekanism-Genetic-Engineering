package com.fxd927.mekanismgeneticengineering.common.datagen;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.lang.MGEEnglishLangProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.lang.MGEJapaneseLangProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.loot.MGEBlockLootTables;
import com.fxd927.mekanismgeneticengineering.common.datagen.model.MGEModelProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.MGERecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.tag.MGETagProvider;
import net.minecraft.data.loot.LootTableProvider.SubProviderEntry;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = MekanismGeneticEngineering.MODID)
public class DataGenerators {

    private DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(MGEEnglishLangProvider::new);
        event.addProvider(MGEJapaneseLangProvider::new);
        event.addProvider(MGEModelProvider::new);
        event.addProvider(MGETagProvider::new);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new SubProviderEntry(MGEBlockLootTables::new, LootContextParamSets.BLOCK))
              .recipe(MGERecipeProvider::new);
    }
}
