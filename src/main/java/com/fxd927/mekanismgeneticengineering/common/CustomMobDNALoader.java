package com.fxd927.mekanismgeneticengineering.common;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.EntityType;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;

@SuppressWarnings("removal")
public class CustomMobDNALoader extends SimpleJsonResourceReloadListener {

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Map<EntityType<?>, Holder<Chemical>> CUSTOM_MAPPINGS = new HashMap<>();

    public CustomMobDNALoader() {
        super(new com.google.gson.Gson(), "mob_dna");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> jsons,
                         ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        CUSTOM_MAPPINGS.clear();

        for (var entry : jsons.entrySet()) {
            ResourceLocation file = entry.getKey();
            try {
                JsonObject obj = entry.getValue().getAsJsonObject();
                String entityId = obj.get("entity").getAsString();
                String chemicalId = obj.get("chemical").getAsString();

                EntityType<?> entity = EntityType.byString(entityId).orElse(null);
                if (entity == null) {
                    LOGGER.warn("mob_dna/{}: unknown entity '{}', skipped", file, entityId);
                    continue;
                }

                //名前空間を省略したら、このmodのケミカルとして扱う
                ResourceLocation chemRL = chemicalId.contains(":") ? ResourceLocation.parse(chemicalId) : MekanismGeneticEngineering.rl(chemicalId);
                //ケミカルの登録は「見つからないと空のケミカルを返す」ので、存在するかを先に確かめる
                Holder<Chemical> chemical = MekanismAPI.CHEMICAL_REGISTRY.getHolder(chemRL).orElse(null);
                if (chemical == null || chemical.value().isEmptyType()) {
                    LOGGER.warn("mob_dna/{}: unknown chemical '{}', skipped", file, chemicalId);
                    continue;
                }
                CUSTOM_MAPPINGS.put(entity, chemical);
            } catch (Exception e) {
                LOGGER.warn("mob_dna/{}: invalid json ({}), skipped", file, e.getMessage());
            }
        }
    }

    public static Holder<Chemical> getCustomDNA(EntityType<?> type) {
        return CUSTOM_MAPPINGS.get(type);
    }
}