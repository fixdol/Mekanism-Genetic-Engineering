package com.fxd927.mekanismgeneticengineering.common.datagen.providers;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.machines.*;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.ICondition;

import java.util.concurrent.CompletableFuture;

import static org.openjdk.nashorn.internal.runtime.Debug.id;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput writer) {

        RecipeOutput recipeOutput = new RecipeOutput() {
            @Override
            public void accept(ResourceLocation id, net.minecraft.world.item.crafting.Recipe<?> recipe,
                               net.minecraft.advancements.AdvancementHolder advancement) {
                writer.accept(id, recipe, null);
            }
            @Override
            public net.minecraft.advancements.Advancement.Builder advancement() {
                return writer.advancement();
            }
            @Override
            public void accept(ResourceLocation id, net.minecraft.world.item.crafting.Recipe<?> recipe,
                               net.minecraft.advancements.AdvancementHolder advancement, ICondition... conditions) {
                writer.accept(id, recipe, null, conditions);
            }
        };

        // Syringe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MGEItems.SYRINGE.get())
                .pattern(" I ")
                .pattern(" G ")
                .pattern(" G ")
                .define('I', Items.IRON_INGOT)
                .define('G', Items.GLASS_PANE)
                .unlockedBy("has_iron", has(Items.IRON_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MGEBlocks.GENE_ANALYZER)
                .pattern("RNR")
                .pattern("USU")
                .pattern("RTR")
                .define('R', MekanismTags.Items.INGOTS_REFINED_OBSIDIAN)
                .define('U', MekanismTags.Items.CIRCUITS_ULTIMATE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('N', MekanismItems.NETWORK_READER)
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK)
                .unlockedBy("has_steel_casing", InventoryChangeTrigger.TriggerInstance.hasItems(MekanismBlocks.STEEL_CASING))
                .save(recipeOutput, id("gene_analyzer"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE)
                .pattern("TTT")
                .pattern("USU")
                .pattern("RAR")
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK)
                .define('U', MekanismTags.Items.CIRCUITS_ULTIMATE)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('R', MekanismTags.Items.INGOTS_REFINED_OBSIDIAN)
                .define('A', MekanismTags.Items.ALLOYS_ATOMIC)
                .unlockedBy("has_steel_casing", InventoryChangeTrigger.TriggerInstance.hasItems(MekanismBlocks.STEEL_CASING))
                .save(recipeOutput, id("structural_restoration_synthesis_machine"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MGEBlocks.NUCLEAR_ACID_CENTRIFUGE)
                .pattern("AEA")
                .pattern("TST")
                .pattern("AEA")
                .define('A', MekanismTags.Items.ALLOYS_REINFORCED)
                .define('E', MekanismTags.Items.CIRCUITS_ELITE)
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK)
                .define('S', MekanismBlocks.STEEL_CASING)
                .unlockedBy("has_steel_casing", InventoryChangeTrigger.TriggerInstance.hasItems(MekanismBlocks.STEEL_CASING))
                .save(recipeOutput, id("nuclear_acid_centrifuge"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MGEBlocks.DROPS_REPRODUCER)
                .pattern("HUH")
                .pattern("PSP")
                .pattern("HTH")
                .define('H', MekanismItems.HDPE_SHEET)
                .define('U', MekanismTags.Items.CIRCUITS_ULTIMATE)
                .define('P', MekanismTags.Items.PELLETS_POLONIUM)
                .define('S', MekanismBlocks.STEEL_CASING)
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK)
                .unlockedBy("has_polonium_pellet", InventoryChangeTrigger.TriggerInstance.hasItems(MekanismItems.POLONIUM_PELLET))
                .save(recipeOutput, id("drops_reproducer"));

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(MekanismItems.COAL_DUST.get()),
                        RecipeCategory.MISC,
                        MGEItems.COAL_TAR.get(),
                        0.7f, 200)
                .group("coal_tar")
                .unlockedBy("has_dust_coal", has(MekanismItems.COAL_DUST.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "smelting/coal_tar_from_dust"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(MekanismItems.COAL_DUST.get()),
                        RecipeCategory.MISC,
                        MGEItems.COAL_TAR.get(),
                        0.7f, 100)
                .group("coal_tar")
                .unlockedBy("has_dust_coal", has(MekanismItems.COAL_DUST.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "blasting/coal_tar_from_dust"));


        ChemicalInfusingRecipeProvider.buildRecipes(recipeOutput);
        GeneAnalysisRecipeProvider.buildRecipes(recipeOutput);
        OxidizingRecipeProvider.buildRecipes(recipeOutput);
        DropsReproductionRecipeProvider.buildRecipes(recipeOutput);
        StructuralRestorationSynthesisRecipeProvider.buildRecipes(recipeOutput);
        NuclearAcidCentrifugeRecipeProvider.buildRecipes(recipeOutput);
        RotaryRecipeProvider.buildRecipes(recipeOutput);
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MekanismGeneticEngineering.MODID, "crafting/" + name);
    }
}
