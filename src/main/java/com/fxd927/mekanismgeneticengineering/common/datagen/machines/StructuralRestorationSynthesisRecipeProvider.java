package com.fxd927.mekanismgeneticengineering.common.datagen.machines;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.builders.StructuralRestorationSynthesisRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("removal")
public class StructuralRestorationSynthesisRecipeProvider {
    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "structural_restoration_synthesis/";

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULTIPLICATION_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 200),
                new ChemicalStack(MGEChemicals.ALLAY_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "allay_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 120),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 120),
                new ChemicalStack(MGEChemicals.ARMADILLO_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "armadillo_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 140),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 140),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 140),
                new ChemicalStack(MGEChemicals.AXOLOTL_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "axolotl_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.NIGHT_VISION_GENE, 60),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HEARING_GENE, 60),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 60),
                new ChemicalStack(MGEChemicals.BAT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bat_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BUG_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 100),
                new ChemicalStack(MGEChemicals.BEE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bee_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 200),
                new ChemicalStack(MGEChemicals.BLAZE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "blaze_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 160),
                new ChemicalStack(MGEChemicals.BOGGED_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "bogged_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPEED_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 300),
                new ChemicalStack(MGEChemicals.BREEZE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "breeze_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 320),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.JUMPING_GENE, 320),
                new ChemicalStack(MGEChemicals.CAMEL_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "camel_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HEARING_GENE, 100),
                new ChemicalStack(MGEChemicals.CAT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cat_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BUG_GENE, 120),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.NIGHT_VISION_GENE, 120),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 120),
                new ChemicalStack(MGEChemicals.CAVE_SPIDER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cave_spider_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 40),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.OVIPAROUS_GENE, 40),
                new ChemicalStack(MGEChemicals.CHICKEN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "chicken_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLD_RESISTANCE_GENE, 30),
                new ChemicalStack(MGEChemicals.COD_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cod_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MILK_PRODUCTION_GENE, 100),
                new ChemicalStack(MGEChemicals.COW_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "cow_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPEED_GENE, 100),
                new ChemicalStack(MGEChemicals.DOLPHIN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "dolphin_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 150),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TRANSPORTATION_GENE, 150),
                new ChemicalStack(MGEChemicals.DONKEY_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "donkey_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 200),
                new ChemicalStack(MGEChemicals.DROWNED_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "drowned_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 800),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 800),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 800),
                new ChemicalStack(MGEChemicals.ELDER_GUARDIAN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "elder_guardian_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.THE_END_GENE, 2000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 2000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 2000),
                new ChemicalStack(MGEChemicals.ENDER_DRAGON_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ender_dragon_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 400),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPEED_GENE, 400),
                new ChemicalStack(MGEChemicals.ENDERMAN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "enderman_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 240),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 240),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 240),
                new ChemicalStack(MGEChemicals.EVOKER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "evoker_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLD_RESISTANCE_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.JUMPING_GENE, 100),
                new ChemicalStack(MGEChemicals.FOX_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "fox_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.JUMPING_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.OVIPAROUS_GENE, 100),
                new ChemicalStack(MGEChemicals.FROG_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "frog_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 100),
                new ChemicalStack(MGEChemicals.GHAST_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ghast_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.NIGHT_VISION_GENE, 100),
                new ChemicalStack(MGEChemicals.GLOW_SQUID_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "glow_squid_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.JUMPING_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MILK_PRODUCTION_GENE, 100),
                new ChemicalStack(MGEChemicals.GOAT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "goat_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 300),
                new ChemicalStack(MGEChemicals.GUARDIAN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "guardian_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 400),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 400),
                new ChemicalStack(MGEChemicals.HOGLIN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "hoglin_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPEED_GENE, 200),
                new ChemicalStack(MGEChemicals.HORSE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "horse_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 200),
                new ChemicalStack(MGEChemicals.HUSK_DNA.get().getAsHolder(), 200)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "husk_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULTIPLICATION_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 160),
                new ChemicalStack(MGEChemicals.MAGMA_CUBE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "magma_cube_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPEED_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TRANSPORTATION_GENE, 200),
                new ChemicalStack(MGEChemicals.MULE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "mule_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HEARING_GENE, 100),
                new ChemicalStack(MGEChemicals.OCELOT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ocelot_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 60),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 60),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 60),
                new ChemicalStack(MGEChemicals.PARROT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "parrot_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.NIGHT_VISION_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 200),
                new ChemicalStack(MGEChemicals.PHANTOM_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "phantom_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 100),
                new ChemicalStack(MGEChemicals.PIG_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pig_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 200),
                new ChemicalStack(MGEChemicals.PIGLIN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "piglin_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 240),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 240),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 240),
                new ChemicalStack(MGEChemicals.PILLAGER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pillager_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 30),
                new ChemicalStack(MGEChemicals.PUFFERFISH_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "pufferfish_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.JUMPING_GENE, 30),
                new ChemicalStack(MGEChemicals.RABBIT_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "rabbit_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 1000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TRANSPORTATION_GENE, 1000),
                new ChemicalStack(MGEChemicals.RAVAGER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "ravager_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 30),
                new ChemicalStack(MGEChemicals.SALMON_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "salmon_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 100),
                new ChemicalStack(MGEChemicals.SHEEP_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "sheep_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULTIPLICATION_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.THE_END_GENE, 300),
                new ChemicalStack(MGEChemicals.SHULKER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "shulker_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BUG_GENE, 80),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULTIPLICATION_GENE, 80),
                new ChemicalStack(MGEChemicals.SILVERFISH_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "silverfish_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 200),
                new ChemicalStack(MGEChemicals.SKELETON_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "skeleton_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MULTIPLICATION_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 160),
                new ChemicalStack(MGEChemicals.SLIME_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "slime_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 140),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.OVIPAROUS_GENE, 140),
                new ChemicalStack(MGEChemicals.SNIFFER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "sniffer_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.BUG_GENE, 160),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.NIGHT_VISION_GENE, 160),
                new ChemicalStack(MGEChemicals.SPIDER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "spider_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 100),
                new ChemicalStack(MGEChemicals.SQUID_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "squid_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLD_RESISTANCE_GENE, 200),
                new ChemicalStack(MGEChemicals.STRAY_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "stray_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TRANSPORTATION_GENE, 200),
                new ChemicalStack(MGEChemicals.STRIDER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "strider_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 30),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 30),
                new ChemicalStack(MGEChemicals.TROPICAL_FISH_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "tropical_fish_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDERWATER_ADAPTATION_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 300),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.OVIPAROUS_GENE, 300),
                new ChemicalStack(MGEChemicals.TURTLE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "turtle_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 140),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 140),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.FLIGHT_GENE, 140),
                new ChemicalStack(MGEChemicals.VEX_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "vex_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 200),
                new ChemicalStack(MGEChemicals.VILLAGER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "villager_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HEARING_GENE, 5000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 5000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 5000),
                new ChemicalStack(MGEChemicals.WARDEN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "warden_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 260),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.USING_EFFECT_GENE, 260),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 260),
                new ChemicalStack(MGEChemicals.WITCH_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "witch_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 3000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WITHER_GENE, 3000),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SPATIAL_AWARENESS_GENE, 3000),
                new ChemicalStack(MGEChemicals.WITHER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wither_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HARDNESS_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.WITHER_GENE, 200),
                new ChemicalStack(MGEChemicals.WITHER_SKELETON_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wither_skeleton_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 200),
                new ChemicalStack(MGEChemicals.WOLF_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "wolf_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 400),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 400),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 400),
                new ChemicalStack(MGEChemicals.ZOGLIN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zoglin_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 200),
                new ChemicalStack(MGEChemicals.ZOMBIE_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombie_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SOFT_BODY_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.GENERAL_ENVIRONMENTAL_COMPATIBILITY_GENE, 200),
                new ChemicalStack(MGEChemicals.ZOMBIE_VILLAGER_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombie_villager_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.UNDEAD_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.HOT_RESISTANCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 200),
                new ChemicalStack(MGEChemicals.ZOMBIFIED_PIGLIN_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "zombified_piglin_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.TRANSPORTATION_GENE, 150),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLD_RESISTANCE_GENE, 150),
                new ChemicalStack(MGEChemicals.LLAMA_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "llama_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.MILK_PRODUCTION_GENE, 100),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLORFUL_GENE, 100),
                new ChemicalStack(MGEChemicals.MOOSHROOM_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "mooshroom_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.COLD_RESISTANCE_GENE, 200),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.SMELL_GENE, 200),
                new ChemicalStack(MGEChemicals.POLAR_BEAR_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "polar_bear_dna"));

        StructuralRestorationSynthesisRecipeBuilder.structural_restoration_synthesis(
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.EVILNESS_GENE, 240),
                IngredientCreatorAccess.chemicalStack().fromHolder(MGEChemicals.INTELLIGENCE_GENE, 240),
                new ChemicalStack(MGEChemicals.VINDICATOR_DNA.get().getAsHolder(), 100)
        ).build(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, basePath + "vindicator_dna"));
    }
}
