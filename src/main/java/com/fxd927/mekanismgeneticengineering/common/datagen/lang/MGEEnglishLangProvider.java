package com.fxd927.mekanismgeneticengineering.common.datagen.lang;

import com.fxd927.mekanismgeneticengineering.common.MGELang;
import com.fxd927.mekanismgeneticengineering.common.config.MGEConfigTranslations;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import net.minecraft.data.PackOutput;

public class MGEEnglishLangProvider extends MGELangProvider {
    public MGEEnglishLangProvider(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        addMachines();
        addFluids();
        addItems();
        addMisc();
        addConfigs();
        addChemicals();
    }

    private void addMachines() {
        addMachine(MGEBlocks.GENE_ANALYZER, "Gene Analyzer");
        addMachine(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "Structural Restoration Synthesis Machine");
        addMachine(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE, "Nuclear Acid Centrifuge");
        addMachine(MGEBlocks.DROPS_REPRODUCER, "Drops Reproducer");
    }

    private void addFluids() {
        addFluid(MGEFluids.METHANE, "Methane", "Methane Bucket");
        addFluid(MGEFluids.CHLOROFORM, "Chloroform", "Chloroform Bucket");
        addFluid(MGEFluids.PHENOL, "Phenol", "Phenol Bucket");
    }

    private void addItems() {
        add(MGEItems.COAL_TAR, "Coal Tar");
        add(MGEItems.SYRINGE, "Syringe");
    }

    private void addMisc() {
        add(MGELang.MEKANISM_GENETIC_ENGINEERING, "Mekanism Genetic Engineering");
        add(MGELang.DESCRIPTION_GENE_ANALYSIS, "This machine can analyze DNA and extract specific genes.");
        add(MGELang.DESCRIPTION_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, "Combines up to three genes to rebuild a mob's DNA.");
        add(MGELang.DESCRIPTION_NUCLEAR_ACID_CENTRIFUGE, "Extracts a mob's DNA from the items it drops, using phenol and chloroform.");
        add(MGELang.DESCRIPTION_DROP_REPRODUCER, "Reproduces the items a mob drops from its DNA. Some items only come out by chance.");
        add(MGELang.RECIPE_BOOK_TOGGLE_GENE_ANALYSIS, "Show Gene Analysis recipes");
        add(MGELang.RECIPE_BOOK_TOGGLE_STRUCTURAL_RESTORATION_SYNTHESIS, "Show Structural Restoration Synthesis recipes");
        add(MGELang.RECIPE_BOOK_TOGGLE_NUCLEAR_ACID_CENTRIFUGE, "Show Nuclear Acid Centrifuge recipes");
        add(MGELang.RECIPE_BOOK_TOGGLE_DROPS_REPRODUCTION, "Show Drops Reproduction recipes");
    }

    private void addConfigs() {
        addConfig(MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER, MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER.title(), MGEConfigTranslations.ENERGY_USAGE_GENE_ANALYZER.tooltip());
        addConfig(MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.title(), MGEConfigTranslations.ENERGY_USAGE_STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.tooltip());
        addConfig(MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE, MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE.title(), MGEConfigTranslations.ENERGY_USAGE_NUCLEAR_ACID_CENTRIFUGE.tooltip());
        addConfig(MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER, MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER.title(), MGEConfigTranslations.ENERGY_USAGE_DROPS_REPRODUCER.tooltip());
    }

