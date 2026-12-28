package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.common.MGEChemicalConstants;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.BasicChemical;
import mekanism.api.chemical.Chemical;
import mekanism.common.util.DatapackRegistryUtils;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

/**
 * このmodのケミカル。
 * <p>
 * Mekanism 10.8 からケミカルはデータパックの登録（ワールドごとの登録）になったので、ここにあるのは「名前（ResourceKey）」だけ。
 * 中身（色など）は {@link #bootstrap(GatherDataRegistryEntriesEvent)} が datagen で
 * data/mekanismgeneticengineering/mekanism/chemical/*.json に書き出す。
 * 実際のケミカルが欲しいときは registryAccess から取る（例: {@code level.registryAccess().getOrThrow(MGEChemicals.ALLAY_DNA)}）。
 */
public class MGEChemicals {

    private MGEChemicals() {
    }

    public static final ResourceKey<Chemical> METHANE = MGEChemicalConstants.METHANE.key();
    public static final ResourceKey<Chemical> CHLOROFORM = MGEChemicalConstants.CHLOROFORM.key();
    public static final ResourceKey<Chemical> PHENOL = MGEChemicalConstants.PHENOL.key();
    public static final ResourceKey<Chemical> ALLAY_DNA = key("allay_dna");
    public static final ResourceKey<Chemical> ARMADILLO_DNA = key("armadillo_dna");
    public static final ResourceKey<Chemical> AXOLOTL_DNA = key("axolotl_dna");
    public static final ResourceKey<Chemical> BAT_DNA = key("bat_dna");
    public static final ResourceKey<Chemical> BEE_DNA = key("bee_dna");
    public static final ResourceKey<Chemical> BLAZE_DNA = key("blaze_dna");
    public static final ResourceKey<Chemical> BOGGED_DNA = key("bogged_dna");
    public static final ResourceKey<Chemical> BREEZE_DNA = key("breeze_dna");
    public static final ResourceKey<Chemical> CAMEL_DNA = key("camel_dna");
    public static final ResourceKey<Chemical> CAT_DNA = key("cat_dna");
    public static final ResourceKey<Chemical> CAVE_SPIDER_DNA = key("cave_spider_dna");
    public static final ResourceKey<Chemical> CHICKEN_DNA = key("chicken_dna");
    public static final ResourceKey<Chemical> COD_DNA = key("cod_dna");
    public static final ResourceKey<Chemical> COW_DNA = key("cow_dna");
    public static final ResourceKey<Chemical> CREEPER_DNA = key("creeper_dna");
    public static final ResourceKey<Chemical> DOLPHIN_DNA = key("dolphin_dna");
    public static final ResourceKey<Chemical> DONKEY_DNA = key("donkey_dna");
    public static final ResourceKey<Chemical> DROWNED_DNA = key("drowned_dna");
    public static final ResourceKey<Chemical> ELDER_GUARDIAN_DNA = key("elder_guardian_dna");
    public static final ResourceKey<Chemical> ENDER_DRAGON_DNA = key("ender_dragon_dna");
    public static final ResourceKey<Chemical> ENDERMAN_DNA = key("enderman_dna");
    public static final ResourceKey<Chemical> ENDERMITE_DNA = key("endermite_dna");
    public static final ResourceKey<Chemical> EVOKER_DNA = key("evoker_dna");
    public static final ResourceKey<Chemical> FOX_DNA = key("fox_dna");
    public static final ResourceKey<Chemical> FROG_DNA = key("frog_dna");
    public static final ResourceKey<Chemical> GHAST_DNA = key("ghast_dna");
    public static final ResourceKey<Chemical> GLOW_SQUID_DNA = key("glow_squid_dna");
    public static final ResourceKey<Chemical> GOAT_DNA = key("goat_dna");
    public static final ResourceKey<Chemical> GUARDIAN_DNA = key("guardian_dna");
    public static final ResourceKey<Chemical> HOGLIN_DNA = key("hoglin_dna");
    public static final ResourceKey<Chemical> HORSE_DNA = key("horse_dna");
    public static final ResourceKey<Chemical> HUSK_DNA = key("husk_dna");
    public static final ResourceKey<Chemical> LLAMA_DNA = key("llama_dna");
    public static final ResourceKey<Chemical> MAGMA_CUBE_DNA = key("magma_cube_dna");
    public static final ResourceKey<Chemical> MOOSHROOM_DNA = key("mooshroom_dna");
    public static final ResourceKey<Chemical> MULE_DNA = key("mule_dna");
    public static final ResourceKey<Chemical> OCELOT_DNA = key("ocelot_dna");
    public static final ResourceKey<Chemical> PANDA_DNA = key("panda_dna");
    public static final ResourceKey<Chemical> PARROT_DNA = key("parrot_dna");
    public static final ResourceKey<Chemical> PHANTOM_DNA = key("phantom_dna");
    public static final ResourceKey<Chemical> PIG_DNA = key("pig_dna");
    public static final ResourceKey<Chemical> PIGLIN_DNA = key("piglin_dna");
    public static final ResourceKey<Chemical> PILLAGER_DNA = key("pillager_dna");
    public static final ResourceKey<Chemical> POLAR_BEAR_DNA = key("polar_bear_dna");
    public static final ResourceKey<Chemical> PUFFERFISH_DNA = key("pufferfish_dna");
    public static final ResourceKey<Chemical> RABBIT_DNA = key("rabbit_dna");
    public static final ResourceKey<Chemical> RAVAGER_DNA = key("ravager_dna");
    public static final ResourceKey<Chemical> SALMON_DNA = key("salmon_dna");
    public static final ResourceKey<Chemical> SHEEP_DNA = key("sheep_dna");
    public static final ResourceKey<Chemical> SHULKER_DNA = key("shulker_dna");
    public static final ResourceKey<Chemical> SILVERFISH_DNA = key("silverfish_dna");
    public static final ResourceKey<Chemical> SKELETON_DNA = key("skeleton_dna");
    public static final ResourceKey<Chemical> SLIME_DNA = key("slime_dna");
    public static final ResourceKey<Chemical> SNIFFER_DNA = key("sniffer_dna");
    public static final ResourceKey<Chemical> SPIDER_DNA = key("spider_dna");
    public static final ResourceKey<Chemical> SQUID_DNA = key("squid_dna");
    public static final ResourceKey<Chemical> STRAY_DNA = key("stray_dna");
    public static final ResourceKey<Chemical> STRIDER_DNA = key("strider_dna");
    public static final ResourceKey<Chemical> TROPICAL_FISH_DNA = key("tropical_fish_dna");
    public static final ResourceKey<Chemical> TURTLE_DNA = key("turtle_dna");
    public static final ResourceKey<Chemical> VEX_DNA = key("vex_dna");
    public static final ResourceKey<Chemical> VILLAGER_DNA = key("villager_dna");
    public static final ResourceKey<Chemical> VINDICATOR_DNA = key("vindicator_dna");
    public static final ResourceKey<Chemical> WARDEN_DNA = key("warden_dna");
    public static final ResourceKey<Chemical> WITCH_DNA = key("witch_dna");
    public static final ResourceKey<Chemical> WITHER_DNA = key("wither_dna");
    public static final ResourceKey<Chemical> WITHER_SKELETON_DNA = key("wither_skeleton_dna");
    public static final ResourceKey<Chemical> WOLF_DNA = key("wolf_dna");
    public static final ResourceKey<Chemical> ZOGLIN_DNA = key("zoglin_dna");
    public static final ResourceKey<Chemical> ZOMBIE_DNA = key("zombie_dna");
    public static final ResourceKey<Chemical> ZOMBIE_VILLAGER_DNA = key("zombie_villager_dna");
    public static final ResourceKey<Chemical> ZOMBIFIED_PIGLIN_DNA = key("zombified_piglin_dna");
    public static final ResourceKey<Chemical> BUG_GENE = key("bug_gene");
    public static final ResourceKey<Chemical> COLD_RESISTANCE_GENE = key("cold_resistance_gene");
    public static final ResourceKey<Chemical> COLORFUL_GENE = key("colorful_gene");
    public static final ResourceKey<Chemical> EVILNESS_GENE = key("evilness_gene");
    public static final ResourceKey<Chemical> FLIGHT_GENE = key("flight_gene");
    public static final ResourceKey<Chemical> GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE = key("general_environmental_compatibility_gene");
    public static final ResourceKey<Chemical> HARDNESS_GENE = key("hardness_gene");
    public static final ResourceKey<Chemical> HEARING_GENE = key("hearing_gene");
    public static final ResourceKey<Chemical> HOT_RESISTANCE_GENE = key("hot_resistance_gene");
    public static final ResourceKey<Chemical> INTELLIGENCE_GENE = key("intelligence_gene");
    public static final ResourceKey<Chemical> JUMPING_GENE = key("jumping_gene");
    public static final ResourceKey<Chemical> MILK_PRODUCTION_GENE = key("milk_production_gene");
    public static final ResourceKey<Chemical> MULTIPLICATION_GENE = key("multiplication_gene");
    public static final ResourceKey<Chemical> NIGHT_VISION_GENE = key("night_vision_gene");
    public static final ResourceKey<Chemical> OVIPAROUS_GENE = key("oviparous_gene");
    public static final ResourceKey<Chemical> SMELL_GENE = key("smell_gene");
    public static final ResourceKey<Chemical> SOFT_BODY_GENE = key("soft_body_gene");
    public static final ResourceKey<Chemical> SPATIAL_AWARENESS_GENE = key("spatial_awareness_gene");
    public static final ResourceKey<Chemical> SPEED_GENE = key("speed_gene");
    public static final ResourceKey<Chemical> TRANSPORTATION_GENE = key("transportation_gene");
    public static final ResourceKey<Chemical> THE_END_GENE = key("the_end_gene");
    public static final ResourceKey<Chemical> UNDEAD_GENE = key("undead_gene");
    public static final ResourceKey<Chemical> UNDERWATER_ADAPTATION_GENE = key("underwater_adaptation_gene");
    public static final ResourceKey<Chemical> USING_EFFECT_GENE = key("using_effect_gene");
    public static final ResourceKey<Chemical> WITHER_GENE = key("wither_gene");

