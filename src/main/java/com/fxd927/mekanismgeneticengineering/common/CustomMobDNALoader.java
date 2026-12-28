package com.fxd927.mekanismgeneticengineering.common;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.Chemical;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.EntityType;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

/**
 * data/&lt;名前空間&gt;/mob_dna/*.json から「モブ → DNA」の追加の対応を読む。
 * <pre>{"entity": "minecraft:iron_golem", "chemical": "mekanismgeneticengineering:iron_golem_dna"}</pre>
 * ケミカルはデータパックの登録なので、ここではまだ存在を確かめられない。存在の確認は注射器で使うときに行う。
 */
public class CustomMobDNALoader implements ResourceManagerReloadListener {

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String DIRECTORY = "mob_dna";
    private static final Map<EntityType<?>, ResourceKey<Chemical>> CUSTOM_MAPPINGS = new HashMap<>();

    @Override
    public void onResourceManagerReload(ResourceManager resourceManager) {
        CUSTOM_MAPPINGS.clear();
        Map<Identifier, Resource> resources = resourceManager.listResources(DIRECTORY, id -> id.getPath().endsWith(".json"));
        for (Map.Entry<Identifier, Resource> entry : resources.entrySet()) {
            Identifier file = entry.getKey();
            try (Reader reader = entry.getValue().openAsReader()) {
                JsonElement json = JsonParser.parseReader(reader);
                JsonObject obj = json.getAsJsonObject();
                String entityId = obj.get("entity").getAsString();
                String chemicalId = obj.get("chemical").getAsString();

                EntityType<?> entity = BuiltInRegistries.ENTITY_TYPE.getOptional(Identifier.parse(entityId)).orElse(null);
                if (entity == null) {
                    LOGGER.warn("mob_dna/{}: unknown entity '{}', skipped", file, entityId);
                    continue;
                }
                //名前空間を省略したら、このmodのケミカルとして扱う
                Identifier chemicalRL = chemicalId.contains(":") ? Identifier.parse(chemicalId) : MekanismGeneticEngineering.rl(chemicalId);
                CUSTOM_MAPPINGS.put(entity, ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, chemicalRL));
            } catch (Exception e) {
                LOGGER.warn("mob_dna/{}: invalid json ({}), skipped", file, e.getMessage());
            }
        }
    }

    @Nullable
    public static ResourceKey<Chemical> getCustomDNA(EntityType<?> type) {
        return CUSTOM_MAPPINGS.get(type);
    }
}
