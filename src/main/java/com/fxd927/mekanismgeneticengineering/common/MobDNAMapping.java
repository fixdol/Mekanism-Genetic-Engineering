package com.fxd927.mekanismgeneticengineering.common;

import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import org.jspecify.annotations.Nullable;

/**
 * モブ → 注射器で取れる DNA の対応表。
 * <p>
 * 10.8 からケミカルはデータパックの登録になったので、ここでは ResourceKey（名前）だけを持ち、
 * 実物は使うときに level.registryAccess() から取る。
 */
public enum MobDNAMapping {
    ALLAY(EntityType.ALLAY, MGEChemicals.ALLAY_DNA),
    ARMADILLO(EntityType.ARMADILLO, MGEChemicals.ARMADILLO_DNA),
    AXOLOTL(EntityType.AXOLOTL, MGEChemicals.AXOLOTL_DNA),
    BAT(EntityType.BAT, MGEChemicals.BAT_DNA),
    BEE(EntityType.BEE, MGEChemicals.BEE_DNA),
    BLAZE(EntityType.BLAZE, MGEChemicals.BLAZE_DNA),
    BOGGED(EntityType.BOGGED, MGEChemicals.BOGGED_DNA),
    BREEZE(EntityType.BREEZE, MGEChemicals.BREEZE_DNA),
    CAMEL(EntityType.CAMEL, MGEChemicals.CAMEL_DNA),
    CAT(EntityType.CAT, MGEChemicals.CAT_DNA),
    CAVE_SPIDER(EntityType.CAVE_SPIDER, MGEChemicals.CAVE_SPIDER_DNA),
    CHICKEN(EntityType.CHICKEN, MGEChemicals.CHICKEN_DNA),
    COD(EntityType.COD, MGEChemicals.COD_DNA),
    COW(EntityType.COW, MGEChemicals.COW_DNA),
    CREEPER(EntityType.CREEPER, MGEChemicals.CREEPER_DNA),
    DOLPHIN(EntityType.DOLPHIN, MGEChemicals.DOLPHIN_DNA),
    DONKEY(EntityType.DONKEY, MGEChemicals.DONKEY_DNA),
    DROWNED(EntityType.DROWNED, MGEChemicals.DROWNED_DNA),
    ELDER_GUARDIAN(EntityType.ELDER_GUARDIAN, MGEChemicals.ELDER_GUARDIAN_DNA),
    ENDER_DRAGON(EntityType.ENDER_DRAGON, MGEChemicals.ENDER_DRAGON_DNA),
    ENDERMAN(EntityType.ENDERMAN, MGEChemicals.ENDERMAN_DNA),
    ENDERMITE(EntityType.ENDERMITE, MGEChemicals.ENDERMITE_DNA),
    EVOKER(EntityType.EVOKER, MGEChemicals.EVOKER_DNA),
    FOX(EntityType.FOX, MGEChemicals.FOX_DNA),
    FROG(EntityType.FROG, MGEChemicals.FROG_DNA),
    GHAST(EntityType.GHAST, MGEChemicals.GHAST_DNA),
    GLOW_SQUID(EntityType.GLOW_SQUID, MGEChemicals.GLOW_SQUID_DNA),
    GOAT(EntityType.GOAT, MGEChemicals.GOAT_DNA),
    GUARDIAN(EntityType.GUARDIAN, MGEChemicals.GUARDIAN_DNA),
    HOGLIN(EntityType.HOGLIN, MGEChemicals.HOGLIN_DNA),
    HORSE(EntityType.HORSE, MGEChemicals.HORSE_DNA),
    HUSK(EntityType.HUSK, MGEChemicals.HUSK_DNA),
    LLAMA(EntityType.LLAMA, MGEChemicals.LLAMA_DNA),
    MAGMA_CUBE(EntityType.MAGMA_CUBE, MGEChemicals.MAGMA_CUBE_DNA),
    MOOSHROOM(EntityType.MOOSHROOM, MGEChemicals.MOOSHROOM_DNA),
    MULE(EntityType.MULE, MGEChemicals.MULE_DNA),
    OCELOT(EntityType.OCELOT, MGEChemicals.OCELOT_DNA),
    PANDA(EntityType.PANDA, MGEChemicals.PANDA_DNA),
    PARROT(EntityType.PARROT, MGEChemicals.PARROT_DNA),
    PHANTOM(EntityType.PHANTOM, MGEChemicals.PHANTOM_DNA),
    PIG(EntityType.PIG, MGEChemicals.PIG_DNA),
    PIGLIN(EntityType.PIGLIN, MGEChemicals.PIGLIN_DNA),
    PIGLIN_BRUTE(EntityType.PIGLIN_BRUTE, MGEChemicals.PIGLIN_DNA),
    PILLAGER(EntityType.PILLAGER, MGEChemicals.PILLAGER_DNA),
    POLAR_BEAR(EntityType.POLAR_BEAR, MGEChemicals.POLAR_BEAR_DNA),
    PUFFERFISH(EntityType.PUFFERFISH, MGEChemicals.PUFFERFISH_DNA),
    RABBIT(EntityType.RABBIT, MGEChemicals.RABBIT_DNA),
    RAVAGER(EntityType.RAVAGER, MGEChemicals.RAVAGER_DNA),
    SALMON(EntityType.SALMON, MGEChemicals.SALMON_DNA),
    SHEEP(EntityType.SHEEP, MGEChemicals.SHEEP_DNA),
    SHULKER(EntityType.SHULKER, MGEChemicals.SHULKER_DNA),
    SILVERFISH(EntityType.SILVERFISH, MGEChemicals.SILVERFISH_DNA),
    SKELETON(EntityType.SKELETON, MGEChemicals.SKELETON_DNA),
    SLIME(EntityType.SLIME, MGEChemicals.SLIME_DNA),
    SNIFFER(EntityType.SNIFFER, MGEChemicals.SNIFFER_DNA),
    SPIDER(EntityType.SPIDER, MGEChemicals.SPIDER_DNA),
    SQUID(EntityType.SQUID, MGEChemicals.SQUID_DNA),
    STRAY(EntityType.STRAY, MGEChemicals.STRAY_DNA),
    STRIDER(EntityType.STRIDER, MGEChemicals.STRIDER_DNA),
    TADPOLE(EntityType.TADPOLE, MGEChemicals.FROG_DNA),
    TRADER_LLAMA(EntityType.TRADER_LLAMA, MGEChemicals.LLAMA_DNA),
    TROPICAL_FISH(EntityType.TROPICAL_FISH, MGEChemicals.TROPICAL_FISH_DNA),
    TURTLE(EntityType.TURTLE, MGEChemicals.TURTLE_DNA),
    VEX(EntityType.VEX, MGEChemicals.VEX_DNA),
    VILLAGER(EntityType.VILLAGER, MGEChemicals.VILLAGER_DNA),
    VINDICATOR(EntityType.VINDICATOR, MGEChemicals.VINDICATOR_DNA),
    WANDERING_TRADER(EntityType.WANDERING_TRADER, MGEChemicals.VILLAGER_DNA),
    WARDEN(EntityType.WARDEN, MGEChemicals.WARDEN_DNA),
    WITCH(EntityType.WITCH, MGEChemicals.WITCH_DNA),
    WITHER(EntityType.WITHER, MGEChemicals.WITHER_DNA),
    WITHER_SKELETON(EntityType.WITHER_SKELETON, MGEChemicals.WITHER_SKELETON_DNA),
    WOLF(EntityType.WOLF, MGEChemicals.WOLF_DNA),
    ZOGLIN(EntityType.ZOGLIN, MGEChemicals.ZOGLIN_DNA),
    ZOMBIE(EntityType.ZOMBIE, MGEChemicals.ZOMBIE_DNA),
    ZOMBIE_VILLAGER(EntityType.ZOMBIE_VILLAGER, MGEChemicals.ZOMBIE_VILLAGER_DNA),
    ZOMBIFIED_PIGLIN(EntityType.ZOMBIFIED_PIGLIN, MGEChemicals.ZOMBIFIED_PIGLIN_DNA);

    private final EntityType<?> entityType;
    private final ResourceKey<Chemical> chemical;

    MobDNAMapping(EntityType<?> entityType, ResourceKey<Chemical> chemical) {
        this.entityType = entityType;
        this.chemical = chemical;
    }

    public EntityType<?> getEntityType() {
        return entityType;
    }

    public ResourceKey<Chemical> getChemical() {
        return chemical;
    }

    @Nullable
    public static ResourceKey<Chemical> getDNAForMob(EntityType<?> type) {
        for (MobDNAMapping mapping : values()) {
            if (mapping.entityType == type) {
                return mapping.chemical;
            }
        }
        return null;
    }
}