    private static ResourceKey<Chemical> key(String name) {
        return ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, MekanismGeneticEngineering.rl(name));
    }

    /**
     * datagen でケミカルの JSON を作る。メインクラスで mod イベントバスに登録している。
     */
    public static void bootstrap(GatherDataRegistryEntriesEvent event) {
        event.add(MekanismRegistries.Keys.CHEMICAL, context -> {
            for (MGEChemicalConstants constant : MGEChemicalConstants.values()) {
                DatapackRegistryUtils.registerConstant(context, constant);
            }
        register(context, ALLAY_DNA, 0xFEEF9C);
        register(context, ARMADILLO_DNA, 0xFEEF9C);
        register(context, AXOLOTL_DNA, 0xFEEF9C);
        register(context, BAT_DNA, 0xFEEF9C);
        register(context, BEE_DNA, 0xFEEF9C);
        register(context, BLAZE_DNA, 0xFEEF9C);
        register(context, BOGGED_DNA, 0xFEEF9C);
        register(context, BREEZE_DNA, 0xFEEF9C);
        register(context, CAMEL_DNA, 0xFEEF9C);
        register(context, CAT_DNA, 0xFEEF9C);
        register(context, CAVE_SPIDER_DNA, 0xFEEF9C);
        register(context, CHICKEN_DNA, 0xFEEF9C);
        register(context, COD_DNA, 0xFEEF9C);
        register(context, COW_DNA, 0xFEEF9C);
        register(context, CREEPER_DNA, 0xFEEF9C);
        register(context, DOLPHIN_DNA, 0xFEEF9C);
        register(context, DONKEY_DNA, 0xFEEF9C);
        register(context, DROWNED_DNA, 0xFEEF9C);
        register(context, ELDER_GUARDIAN_DNA, 0xFEEF9C);
        register(context, ENDER_DRAGON_DNA, 0xFEEF9C);
        register(context, ENDERMAN_DNA, 0xFEEF9C);
        register(context, ENDERMITE_DNA, 0xFEEF9C);
        register(context, EVOKER_DNA, 0xFEEF9C);
        register(context, FOX_DNA, 0xFEEF9C);
        register(context, FROG_DNA, 0xFEEF9C);
        register(context, GHAST_DNA, 0xFEEF9C);
        register(context, GLOW_SQUID_DNA, 0xFEEF9C);
        register(context, GOAT_DNA, 0xFEEF9C);
        register(context, GUARDIAN_DNA, 0xFEEF9C);
        register(context, HOGLIN_DNA, 0xFEEF9C);
        register(context, HORSE_DNA, 0xFEEF9C);
        register(context, HUSK_DNA, 0xFEEF9C);
        register(context, LLAMA_DNA, 0xFEEF9C);
        register(context, MAGMA_CUBE_DNA, 0xFEEF9C);
        register(context, MOOSHROOM_DNA, 0xFEEF9C);
        register(context, MULE_DNA, 0xFEEF9C);
        register(context, OCELOT_DNA, 0xFEEF9C);
        register(context, PANDA_DNA, 0xFEEF9C);
        register(context, PARROT_DNA, 0xFEEF9C);
        register(context, PHANTOM_DNA, 0xFEEF9C);
        register(context, PIG_DNA, 0xFEEF9C);
        register(context, PIGLIN_DNA, 0xFEEF9C);
        register(context, PILLAGER_DNA, 0xFEEF9C);
        register(context, POLAR_BEAR_DNA, 0xFEEF9C);
        register(context, PUFFERFISH_DNA, 0xFEEF9C);
        register(context, RABBIT_DNA, 0xFEEF9C);
        register(context, RAVAGER_DNA, 0xFEEF9C);
        register(context, SALMON_DNA, 0xFEEF9C);
        register(context, SHEEP_DNA, 0xFEEF9C);
        register(context, SHULKER_DNA, 0xFEEF9C);
        register(context, SILVERFISH_DNA, 0xFEEF9C);
        register(context, SKELETON_DNA, 0xFEEF9C);
        register(context, SLIME_DNA, 0xFEEF9C);
        register(context, SNIFFER_DNA, 0xFEEF9C);
        register(context, SPIDER_DNA, 0xFEEF9C);
        register(context, SQUID_DNA, 0xFEEF9C);
        register(context, STRAY_DNA, 0xFEEF9C);
        register(context, STRIDER_DNA, 0xFEEF9C);
        register(context, TROPICAL_FISH_DNA, 0xFEEF9C);
        register(context, TURTLE_DNA, 0xFEEF9C);
        register(context, VEX_DNA, 0xFEEF9C);
        register(context, VILLAGER_DNA, 0xFEEF9C);
        register(context, VINDICATOR_DNA, 0xFEEF9C);
        register(context, WARDEN_DNA, 0xFEEF9C);
        register(context, WITCH_DNA, 0xFEEF9C);
        register(context, WITHER_DNA, 0xFEEF9C);
        register(context, WITHER_SKELETON_DNA, 0xFEEF9C);
        register(context, WOLF_DNA, 0xFEEF9C);
        register(context, ZOGLIN_DNA, 0xFEEF9C);
        register(context, ZOMBIE_DNA, 0xFEEF9C);
        register(context, ZOMBIE_VILLAGER_DNA, 0xFEEF9C);
        register(context, ZOMBIFIED_PIGLIN_DNA, 0xFEEF9C);
        register(context, BUG_GENE, 0xA8C093);
        register(context, COLD_RESISTANCE_GENE, 0xC0FAFF);
        register(context, COLORFUL_GENE, 0xFFED3F);
        register(context, EVILNESS_GENE, 0x3A371E);
        register(context, FLIGHT_GENE, 0x6CF6FF);
        register(context, GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 0xFFC366);
        register(context, HARDNESS_GENE, 0x6490DC);
        register(context, HEARING_GENE, 0xFF80E6);
        register(context, HOT_RESISTANCE_GENE, 0xFC6A6A);
        register(context, INTELLIGENCE_GENE, 0x8A50FF);
        register(context, JUMPING_GENE, 0x55FF00);
        register(context, MILK_PRODUCTION_GENE, 0xFFFFFF);
        register(context, MULTIPLICATION_GENE, 0x3737FF);
        register(context, NIGHT_VISION_GENE, 0x6161FF);
        register(context, OVIPAROUS_GENE, 0xB3E5BA);
        register(context, SMELL_GENE, 0xFAFF4D);
        register(context, SOFT_BODY_GENE, 0x5CBCE5);
        register(context, SPATIAL_AWARENESS_GENE, 0x8A43E6);
        register(context, SPEED_GENE, 0x5FD4F7);
        register(context, TRANSPORTATION_GENE, 0x94758E);
        register(context, THE_END_GENE, 0x7A61FF);
        register(context, UNDEAD_GENE, 0x566255);
        register(context, UNDERWATER_ADAPTATION_GENE, 0x406BFA);
        register(context, USING_EFFECT_GENE, 0xFF9A00);
        register(context, WITHER_GENE, 0x2F2F2F);
        });
    }

    private static void register(BootstrapContext<Chemical> context, ResourceKey<Chemical> key, int rgb) {
        //1.21.1 版の色は RGB だったので、不透明（0xFF）を足して ARGB にする
        context.register(key, BasicChemical.builder().tint(0xFF000000 | rgb).build());
    }
}
