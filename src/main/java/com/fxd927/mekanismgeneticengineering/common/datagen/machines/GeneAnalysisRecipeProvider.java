package com.fxd927.mekanismgeneticengineering.common.datagen.machines;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.builders.GeneAnalysisRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("removal")
public class GeneAnalysisRecipeProvider {
    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "gene_analysis/";

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ALLAY_DNA, 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.MULTIPLICATION_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "allay_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ARMADILLO_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 120),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 120)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "armadillo_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.AXOLOTL_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 140),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 140),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 140)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "axolotl_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BAT_DNA, 100),
                new ChemicalStack(MGEChemicals.NIGHT_VISION_GENE.get().getAsHolder(), 60),
                new ChemicalStack(MGEChemicals.HEARING_GENE.get().getAsHolder(), 60),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 60)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bat_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BEE_DNA, 100),
                new ChemicalStack(MGEChemicals.BUG_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bee_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BLAZE_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "blaze_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BOGGED_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 160)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bogged_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BREEZE_DNA, 100),
                new ChemicalStack(MGEChemicals.SPEED_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 300)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "breeze_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.CAMEL_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 320),
                new ChemicalStack(MGEChemicals.JUMPING_GENE.get().getAsHolder(), 320)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "camel_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.CAT_DNA, 100),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.HEARING_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cat_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.CAVE_SPIDER_DNA, 100),
                new ChemicalStack(MGEChemicals.BUG_GENE.get().getAsHolder(), 120),
                new ChemicalStack(MGEChemicals.NIGHT_VISION_GENE.get().getAsHolder(), 120),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 120)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cave_spider_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.CHICKEN_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 40),
                new ChemicalStack(MGEChemicals.OVIPAROUS_GENE.get().getAsHolder(), 40)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "chicken_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COD_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 30),
                new ChemicalStack(MGEChemicals.COLD_RESISTANCE_GENE.get().getAsHolder(), 30)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cod_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COW_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.MILK_PRODUCTION_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cow_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.DOLPHIN_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.SPEED_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "dolphin_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.DONKEY_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 150),
                new ChemicalStack(MGEChemicals.TRANSPORTATION_GENE.get().getAsHolder(), 150)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "donkey_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.DROWNED_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "drowned_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ELDER_GUARDIAN_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 800),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 800),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 800)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "elder_guardian_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ENDER_DRAGON_DNA, 100),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 2000),
                new ChemicalStack(MGEChemicals.THE_END_GENE.get().getAsHolder(), 2000),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 2000)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ender_dragon_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ENDERMAN_DNA, 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 400),
                new ChemicalStack(MGEChemicals.SPEED_GENE.get().getAsHolder(), 400)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "enderman_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVOKER_DNA, 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 240),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 240),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 240)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "evoker_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FOX_DNA, 100),
                new ChemicalStack(MGEChemicals.COLD_RESISTANCE_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.JUMPING_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "fox_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FROG_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.JUMPING_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.OVIPAROUS_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "frog_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GHAST_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ghast_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GLOW_SQUID_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.NIGHT_VISION_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "glow_squid_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GOAT_DNA, 100),
                new ChemicalStack(MGEChemicals.JUMPING_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.MILK_PRODUCTION_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "goat_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GUARDIAN_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 300)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "guardian_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOGLIN_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 400),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 400)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "hoglin_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HORSE_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SPEED_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "horse_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HUSK_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "husk_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MAGMA_CUBE_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.MULTIPLICATION_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 160)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "magma_cube_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULE_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SPEED_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.TRANSPORTATION_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "mule_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.OCELOT_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.HEARING_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ocelot_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PARROT_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 60),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 60),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 60)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "parrot_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PHANTOM_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.NIGHT_VISION_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "phantom_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PIG_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pig_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PIGLIN_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "piglin_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PILLAGER_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 240),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 240),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 240)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pillager_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.PUFFERFISH_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 30),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 30)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pufferfish_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.RABBIT_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 30),
                new ChemicalStack(MGEChemicals.JUMPING_GENE.get().getAsHolder(), 30)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "rabbit_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.RAVAGER_DNA, 100),
                new ChemicalStack(MGEChemicals.TRANSPORTATION_GENE.get().getAsHolder(), 1000),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 1000)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ravager_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SALMON_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 30),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 30)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "salmon_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SHEEP_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 80),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 80)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "sheep_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SHULKER_DNA, 100),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.MULTIPLICATION_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.THE_END_GENE.get().getAsHolder(), 300)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "shulker_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SILVERFISH_DNA, 100),
                new ChemicalStack(MGEChemicals.BUG_GENE.get().getAsHolder(), 80),
                new ChemicalStack(MGEChemicals.MULTIPLICATION_GENE.get().getAsHolder(), 80)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "silverfish_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SKELETON_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "skeleton_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SLIME_DNA, 100),
                new ChemicalStack(MGEChemicals.MULTIPLICATION_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 160)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "slime_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SNIFFER_DNA, 100),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 140),
                new ChemicalStack(MGEChemicals.OVIPAROUS_GENE.get().getAsHolder(), 140)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "sniffer_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPIDER_DNA, 100),
                new ChemicalStack(MGEChemicals.BUG_GENE.get().getAsHolder(), 160),
                new ChemicalStack(MGEChemicals.NIGHT_VISION_GENE.get().getAsHolder(), 160)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "spider_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SQUID_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "squid_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.STRAY_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.COLD_RESISTANCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "stray_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.STRIDER_DNA, 100),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.TRANSPORTATION_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "strider_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TROPICAL_FISH_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 30),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 30)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "tropical_fish_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TURTLE_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDERWATER_ADAPTATION_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 300),
                new ChemicalStack(MGEChemicals.OVIPAROUS_GENE.get().getAsHolder(), 300)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "turtle_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.VEX_DNA, 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 140),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 140),
                new ChemicalStack(MGEChemicals.FLIGHT_GENE.get().getAsHolder(), 140)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "vex_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.VILLAGER_DNA, 100),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "villager_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WARDEN_DNA, 100),
                new ChemicalStack(MGEChemicals.HEARING_GENE.get().getAsHolder(), 5000),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 5000),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 5000)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "warden_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WITCH_DNA, 100),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 260),
                new ChemicalStack(MGEChemicals.USING_EFFECT_GENE.get().getAsHolder(), 260),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 260)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "witch_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WITHER_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 3000),
                new ChemicalStack(MGEChemicals.WITHER_GENE.get().getAsHolder(), 3000),
                new ChemicalStack(MGEChemicals.SPATIAL_AWARENESS_GENE.get().getAsHolder(), 3000)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wither_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WITHER_SKELETON_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.HARDNESS_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.WITHER_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wither_skeleton_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WOLF_DNA, 100),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wolf_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ZOGLIN_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 400),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 400),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 400)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zoglin_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ZOMBIE_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombie_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ZOMBIE_VILLAGER_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SOFT_BODY_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombie_villager_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.ZOMBIFIED_PIGLIN_DNA, 100),
                new ChemicalStack(MGEChemicals.UNDEAD_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.HOT_RESISTANCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombified_piglin_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.LLAMA_DNA, 100),
                new ChemicalStack(MGEChemicals.TRANSPORTATION_GENE.get().getAsHolder(), 150),
                new ChemicalStack(MGEChemicals.COLD_RESISTANCE_GENE.get().getAsHolder(), 150)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "llama_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MOOSHROOM_DNA, 100),
                new ChemicalStack(MGEChemicals.MILK_PRODUCTION_GENE.get().getAsHolder(), 100),
                new ChemicalStack(MGEChemicals.COLORFUL_GENE.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "mooshroom_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.POLAR_BEAR_DNA, 100),
                new ChemicalStack(MGEChemicals.COLD_RESISTANCE_GENE.get().getAsHolder(), 200),
                new ChemicalStack(MGEChemicals.SMELL_GENE.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "polar_bear_dna"));

        GeneAnalysisRecipeBuilder.gene_analysis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.VINDICATOR_DNA, 100),
                new ChemicalStack(MGEChemicals.EVILNESS_GENE.get().getAsHolder(), 240),
                new ChemicalStack(MGEChemicals.INTELLIGENCE_GENE.get().getAsHolder(), 240)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "vindicator_dna"));
    }
}