    private void addChemicals() {
        addChemical(MGEChemicals.METHANE, "Methane");
        addChemical(MGEChemicals.CHLOROFORM, "Chloroform");
        addChemical(MGEChemicals.PHENOL, "Phenol");
        addChemical(MGEChemicals.ALLAY_DNA, "Allay DNA");
        addChemical(MGEChemicals.ARMADILLO_DNA, "Armadillo DNA");
        addChemical(MGEChemicals.AXOLOTL_DNA, "Axolotl DNA");
        addChemical(MGEChemicals.BAT_DNA, "Bat DNA");
        addChemical(MGEChemicals.BEE_DNA, "Bee DNA");
        addChemical(MGEChemicals.BLAZE_DNA, "Blaze DNA");
        addChemical(MGEChemicals.BOGGED_DNA, "Bogged DNA");
        addChemical(MGEChemicals.BREEZE_DNA, "Breeze DNA");
        addChemical(MGEChemicals.CAMEL_DNA, "Camel DNA");
        addChemical(MGEChemicals.CAMEL_HUSK_DNA, "Camel Husk DNA");
        addChemical(MGEChemicals.CAT_DNA, "Cat DNA");
        addChemical(MGEChemicals.CAVE_SPIDER_DNA, "Cave Spider DNA");
        addChemical(MGEChemicals.CHICKEN_DNA, "Chicken DNA");
        addChemical(MGEChemicals.COD_DNA, "Cod DNA");
        addChemical(MGEChemicals.COW_DNA, "Cow DNA");
        addChemical(MGEChemicals.CREEPER_DNA, "Creeper DNA");
        addChemical(MGEChemicals.DOLPHIN_DNA, "Dolphin DNA");
        addChemical(MGEChemicals.DONKEY_DNA, "Donkey DNA");
        addChemical(MGEChemicals.DROWNED_DNA, "Drowned DNA");
        addChemical(MGEChemicals.ELDER_GUARDIAN_DNA, "Elder Guardian DNA");
        addChemical(MGEChemicals.ENDER_DRAGON_DNA, "Ender Dragon DNA");
        addChemical(MGEChemicals.ENDERMAN_DNA, "Enderman DNA");
        addChemical(MGEChemicals.ENDERMITE_DNA, "Endermite DNA");
        addChemical(MGEChemicals.EVOKER_DNA, "Evoker DNA");
        addChemical(MGEChemicals.FOX_DNA, "Fox DNA");
        addChemical(MGEChemicals.FROG_DNA, "Frog DNA");
        addChemical(MGEChemicals.FROSTBITE_DNA, "Frostbite DNA");
        addChemical(MGEChemicals.GHAST_DNA, "Ghast DNA");
        addChemical(MGEChemicals.GLOW_SQUID_DNA, "Glow Squid DNA");
        addChemical(MGEChemicals.GOAT_DNA, "Goat DNA");
        addChemical(MGEChemicals.GUARDIAN_DNA, "Guardian DNA");
        addChemical(MGEChemicals.HAPPY_GHAST_DNA, "Happy Ghast DNA");
        addChemical(MGEChemicals.HOGLIN_DNA, "Hoglin DNA");
        addChemical(MGEChemicals.HORSE_DNA, "Horse DNA");
        addChemical(MGEChemicals.HUSK_DNA, "Husk DNA");
        addChemical(MGEChemicals.LLAMA_DNA, "Llama DNA");
        addChemical(MGEChemicals.MAGMA_CUBE_DNA, "Magma Cube DNA");
        addChemical(MGEChemicals.MOOSHROOM_DNA, "Mooshroom DNA");
        addChemical(MGEChemicals.MULE_DNA, "Mule DNA");
        addChemical(MGEChemicals.NAUTILUS_DNA, "Nautilus DNA");
        addChemical(MGEChemicals.OCELOT_DNA, "Ocelot DNA");
        addChemical(MGEChemicals.PANDA_DNA, "Panda DNA");
        addChemical(MGEChemicals.PARCHED_DNA, "Parched DNA");
        addChemical(MGEChemicals.PARROT_DNA, "Parrot DNA");
        addChemical(MGEChemicals.PHANTOM_DNA, "Phantom DNA");
        addChemical(MGEChemicals.PIG_DNA, "Pig DNA");
        addChemical(MGEChemicals.PIGLIN_DNA, "Piglin DNA");
        addChemical(MGEChemicals.PILLAGER_DNA, "Pillager DNA");
        addChemical(MGEChemicals.POLAR_BEAR_DNA, "Polar Bear DNA");
        addChemical(MGEChemicals.PUFFERFISH_DNA, "Pufferfish DNA");
        addChemical(MGEChemicals.RABBIT_DNA, "Rabbit DNA");
        addChemical(MGEChemicals.RAVAGER_DNA, "Ravager DNA");
        addChemical(MGEChemicals.SALMON_DNA, "Salmon DNA");
        addChemical(MGEChemicals.SHEEP_DNA, "Sheep DNA");
        addChemical(MGEChemicals.SHULKER_DNA, "Shulker DNA");
        addChemical(MGEChemicals.SILVERFISH_DNA, "Silverfish DNA");
        addChemical(MGEChemicals.SKELETON_DNA, "Skeleton DNA");
        addChemical(MGEChemicals.SLIME_DNA, "Slime DNA");
        addChemical(MGEChemicals.SNIFFER_DNA, "Sniffer DNA");
        addChemical(MGEChemicals.SPIDER_DNA, "Spider DNA");
        addChemical(MGEChemicals.SQUID_DNA, "Squid DNA");
        addChemical(MGEChemicals.STRAY_DNA, "Stray DNA");
        addChemical(MGEChemicals.STRIDER_DNA, "Strider DNA");
        addChemical(MGEChemicals.SULFUR_CUBE_DNA, "Sulfur Cube DNA");
        addChemical(MGEChemicals.TROPICAL_FISH_DNA, "Tropical Fish DNA");
        addChemical(MGEChemicals.TURTLE_DNA, "Turtle DNA");
        addChemical(MGEChemicals.VEX_DNA, "Vex DNA");
        addChemical(MGEChemicals.VILLAGER_DNA, "Villager DNA");
        addChemical(MGEChemicals.VINDICATOR_DNA, "Vindicator DNA");
        addChemical(MGEChemicals.WARDEN_DNA, "Warden DNA");
        addChemical(MGEChemicals.WITCH_DNA, "Witch DNA");
        addChemical(MGEChemicals.WITHER_DNA, "Wither DNA");
        addChemical(MGEChemicals.WITHER_SKELETON_DNA, "Wither Skeleton DNA");
        addChemical(MGEChemicals.WOLF_DNA, "Wolf DNA");
        addChemical(MGEChemicals.ZOGLIN_DNA, "Zoglin DNA");
        addChemical(MGEChemicals.ZOMBIE_DNA, "Zombie DNA");
        addChemical(MGEChemicals.ZOMBIE_NAUTILUS_DNA, "Zombie Nautilus DNA");
        addChemical(MGEChemicals.ZOMBIE_VILLAGER_DNA, "Zombie Villager DNA");
        addChemical(MGEChemicals.ZOMBIFIED_PIGLIN_DNA, "Zombified Piglin DNA");
        addChemical(MGEChemicals.BUG_GENE, "Bug Gene");
        addChemical(MGEChemicals.COLD_RESISTANCE_GENE, "Cold Resistance Gene");
        addChemical(MGEChemicals.COLORFUL_GENE, "Colorful Gene");
        addChemical(MGEChemicals.EVILNESS_GENE, "Evilness Gene");
        addChemical(MGEChemicals.FLIGHT_GENE, "Flight Gene");
        addChemical(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, "General Environmental Compatibility Gene");
        addChemical(MGEChemicals.HARDNESS_GENE, "Hardness Gene");
        addChemical(MGEChemicals.HEARING_GENE, "Hearing Gene");
        addChemical(MGEChemicals.HOT_RESISTANCE_GENE, "Hot Resistance Gene");
        addChemical(MGEChemicals.INTELLIGENCE_GENE, "Intelligence Gene");
        addChemical(MGEChemicals.JUMPING_GENE, "Jumping Gene");
        addChemical(MGEChemicals.MILK_PRODUCTION_GENE, "Milk Production Gene");
        addChemical(MGEChemicals.MULTIPLICATION_GENE, "Multiplication Gene");
        addChemical(MGEChemicals.NIGHT_VISION_GENE, "Night Vision Gene");
        addChemical(MGEChemicals.OVIPAROUS_GENE, "Oviparous Gene");
        addChemical(MGEChemicals.SMELL_GENE, "Smell Gene");
        addChemical(MGEChemicals.SOFT_BODY_GENE, "Soft Body Gene");
        addChemical(MGEChemicals.SPATIAL_AWARENESS_GENE, "Spatial Awareness Gene");
        addChemical(MGEChemicals.SPEED_GENE, "Speed Gene");
        addChemical(MGEChemicals.TRANSPORTATION_GENE, "Transportation Gene");
        addChemical(MGEChemicals.THE_END_GENE, "The End Gene");
        addChemical(MGEChemicals.UNDEAD_GENE, "Undead Gene");
        addChemical(MGEChemicals.UNDERWATER_ADAPTATION_GENE, "Underwater Adaptation Gene");
        addChemical(MGEChemicals.USING_EFFECT_GENE, "Using Effect Gene");
        addChemical(MGEChemicals.WITHER_GENE, "Wither Gene");
    }
}
