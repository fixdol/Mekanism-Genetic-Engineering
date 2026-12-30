package com.fxd927.mekanismgeneticengineering.common;

import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import org.jspecify.annotations.Nullable;

public enum MobDNAMapping {
    ALLAY("allay", MGEChemicals.ALLAY_DNA),
    ARMADILLO("armadillo", MGEChemicals.ARMADILLO_DNA),
    AXOLOTL("axolotl", MGEChemicals.AXOLOTL_DNA),
    BAT("bat", MGEChemicals.BAT_DNA),
    BEE("bee", MGEChemicals.BEE_DNA),
    BLAZE("blaze", MGEChemicals.BLAZE_DNA),
    BOGGED("bogged", MGEChemicals.BOGGED_DNA),
    BREEZE("breeze", MGEChemicals.BREEZE_DNA),
    CAMEL("camel", MGEChemicals.CAMEL_DNA),
    CAMEL_HUSK("camel_husk", MGEChemicals.CAMEL_HUSK_DNA),
    CAT("cat", MGEChemicals.CAT_DNA),
    CAVE_SPIDER("cave_spider", MGEChemicals.CAVE_SPIDER_DNA),
    CHICKEN("chicken", MGEChemicals.CHICKEN_DNA),
    COD("cod", MGEChemicals.COD_DNA),
    COW("cow", MGEChemicals.COW_DNA),
    CREEPER("creeper", MGEChemicals.CREEPER_DNA),
    DOLPHIN("dolphin", MGEChemicals.DOLPHIN_DNA),
    DONKEY("donkey", MGEChemicals.DONKEY_DNA),
    DROWNED("drowned", MGEChemicals.DROWNED_DNA),
    ELDER_GUARDIAN("elder_guardian", MGEChemicals.ELDER_GUARDIAN_DNA),
    ENDER_DRAGON("ender_dragon", MGEChemicals.ENDER_DRAGON_DNA),
    ENDERMAN("enderman", MGEChemicals.ENDERMAN_DNA),
    ENDERMITE("endermite", MGEChemicals.ENDERMITE_DNA),
    EVOKER("evoker", MGEChemicals.EVOKER_DNA),
    FOX("fox", MGEChemicals.FOX_DNA),
    FROG("frog", MGEChemicals.FROG_DNA),
    FROSTBITE("frostbite", MGEChemicals.FROSTBITE_DNA),
    GHAST("ghast", MGEChemicals.GHAST_DNA),
    GLOW_SQUID("glow_squid", MGEChemicals.GLOW_SQUID_DNA),
    GOAT("goat", MGEChemicals.GOAT_DNA),
    GUARDIAN("guardian", MGEChemicals.GUARDIAN_DNA),
    HAPPY_GHAST("happy_ghast", MGEChemicals.HAPPY_GHAST_DNA),
    HOGLIN("hoglin", MGEChemicals.HOGLIN_DNA),
    HORSE("horse", MGEChemicals.HORSE_DNA),
    HUSK("husk", MGEChemicals.HUSK_DNA),
    LLAMA("llama", MGEChemicals.LLAMA_DNA),
    MAGMA_CUBE("magma_cube", MGEChemicals.MAGMA_CUBE_DNA),
    MOOSHROOM("mooshroom", MGEChemicals.MOOSHROOM_DNA),
    MULE("mule", MGEChemicals.MULE_DNA),
    NAUTILUS("nautilus", MGEChemicals.NAUTILUS_DNA),
    OCELOT("ocelot", MGEChemicals.OCELOT_DNA),
    PANDA("panda", MGEChemicals.PANDA_DNA),
    PARCHED("parched", MGEChemicals.PARCHED_DNA),
    PARROT("parrot", MGEChemicals.PARROT_DNA),
    PHANTOM("phantom", MGEChemicals.PHANTOM_DNA),
    PIG("pig", MGEChemicals.PIG_DNA),
    PIGLIN("piglin", MGEChemicals.PIGLIN_DNA),
    PIGLIN_BRUTE("piglin_brute", MGEChemicals.PIGLIN_DNA),
    PILLAGER("pillager", MGEChemicals.PILLAGER_DNA),
    POLAR_BEAR("polar_bear", MGEChemicals.POLAR_BEAR_DNA),
    PUFFERFISH("pufferfish", MGEChemicals.PUFFERFISH_DNA),
    RABBIT("rabbit", MGEChemicals.RABBIT_DNA),
    RAVAGER("ravager", MGEChemicals.RAVAGER_DNA),
    SALMON("salmon", MGEChemicals.SALMON_DNA),
    SHEEP("sheep", MGEChemicals.SHEEP_DNA),
    SHULKER("shulker", MGEChemicals.SHULKER_DNA),
    SILVERFISH("silverfish", MGEChemicals.SILVERFISH_DNA),
    SKELETON("skeleton", MGEChemicals.SKELETON_DNA),
    SLIME("slime", MGEChemicals.SLIME_DNA),
    SNIFFER("sniffer", MGEChemicals.SNIFFER_DNA),
    SPIDER("spider", MGEChemicals.SPIDER_DNA),
    SQUID("squid", MGEChemicals.SQUID_DNA),
    STRAY("stray", MGEChemicals.STRAY_DNA),
    STRIDER("strider", MGEChemicals.STRIDER_DNA),
    SULFUR_CUBE("sulfur_cube", MGEChemicals.SULFUR_CUBE_DNA),
    TADPOLE("tadpole", MGEChemicals.FROG_DNA),
    TRADER_LLAMA("trader_llama", MGEChemicals.LLAMA_DNA),
    TROPICAL_FISH("tropical_fish", MGEChemicals.TROPICAL_FISH_DNA),
    TURTLE("turtle", MGEChemicals.TURTLE_DNA),
    VEX("vex", MGEChemicals.VEX_DNA),
    VILLAGER("villager", MGEChemicals.VILLAGER_DNA),
    VINDICATOR("vindicator", MGEChemicals.VINDICATOR_DNA),
    WANDERING_TRADER("wandering_trader", MGEChemicals.VILLAGER_DNA),
    WARDEN("warden", MGEChemicals.WARDEN_DNA),
    WITCH("witch", MGEChemicals.WITCH_DNA),
    WITHER("wither", MGEChemicals.WITHER_DNA),
    WITHER_SKELETON("wither_skeleton", MGEChemicals.WITHER_SKELETON_DNA),
    WOLF("wolf", MGEChemicals.WOLF_DNA),
    ZOGLIN("zoglin", MGEChemicals.ZOGLIN_DNA),
    ZOMBIE("zombie", MGEChemicals.ZOMBIE_DNA),
    ZOMBIE_NAUTILUS("zombie_nautilus", MGEChemicals.ZOMBIE_NAUTILUS_DNA),
    ZOMBIE_VILLAGER("zombie_villager", MGEChemicals.ZOMBIE_VILLAGER_DNA),
    ZOMBIFIED_PIGLIN("zombified_piglin", MGEChemicals.ZOMBIFIED_PIGLIN_DNA);

    private final Identifier entityId;
    private final ResourceKey<Chemical> chemical;

    MobDNAMapping(String vanillaEntity, ResourceKey<Chemical> chemical) {
        this.entityId = Identifier.withDefaultNamespace(vanillaEntity);
        this.chemical = chemical;
    }

    public Identifier getEntityId() {
        return entityId;
    }

    public ResourceKey<Chemical> getChemical() {
        return chemical;
    }

    @Nullable
    public static ResourceKey<Chemical> getDNAForMob(EntityType<?> type) {
        Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        for (MobDNAMapping mapping : values()) {
            if (mapping.entityId.equals(id)) {
                return mapping.chemical;
            }
        }
        return null;
    }
}
