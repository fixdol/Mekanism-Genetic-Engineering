package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine;

import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.MGESubRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.StructuralRestorationSynthesisRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalIds;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class StructuralRestorationSynthesisRecipeProvider extends MGESubRecipeProvider {
    public StructuralRestorationSynthesisRecipeProvider(HolderGetter<Item> items, HolderGetter<Chemical> chemicals) {
        super(items, chemicals);
    }

    @Override
    public void addRecipes(RecipeOutput output) {
        synthesize(output, "allay_dna", MGEChemicals.ALLAY_DNA, 100, gene(MGEChemicals.INTELLIGENCE_GENE, 200), gene(MGEChemicals.MULTIPLICATION_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200));
        synthesize(output, "armadillo_dna", MGEChemicals.ARMADILLO_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 120), gene(MGEChemicals.HARDNESS_GENE, 120));
        synthesize(output, "axolotl_dna", MGEChemicals.AXOLOTL_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 140), gene(MGEChemicals.COLORFUL_GENE, 140), gene(MGEChemicals.SOFT_BODY_GENE, 140));
        synthesize(output, "bat_dna", MGEChemicals.BAT_DNA, 100, gene(MGEChemicals.NIGHT_VISION_GENE, 60), gene(MGEChemicals.HEARING_GENE, 60), gene(MGEChemicals.FLIGHT_GENE, 60));
        synthesize(output, "bee_dna", MGEChemicals.BEE_DNA, 100, gene(MGEChemicals.BUG_GENE, 100), gene(MGEChemicals.USING_EFFECT_GENE, 100));
        synthesize(output, "blaze_dna", MGEChemicals.BLAZE_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 200));
        synthesize(output, "bogged_dna", MGEChemicals.BOGGED_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 160), gene(MGEChemicals.HARDNESS_GENE, 160), gene(MGEChemicals.USING_EFFECT_GENE, 160));
        synthesize(output, "breeze_dna", MGEChemicals.BREEZE_DNA, 100, gene(MGEChemicals.SPEED_GENE, 300), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 300));
        synthesize(output, "camel_dna", MGEChemicals.CAMEL_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 320), gene(MGEChemicals.JUMPING_GENE, 320));
        synthesize(output, "cat_dna", MGEChemicals.CAT_DNA, 100, gene(MGEChemicals.COLORFUL_GENE, 100), gene(MGEChemicals.HEARING_GENE, 100));
        synthesize(output, "cave_spider_dna", MGEChemicals.CAVE_SPIDER_DNA, 100, gene(MGEChemicals.BUG_GENE, 120), gene(MGEChemicals.NIGHT_VISION_GENE, 120), gene(MGEChemicals.USING_EFFECT_GENE, 120));
        synthesize(output, "chicken_dna", MGEChemicals.CHICKEN_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 40), gene(MGEChemicals.OVIPAROUS_GENE, 40));
        synthesize(output, "cod_dna", MGEChemicals.COD_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.COLD_RESISTANCE_GENE, 30));
        synthesize(output, "cow_dna", MGEChemicals.COW_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100), gene(MGEChemicals.MILK_PRODUCTION_GENE, 100));
        synthesize(output, "dolphin_dna", MGEChemicals.DOLPHIN_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.INTELLIGENCE_GENE, 100), gene(MGEChemicals.SPEED_GENE, 100));
        synthesize(output, "donkey_dna", MGEChemicals.DONKEY_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 150), gene(MGEChemicals.TRANSPORTATION_GENE, 150));
        synthesize(output, "drowned_dna", MGEChemicals.DROWNED_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 200));
        synthesize(output, "elder_guardian_dna", MGEChemicals.ELDER_GUARDIAN_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 800), gene(MGEChemicals.USING_EFFECT_GENE, 800), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 800));
        synthesize(output, "ender_dragon_dna", MGEChemicals.ENDER_DRAGON_DNA, 100, gene(MGEChemicals.THE_END_GENE, 2000), gene(MGEChemicals.FLIGHT_GENE, 2000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 2000));
        synthesize(output, "enderman_dna", MGEChemicals.ENDERMAN_DNA, 100, gene(MGEChemicals.INTELLIGENCE_GENE, 400), gene(MGEChemicals.SPEED_GENE, 400));
        synthesize(output, "evoker_dna", MGEChemicals.EVOKER_DNA, 100, gene(MGEChemicals.INTELLIGENCE_GENE, 240), gene(MGEChemicals.EVILNESS_GENE, 240), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 240));
        synthesize(output, "fox_dna", MGEChemicals.FOX_DNA, 100, gene(MGEChemicals.COLD_RESISTANCE_GENE, 100), gene(MGEChemicals.JUMPING_GENE, 100));
        synthesize(output, "frog_dna", MGEChemicals.FROG_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.JUMPING_GENE, 100), gene(MGEChemicals.OVIPAROUS_GENE, 100));
        synthesize(output, "ghast_dna", MGEChemicals.GHAST_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 100), gene(MGEChemicals.FLIGHT_GENE, 100));
        synthesize(output, "glow_squid_dna", MGEChemicals.GLOW_SQUID_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.SOFT_BODY_GENE, 100), gene(MGEChemicals.NIGHT_VISION_GENE, 100));
        synthesize(output, "goat_dna", MGEChemicals.GOAT_DNA, 100, gene(MGEChemicals.JUMPING_GENE, 100), gene(MGEChemicals.MILK_PRODUCTION_GENE, 100));
        synthesize(output, "guardian_dna", MGEChemicals.GUARDIAN_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 300));
        synthesize(output, "hoglin_dna", MGEChemicals.HOGLIN_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 400), gene(MGEChemicals.SMELL_GENE, 400));
        synthesize(output, "horse_dna", MGEChemicals.HORSE_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.SPEED_GENE, 200));
        synthesize(output, "husk_dna", MGEChemicals.HUSK_DNA, 200, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.HOT_RESISTANCE_GENE, 200));
        synthesize(output, "magma_cube_dna", MGEChemicals.MAGMA_CUBE_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 160), gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160));
        synthesize(output, "mule_dna", MGEChemicals.MULE_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.SPEED_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        synthesize(output, "ocelot_dna", MGEChemicals.OCELOT_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 100), gene(MGEChemicals.HEARING_GENE, 100));
        synthesize(output, "parrot_dna", MGEChemicals.PARROT_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 60), gene(MGEChemicals.COLORFUL_GENE, 60), gene(MGEChemicals.FLIGHT_GENE, 60));
        synthesize(output, "phantom_dna", MGEChemicals.PHANTOM_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.NIGHT_VISION_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200));
        synthesize(output, "pig_dna", MGEChemicals.PIG_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100), gene(MGEChemicals.SMELL_GENE, 100));
        synthesize(output, "piglin_dna", MGEChemicals.PIGLIN_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        synthesize(output, "pillager_dna", MGEChemicals.PILLAGER_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 240), gene(MGEChemicals.INTELLIGENCE_GENE, 240), gene(MGEChemicals.EVILNESS_GENE, 240));
        synthesize(output, "pufferfish_dna", MGEChemicals.PUFFERFISH_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.USING_EFFECT_GENE, 30));
        synthesize(output, "rabbit_dna", MGEChemicals.RABBIT_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30), gene(MGEChemicals.JUMPING_GENE, 30));
        synthesize(output, "ravager_dna", MGEChemicals.RAVAGER_DNA, 100, gene(MGEChemicals.EVILNESS_GENE, 1000), gene(MGEChemicals.TRANSPORTATION_GENE, 1000));
        synthesize(output, "salmon_dna", MGEChemicals.SALMON_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30));
        synthesize(output, "sheep_dna", MGEChemicals.SHEEP_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100), gene(MGEChemicals.COLORFUL_GENE, 100));
        synthesize(output, "shulker_dna", MGEChemicals.SHULKER_DNA, 100, gene(MGEChemicals.HARDNESS_GENE, 300), gene(MGEChemicals.MULTIPLICATION_GENE, 300), gene(MGEChemicals.THE_END_GENE, 300));
        synthesize(output, "silverfish_dna", MGEChemicals.SILVERFISH_DNA, 100, gene(MGEChemicals.BUG_GENE, 80), gene(MGEChemicals.MULTIPLICATION_GENE, 80));
        synthesize(output, "skeleton_dna", MGEChemicals.SKELETON_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200));
        synthesize(output, "slime_dna", MGEChemicals.SLIME_DNA, 100, gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160));
        synthesize(output, "sniffer_dna", MGEChemicals.SNIFFER_DNA, 100, gene(MGEChemicals.SMELL_GENE, 140), gene(MGEChemicals.OVIPAROUS_GENE, 140));
        synthesize(output, "spider_dna", MGEChemicals.SPIDER_DNA, 100, gene(MGEChemicals.BUG_GENE, 160), gene(MGEChemicals.NIGHT_VISION_GENE, 160));
        synthesize(output, "squid_dna", MGEChemicals.SQUID_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100), gene(MGEChemicals.SOFT_BODY_GENE, 100));
        synthesize(output, "stray_dna", MGEChemicals.STRAY_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200), gene(MGEChemicals.COLD_RESISTANCE_GENE, 200));
        synthesize(output, "strider_dna", MGEChemicals.STRIDER_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        synthesize(output, "tropical_fish_dna", MGEChemicals.TROPICAL_FISH_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30), gene(MGEChemicals.COLORFUL_GENE, 30));
        synthesize(output, "turtle_dna", MGEChemicals.TURTLE_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300), gene(MGEChemicals.HARDNESS_GENE, 300), gene(MGEChemicals.OVIPAROUS_GENE, 300));
        synthesize(output, "vex_dna", MGEChemicals.VEX_DNA, 100, gene(MGEChemicals.INTELLIGENCE_GENE, 140), gene(MGEChemicals.EVILNESS_GENE, 140), gene(MGEChemicals.FLIGHT_GENE, 140));
        synthesize(output, "villager_dna", MGEChemicals.VILLAGER_DNA, 100, gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        synthesize(output, "warden_dna", MGEChemicals.WARDEN_DNA, 100, gene(MGEChemicals.HEARING_GENE, 5000), gene(MGEChemicals.SMELL_GENE, 5000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 5000));
        synthesize(output, "witch_dna", MGEChemicals.WITCH_DNA, 100, gene(MGEChemicals.INTELLIGENCE_GENE, 260), gene(MGEChemicals.USING_EFFECT_GENE, 260), gene(MGEChemicals.EVILNESS_GENE, 260));
        synthesize(output, "wither_dna", MGEChemicals.WITHER_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 3000), gene(MGEChemicals.WITHER_GENE, 3000), gene(MGEChemicals.SPATIAL_AWARENESS_GENE, 3000));
        synthesize(output, "wither_skeleton_dna", MGEChemicals.WITHER_SKELETON_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HARDNESS_GENE, 200), gene(MGEChemicals.WITHER_GENE, 200));
        synthesize(output, "wolf_dna", MGEChemicals.WOLF_DNA, 100, gene(MGEChemicals.COLORFUL_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        synthesize(output, "zoglin_dna", MGEChemicals.ZOGLIN_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 400), gene(MGEChemicals.SOFT_BODY_GENE, 400), gene(MGEChemicals.SMELL_GENE, 400));
        synthesize(output, "zombie_dna", MGEChemicals.ZOMBIE_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200));
        synthesize(output, "zombie_villager_dna", MGEChemicals.ZOMBIE_VILLAGER_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.SOFT_BODY_GENE, 200), gene(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200));
        synthesize(output, "zombified_piglin_dna", MGEChemicals.ZOMBIFIED_PIGLIN_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 200), gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.INTELLIGENCE_GENE, 200));
        synthesize(output, "llama_dna", MGEChemicals.LLAMA_DNA, 100, gene(MGEChemicals.TRANSPORTATION_GENE, 150), gene(MGEChemicals.COLD_RESISTANCE_GENE, 150));
        synthesize(output, "mooshroom_dna", MGEChemicals.MOOSHROOM_DNA, 100, gene(MGEChemicals.MILK_PRODUCTION_GENE, 200), gene(MGEChemicals.COLORFUL_GENE, 200));
        synthesize(output, "polar_bear_dna", MGEChemicals.POLAR_BEAR_DNA, 100, gene(MGEChemicals.COLD_RESISTANCE_GENE, 200), gene(MGEChemicals.SMELL_GENE, 200));
        synthesize(output, "vindicator_dna", MGEChemicals.VINDICATOR_DNA, 100, gene(MGEChemicals.EVILNESS_GENE, 240), gene(MGEChemicals.INTELLIGENCE_GENE, 240));
        synthesize(output, "frostbite_dna", MGEChemicals.FROSTBITE_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 240), gene(MGEChemicals.SOFT_BODY_GENE, 240), gene(MGEChemicals.COLD_RESISTANCE_GENE, 240));
        synthesize(output, "nautilus_dna", MGEChemicals.NAUTILUS_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 150), gene(MGEChemicals.HARDNESS_GENE, 150));
        synthesize(output, "zombie_nautilus_dna", MGEChemicals.ZOMBIE_NAUTILUS_DNA, 100, gene(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 150), gene(MGEChemicals.HARDNESS_GENE, 150), gene(MGEChemicals.UNDEAD_GENE, 150));
        synthesize(output, "camel_husk_dna", MGEChemicals.CAMEL_HUSK_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 320), gene(MGEChemicals.JUMPING_GENE, 320), gene(MGEChemicals.UNDEAD_GENE, 320));
        synthesize(output, "parched_dna", MGEChemicals.PARCHED_DNA, 100, gene(MGEChemicals.UNDEAD_GENE, 160), gene(MGEChemicals.HARDNESS_GENE, 160), gene(MGEChemicals.HOT_RESISTANCE_GENE, 160));
        synthesize(output, "happy_ghast_dna", MGEChemicals.HAPPY_GHAST_DNA, 100, gene(MGEChemicals.HOT_RESISTANCE_GENE, 200), gene(MGEChemicals.FLIGHT_GENE, 200), gene(MGEChemicals.TRANSPORTATION_GENE, 200));
        synthesize(output, "sulfur_cube_dna", MGEChemicals.SULFUR_CUBE_DNA, 100, gene(MGEChemicals.MULTIPLICATION_GENE, 160), gene(MGEChemicals.SOFT_BODY_GENE, 160), gene(ChemicalIds.SULFUR_DIOXIDE, 160));
    }

    private ChemicalStackIngredient gene(ResourceKey<Chemical> gene, int amount) {
        return chemical(gene, amount);
    }

    private void synthesize(RecipeOutput output, String name, ResourceKey<Chemical> dna, int dnaAmount, ChemicalStackIngredient... genes) {
        StructuralRestorationSynthesisRecipeBuilder.structuralRestorationSynthesis(
                        genes[0],
                        genes[1],
                        genes.length > 2 ? genes[2] : null,
                        chemicalOutput(dna, dnaAmount)
                ).unlockedBy("has_structural_restoration_synthesis_machine", has(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.asItem()))
                .save(output, rl("structural_restoration_synthesis/" + name));
    }
}
