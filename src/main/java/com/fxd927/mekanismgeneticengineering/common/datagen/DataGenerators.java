package com.fxd927.mekanismgeneticengineering.common.datagen;

import com.electronwill.nightconfig.core.CommentedConfig;
import com.electronwill.nightconfig.core.InMemoryCommentedFormat;
import com.electronwill.nightconfig.core.concurrent.SynchronizedConfig;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.providers.*;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ConfigTracker;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.util.ObfuscationReflectionHelper;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.function.Function;

@EventBusSubscriber(modid = MekanismGeneticEngineering.MODID)
public class DataGenerators {

    //Mekanism の MekanismDataGenerator#bootstrapConfigs と同じ仕組みで、設定ファイルを既定値で読み込んだことにする
    private static final Constructor<?> LOADED_CONFIG;
    private static final Method SET_CONFIG;

    static {
        Class<?> loadedConfig;
        try {
            loadedConfig = Class.forName("net.neoforged.fml.config.LoadedConfig");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        LOADED_CONFIG = ObfuscationReflectionHelper.findConstructor(loadedConfig, CommentedConfig.class, Path.class, ModConfig.class);
        SET_CONFIG = ObfuscationReflectionHelper.findMethod(ModConfig.class, "setConfig", loadedConfig, Function.class);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        //ルートテーブルを作るときに、中身を調べるため機械のブロックエンティティを仮に作る。
        //機械はエネルギー容量などを設定から読むが、datagen では設定が読み込まれていないので落ちる。
        //Mekanism と同じく、このmodと Mekanism の設定を既定値で読み込んだことにしておく。
        bootstrapConfigs(MekanismGeneticEngineering.MODID);
        bootstrapConfigs("mekanism");
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeServer(), new ModRecipeProvider(output, event.getLookupProvider()));
        generator.addProvider(event.includeServer(), new ModLootTableProvider(output, event.getLookupProvider()));
        generator.addProvider(event.includeServer(), new MGEBlockTagsProvider(output, event.getLookupProvider(), existingFileHelper));
        generator.addProvider(event.includeServer(), new MGEFluidTagsProvider(output, event.getLookupProvider(), existingFileHelper));
        generator.addProvider(event.includeClient(), new MGEBlockStateProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new MGEItemModelProvider(output, existingFileHelper));
        //generator.addProvider(event.includeServer(), new AdvancementProvider(output, event.getLookupProvider(), existingFileHelper, List.of(new ModAdvancementProvider())));
        //generator.addProvider(event.includeServer(), new ModDataMapProvider(output, event.getLookupProvider()));

        // Language Generation
        generator.addProvider(event.includeClient(), new LanguageGenerator(output));
        //generator.addProvider(event.includeClient(), new LanguageGenerator.ESES(output));
        //generator.addProvider(event.includeClient(), new LanguageGenerator.ESES(output, "es_ar"));
        //generator.addProvider(event.includeClient(), new LanguageGenerator.ESES(output, "es_mx"));
        generator.addProvider(event.includeClient(), new LanguageGenerator.JAJP(output));
        //generator.addProvider(event.includeClient(), new LanguageGenerator.ZHCN(output));
    }

    @SuppressWarnings("unchecked")
    private static void bootstrapConfigs(String modid) {
        EnumMap<ModConfig.Type, Set<ModConfig>> configSets = ObfuscationReflectionHelper.getPrivateValue(ConfigTracker.class, ConfigTracker.INSTANCE, "configSets");
        if (configSets == null) {
            return;
        }
        for (Set<ModConfig> configs : configSets.values()) {
            for (ModConfig config : configs) {
                if (config.getModId().equals(modid)) {
                    CommentedConfig commentedConfig = new SynchronizedConfig(InMemoryCommentedFormat.defaultInstance(), LinkedHashMap::new);
                    config.getSpec().correct(commentedConfig);
                    try {
                        SET_CONFIG.invoke(config, LOADED_CONFIG.newInstance(commentedConfig, null, config),
                                (Function<ModConfig, ModConfigEvent>) ModConfigEvent.Loading::new);
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}
