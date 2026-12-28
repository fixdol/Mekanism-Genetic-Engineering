package com.fxd927.mekanismgeneticengineering.common.config;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mekanism.common.config.IMekanismConfig;
import mekanism.common.config.MekanismConfigHelper;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.event.config.ModConfigEvent;

/**
 * このmodの設定。
 * <p>
 * Mekanism 10.8 では機械のエネルギー容量の設定が無くなり、「消費量 × 処理時間」から自動で決まるようになった。
 * そのため 1.21.1 版の mge-machine-storage は廃止して、消費量の設定（mge-machine-usage）だけにした。
 */
public class MGEConfig {

    private MGEConfig() {
    }

    private static final Map<IConfigSpec, IMekanismConfig> KNOWN_CONFIGS = new HashMap<>();
    public static final MGEUsageConfig usage = new MGEUsageConfig();

    public static void registerConfigs(ModContainer modContainer) {
        MekanismConfigHelper.registerConfig(KNOWN_CONFIGS, modContainer, usage);
    }

    public static void onConfigLoad(ModConfigEvent configEvent) {
        MekanismConfigHelper.onConfigLoad(configEvent, MekanismGeneticEngineering.MODID, KNOWN_CONFIGS);
    }

    public static Collection<IMekanismConfig> getConfigs() {
        return Collections.unmodifiableCollection(KNOWN_CONFIGS.values());
    }
}
