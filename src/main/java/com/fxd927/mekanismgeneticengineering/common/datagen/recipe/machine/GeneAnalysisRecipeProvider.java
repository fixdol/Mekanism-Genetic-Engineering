package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine;

import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.MGESubRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.GeneAnalysisRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalIds;
import mekanism.api.chemical.ChemicalStackTemplate;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class GeneAnalysisRecipeProvider extends MGESubRecipeProvider {
    private static final int DNA_AMOUNT = 100;

    public GeneAnalysisRecipeProvider(HolderGetter<Item> items, HolderGetter<Chemical> chemicals) {
        super(items, chemicals);
    }

    @Override
    public void addRecipes(RecipeOutput output) {
        analyze(output, "allay_dna", MGEChemicals.ALLAY_DNA, gene(MGEChemicals.INTELLIGENCE_GENE, 200), gene(MGEChemicals.MULTIPLICATION_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200));
        analyze(output, "armadillo_dna", MGEChemicals.ARMADILLO_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 120), gene(MGEChemicals.HARDNESS_GENE, 120));
        analyze(output, "axolotl_dna", MGEChemicals.AXOLOTL_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 140), gene(MGEChemicals.COLORFUL_GENE, 140), gene(MGEChemicals.SOFT_BODY_GENE, 140));
        analyze(output, "bat_dna", MGEChemicals.BAT_DNA, gene(MGEChemicals.NIGHT_VISION_GENE, 60), gene(MGEChemicals.HEARING_GENE, 60), gene(MGEChemicals.FLIGHT_GENE, 60));
        analyze(output, "bee_dna", MGEChemicals.BEE_DNA, gene(MGEChemicals.BUG_GENE, 100), gene(MGEChemicals.USING_EFFECT_GENE, 100));
        analyze(output, "blaze_dna", MGEChemicals.BLAZE_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 200));
        analyze(output, "bogged_dna", MGEChemicals.BOGGED_DNA, gene(MGEChemicals.UNDEAD_GENE, 160), gene(MGEChemicals.HARDNESS_GENE, 160), gene(MGEChemicals.USING_EFFECT_GENE, 160));
        analyze(output, "breeze_dna", MGEChemicals.BREEZE_DNA, gene(MGEChemicals.SPEED_GENE, 300), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 300));
        analyze(output, "camel_dna", MGEChemicals.CAMEL_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 320), gene(MGEChemicals.JUMPING_GENE, 320));
        analyze(output, "cat_dna", MGEChemicals.CAT_DNA, gene(MGEChemicals.COLORFUL_GENE, 100), gene(MGEChemicals.HEARING_GENE, 100));
        analyze(output, "cave_spider_dna", MGEChemicals.CAVE_SPIDER_DNA, gene(MGEChemicals.BUG_GENE, 120), gene(MGEChemicals.NIGHT_VISION_GENE, 120), gene(MGEChemicals.USING_EFFECT_GENE, 120));
        analyze(output, "chicken_dna", MGEChemicals.CHICKEN_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 40), gene(MGEChemicals.OVIPAROUS_GENE, 40));
        analyze(output, "cod_dna", MGEChemicals.COD_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.COLD_RESISTANCE_GENE, 30));
        analyze(output, "cow_dna", MGEChemicals.COW_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100), gene(MGEChemicals.MILK_PRODUCTION_GENE, 100));
        analyze(output, "dolphin_dna", MGEChemicals.DOLPHIN_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.INTELLIGENCE_GENE, 100), gene(MGEChemicals.SPEED_GENE, 100));
        analyze(output, "donkey_dna", MGEChemicals.DONKEY_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 150), gene(MGEChemicals.TRANSPORTATION_GENE, 150));
        analyze(output, "drowned_dna", MGEChemicals.DROWNED_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 200));
        analyze(output, "elder_guardian_dna", MGEChemicals.ELDER_GUARDIAN_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 800), gene(MGEChemicals.USING_EFFECT_GENE, 800), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 800));
        analyze(output, "ender_dragon_dna", MGEChemicals.ENDER_DRAGON_DNA, gene(MGEChemicals.FLIGHT_GENE, 2000), gene(MGEChemicals.THE_END_GENE, 2000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 2000));
        analyze(output, "enderman_dna", MGEChemicals.ENDERMAN_DNA, gene(MGEChemicals.INTELLIGENCE_GENE, 400), gene(MGEChemicals.SPEED_GENE, 400));
        analyze(output, "evoker_dna", MGEChemicals.EVOKER_DNA, gene(MGEChemicals.INTELLIGENCE_GENE, 240), gene(MGEChemicals.EVILNESS_GENE, 240), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 240));
        analyze(output, "fox_dna", MGEChemicals.FOX_DNA, gene(MGEChemicals.COLD_RESISTANCE_GENE, 100), gene(MGEChemicals.JUMPING_GENE, 100));
        analyze(output, "frog_dna", MGEChemicals.FROG_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.JUMPING_GENE, 100), gene(MGEChemicals.OVIPAROUS_GENE, 100));
        analyze(output, "ghast_dna", MGEChemicals.GHAST_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 100), gene(MGEChemicals.FLIGHT_GENE, 100));
        analyze(output, "glow_squid_dna", MGEChemicals.GLOW_SQUID_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.SOFT_BODY_GENE, 100), gene(MGEChemicals.NIGHT_VISION_GENE, 100));
        analyze(output, "goat_dna", MGEChemicals.GOAT_DNA, gene(MGEChemicals.JUMPING_GENE, 100), gene(MGEChemicals.MILK_PRODUCTION_GENE, 100));
        analyze(output, "guardian_dna", MGEChemicals.GUARDIAN_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 300));
        analyze(output, "hoglin_dna", MGEChemicals.HOGLIN_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 400), gene(MGEChemicals.SMELL_GENE, 400));
        analyze(output, "horse_dna", MGEChemicals.HORSE_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.SPEED_GENE, 200));
        analyze(output, "husk_dna", MGEChemicals.HUSK_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.HOT_RESISTANCE_GENE, 200));
        analyze(output, "magma_cube_dna", MGEChemicals.MAGMA_CUBE_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 160), gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160));
        analyze(output, "mule_dna", MGEChemicals.MULE_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.SPEED_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        analyze(output, "ocelot_dna", MGEChemicals.OCELOT_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 100), gene(MGEChemicals.HEARING_GENE, 100));
        analyze(output, "parrot_dna", MGEChemicals.PARROT_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 60), gene(MGEChemicals.COLORFUL_GENE, 60), gene(MGEChemicals.FLIGHT_GENE, 60));
        analyze(output, "phantom_dna", MGEChemicals.PHANTOM_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.NIGHT_VISION_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200));
        analyze(output, "pig_dna", MGEChemicals.PIG_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100), gene(MGEChemicals.SMELL_GENE, 100));
        analyze(output, "piglin_dna", MGEChemicals.PIGLIN_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        analyze(output, "pillager_dna", MGEChemicals.PILLAGER_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 240), gene(MGEChemicals.INTELLIGENCE_GENE, 240), gene(MGEChemicals.EVILNESS_GENE, 240));
        analyze(output, "pufferfish_dna", MGEChemicals.PUFFERFISH_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.USING_EFFECT_GENE, 30));
        analyze(output, "rabbit_dna", MGEChemicals.RABBIT_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30), gene(MGEChemicals.JUMPING_GENE, 30));
        analyze(output, "ravager_dna", MGEChemicals.RAVAGER_DNA, gene(MGEChemicals.TRANSPORTATION_GENE, 1000), gene(MGEChemicals.EVILNESS_GENE, 1000));
        analyze(output, "salmon_dna", MGEChemicals.SALMON_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30));
        analyze(output, "sheep_dna", MGEChemicals.SHEEP_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 80), gene(MGEChemicals.COLORFUL_GENE, 80));
        analyze(output, "shulker_dna", MGEChemicals.SHULKER_DNA, gene(MGEChemicals.HARDNESS_GENE, 300), gene(MGEChemicals.MULTIPLICATION_GENE, 300), gene(MGEChemicals.THE_END_GENE, 300));
        analyze(output, "silverfish_dna", MGEChemicals.SILVERFISH_DNA, gene(MGEChemicals.BUG_GENE, 80), gene(MGEChemicals.MULTIPLICATION_GENE, 80));
        analyze(output, "skeleton_dna", MGEChemicals.SKELETON_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200));
        analyze(output, "slime_dna", MGEChemicals.SLIME_DNA, gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160));
        analyze(output, "sniffer_dna", MGEChemicals.SNIFFER_DNA, gene(MGEChemicals.SMELL_GENE, 140), gene(MGEChemicals.OVIPAROUS_GENE, 140));
        analyze(output, "spider_dna", MGEChemicals.SPIDER_DNA, gene(MGEChemicals.BUG_GENE, 160), gene(MGEChemicals.NIGHT_VISION_GENE, 160));
        analyze(output, "squid_dna", MGEChemicals.SQUID_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.SOFT_BODY_GENE, 100));
        analyze(output, "stray_dna", MGEChemicals.STRAY_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200), gene(MGEChemicals.COLD_RESISTANCE_GENE, 200));
        analyze(output, "strider_dna", MGEChemicals.STRIDER_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        analyze(output, "tropical_fish_dna", MGEChemicals.TROPICAL_FISH_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.COLORFUL_GENE, 30));
        analyze(output, "turtle_dna", MGEChemicals.TURTLE_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300), gene(MGEChemicals.HARDNESS_GENE, 300), gene(MGEChemicals.OVIPAROUS_GENE, 300));
        analyze(output, "vex_dna", MGEChemicals.VEX_DNA, gene(MGEChemicals.INTELLIGENCE_GENE, 140), gene(MGEChemicals.EVILNESS_GENE, 140), gene(MGEChemicals.FLIGHT_GENE, 140));
        analyze(output, "villager_dna", MGEChemicals.VILLAGER_DNA, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        analyze(output, "warden_dna", MGEChemicals.WARDEN_DNA, gene(MGEChemicals.HEARING_GENE, 5000), gene(MGEChemicals.SMELL_GENE, 5000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 5000));
        analyze(output, "witch_dna", MGEChemicals.WITCH_DNA, gene(MGEChemicals.INTELLIGENCE_GENE, 260), gene(MGEChemicals.USING_EFFECT_GENE, 260), gene(MGEChemicals.EVILNESS_GENE, 260));
        analyze(output, "wither_dna", MGEChemicals.WITHER_DNA, gene(MGEChemicals.UNDEAD_GENE, 3000), gene(MGEChemicals.WITHER_GENE, 3000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 3000));
        analyze(output, "wither_skeleton_dna", MGEChemicals.WITHER_SKELETON_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200), gene(MGEChemicals.WITHER_GENE, 200));
        analyze(output, "wolf_dna", MGEChemicals.WOLF_DNA, gene(MGEChemicals.COLORFUL_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        analyze(output, "zoglin_dna", MGEChemicals.ZOGLIN_DNA, gene(MGEChemicals.UNDEAD_GENE, 400), gene(MGEChemicals.SOFT_BODY_GENE, 400), gene(MGEChemicals.SMELL_GENE, 400));
        analyze(output, "zombie_dna", MGEChemicals.ZOMBIE_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200));
        analyze(output, "zombie_villager_dna", MGEChemicals.ZOMBIE_VILLAGER_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200));
        analyze(output, "zombified_piglin_dna", MGEChemicals.ZOMBIFIED_PIGLIN_DNA, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        analyze(output, "llama_dna", MGEChemicals.LLAMA_DNA, gene(MGEChemicals.TRANSPORTATION_GENE, 150), gene(MGEChemicals.COLD_RESISTANCE_GENE, 150));
        analyze(output, "mooshroom_dna", MGEChemicals.MOOSHROOM_DNA, gene(MGEChemicals.MILK_PRODUCTION_GENE, 200), gene(MGEChemicals.COLORFUL_GENE, 200));
        analyze(output, "polar_bear_dna", MGEChemicals.POLAR_BEAR_DNA, gene(MGEChemicals.COLD_RESISTANCE_GENE, 200), gene(MGEChemicals.SMELL_GENE, 200));
        analyze(output, "vindicator_dna", MGEChemicals.VINDICATOR_DNA, gene(MGEChemicals.EVILNESS_GENE, 240), gene(MGEChemicals.INTELLIGENCE_GENE, 240));
        analyze(output, "frostbite_dna", MGEChemicals.FROSTBITE_DNA, gene(MGEChemicals.UNDEAD_GENE, 240), gene(MGEChemicals.SOFT_BODY_GENE, 240), gene(MGEChemicals.COLD_RESISTANCE_GENE, 240));
        analyze(output, "nautilus_dna", MGEChemicals.NAUTILUS_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 150), gene(MGEChemicals.HARDNESS_GENE, 150));
        analyze(output, "zombie_nautilus_dna", MGEChemicals.ZOMBIE_NAUTILUS_DNA, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 150), gene(MGEChemicals.HARDNESS_GENE, 150), gene(MGEChemicals.UNDEAD_GENE, 150));
        analyze(output, "camel_husk_dna", MGEChemicals.CAMEL_HUSK_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 320), gene(MGEChemicals.JUMPING_GENE, 320), gene(MGEChemicals.UNDEAD_GENE, 320));
        analyze(output, "parched_dna", MGEChemicals.PARCHED_DNA, gene(MGEChemicals.UNDEAD_GENE, 160), gene(MGEChemicals.HARDNESS_GENE, 160), gene(MGEChemicals.HOT_RESISTANCE_GENE, 160));
        analyze(output, "happy_ghast_dna", MGEChemicals.HAPPY_GHAST_DNA, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        analyze(output, "sulfur_cube_dna", MGEChemicals.SULFUR_CUBE_DNA, gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160), gene(ChemicalIds.SULFUR_DIOXIDE, 160));
    }

    private ChemicalStackTemplate gene(ResourceKey<Chemical> gene, int amount) {
        return chemicalOutput(gene, amount);
    }

    private void analyze(RecipeOutput output, String name, ResourceKey<Chemical> dna, ChemicalStackTemplate... genes) {
        GeneAnalysisRecipeBuilder.geneAnalysis(
                        chemical(dna, DNA_AMOUNT),
                        genes[0],
                        genes.length > 1 ? genes[1] : null,
                        genes.length > 2 ? genes[2] : null
                ).unlockedBy("has_gene_analyzer", has(MGEBlocks.GENE_ANALYZER.asItem()))
                .save(output, rl("gene_analysis/" + name));
    }
}
