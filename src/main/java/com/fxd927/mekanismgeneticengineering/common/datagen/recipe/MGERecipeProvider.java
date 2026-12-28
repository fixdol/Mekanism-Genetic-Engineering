package com.fxd927.mekanismgeneticengineering.common.datagen.recipe;

import com.fxd927.mekanismgeneticengineering.common.MGETags;
import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.MGECookingRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.MGEShapedRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine.DropsReproductionRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine.GeneAnalysisRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine.NuclearAcidCentrifugeRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine.StructuralRestorationSynthesisRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEFluids;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEItems;
import java.util.List;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalIds;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.datagen.recipe.builder.ChemicalChemicalToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.RotaryRecipeBuilder;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registration.impl.FluidRegistryObject;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismItems;
import mekanism.common.tags.MekanismTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStackTemplate;

public class MGERecipeProvider extends RecipeProvider {

    private final HolderGetter<Fluid> fluids;
    private final HolderGetter<Chemical> chemicals;

    public MGERecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, MekanismGeneticEngineering.MODID);
        this.fluids = this.output.lookup(Registries.FLUID);
        this.chemicals = this.output.lookup(MekanismRegistries.Keys.CHEMICAL);
    }

    @Override
    protected void buildRecipes() {
        addCraftingRecipes();
        addCookingRecipes();
        addChemicalInfusingRecipes();
        addOxidizingRecipes();
        addRotaryRecipes();
        for (MGESubRecipeProvider provider : List.of(
                new GeneAnalysisRecipeProvider(items, chemicals),
                new StructuralRestorationSynthesisRecipeProvider(items, chemicals),
                new NuclearAcidCentrifugeRecipeProvider(items, chemicals),
                new DropsReproductionRecipeProvider(items, chemicals)
        )) {
            provider.addRecipes(output);
        }
    }

    private void addCraftingRecipes() {
        MGEShapedRecipeBuilder.shaped(MGEItems.SYRINGE)
                .pattern(" I ", " G ", " G ")
                .define('I', vanilla("iron_ingot"))
                .define('G', vanilla("glass_pane"))
                .unlockedBy("has_iron", has(vanilla("iron_ingot").value()))
                .save(output);
        MGEShapedRecipeBuilder.shaped(MGEBlocks.GENE_ANALYZER.getItemHolder())
                .pattern("RNR", "USU", "RTR")
                .define('R', itemTag(MekanismTags.Items.INGOTS_REFINED_OBSIDIAN))
                .define('U', itemTag(MekanismTags.Items.CIRCUITS_ULTIMATE))
                .define('S', MekanismBlocks.STEEL_CASING.getItemHolder())
                .define('N', MekanismItems.NETWORK_READER)
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK.getItemHolder())
                .unlockedBy("has_steel_casing", has(MekanismBlocks.STEEL_CASING.asItem()))
                .save(output, rl("crafting/gene_analyzer"));
        MGEShapedRecipeBuilder.shaped(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE.getItemHolder())
                .pattern("TTT", "USU", "RAR")
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK.getItemHolder())
                .define('U', itemTag(MekanismTags.Items.CIRCUITS_ULTIMATE))
                .define('S', MekanismBlocks.STEEL_CASING.getItemHolder())
                .define('R', itemTag(MekanismTags.Items.INGOTS_REFINED_OBSIDIAN))
                .define('A', itemTag(MekanismTags.Items.ALLOYS_ATOMIC))
                .unlockedBy("has_steel_casing", has(MekanismBlocks.STEEL_CASING.asItem()))
                .save(output, rl("crafting/structural_restoration_synthesis_machine"));
        MGEShapedRecipeBuilder.shaped(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE.getItemHolder())
                .pattern("AEA", "TST", "AEA")
                .define('A', itemTag(MekanismTags.Items.ALLOYS_REINFORCED))
                .define('E', itemTag(MekanismTags.Items.CIRCUITS_ELITE))
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK.getItemHolder())
                .define('S', MekanismBlocks.STEEL_CASING.getItemHolder())
                .unlockedBy("has_steel_casing", has(MekanismBlocks.STEEL_CASING.asItem()))
                .save(output, rl("crafting/nuclear_acid_centrifuge"));
        MGEShapedRecipeBuilder.shaped(MGEBlocks.DROPS_REPRODUCER.getItemHolder())
                .pattern("HUH", "PSP", "HTH")
                .define('H', MekanismItems.HDPE_SHEET)
                .define('U', itemTag(MekanismTags.Items.CIRCUITS_ULTIMATE))
                .define('P', itemTag(MekanismTags.Items.PELLETS_POLONIUM))
                .define('S', MekanismBlocks.STEEL_CASING.getItemHolder())
                .define('T', MekanismBlocks.BASIC_CHEMICAL_TANK.getItemHolder())
                .unlockedBy("has_polonium_pellet", has(MekanismItems.POLONIUM_PELLET.asItem()))
                .save(output, rl("crafting/drops_reproducer"));
    }

    private void addCookingRecipes() {
        Ingredient coalDust = Ingredient.of(HolderSet.direct(MekanismItems.COAL_DUST));
        MGECookingRecipeBuilder.smelting(MGEItems.COAL_TAR, coalDust, 200)
                .experience(0.7F)
                .group("coal_tar")
                .unlockedBy("has_dust_coal", has(MekanismItems.COAL_DUST.asItem()))
                .save(output, rl("smelting/coal_tar_from_dust"));
        MGECookingRecipeBuilder.blasting(MGEItems.COAL_TAR, coalDust, 100)
                .experience(0.7F)
                .group("coal_tar")
                .unlockedBy("has_dust_coal", has(MekanismItems.COAL_DUST.asItem()))
                .save(output, rl("blasting/coal_tar_from_dust"));
    }

    private void addChemicalInfusingRecipes() {
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                        chemical(MGEChemicals.METHANE, 1),
                        chemical(ChemicalIds.CHLORINE, 3),
                        chemicalOutput(MGEChemicals.CHLOROFORM, 1)
                ).unlockedBy("has_chemical_infuser", has(MekanismBlocks.CHEMICAL_INFUSER.asItem()))
                .save(output, rl("chemical_infusing/chloroform"));
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                        chemical(ChemicalIds.CARBON, 1),
                        chemical(ChemicalIds.WATER_VAPOR, 2),
                        chemicalOutput(MGEChemicals.METHANE, 1)
                ).unlockedBy("has_chemical_infuser", has(MekanismBlocks.CHEMICAL_INFUSER.asItem()))
                .save(output, rl("chemical_infusing/methane"));
    }

    private void addOxidizingRecipes() {
        ItemStackToChemicalRecipeBuilder.oxidizing(
                        IngredientCreatorAccess.item().fromHolder(MGEItems.COAL_TAR, 1),
                        chemicalOutput(MGEChemicals.PHENOL, 100)
                ).unlockedBy("has_coal_tar", has(MGEItems.COAL_TAR.asItem()))
                .save(output, rl("oxidizing/phenol"));
    }

    private void addRotaryRecipes() {
        addRotaryRecipe(MGEChemicals.METHANE, MGEFluids.METHANE, MGETags.Fluids.METHANE);
        addRotaryRecipe(MGEChemicals.CHLOROFORM, MGEFluids.CHLOROFORM, MGETags.Fluids.CHLOROFORM);
        addRotaryRecipe(MGEChemicals.PHENOL, MGEFluids.PHENOL, MGETags.Fluids.PHENOL);
    }

    private void addRotaryRecipe(ResourceKey<Chemical> chemical, FluidRegistryObject<?, ?, ?> fluid, TagKey<Fluid> fluidTag) {
        Holder<Chemical> chemicalHolder = chemicals.getOrThrow(chemical);
        RotaryRecipeBuilder.rotary(
                        IngredientCreatorAccess.fluid().from(fluids, fluidTag, 1),
                        IngredientCreatorAccess.chemicalStack().fromHolder(chemicalHolder, 1),
                        new ChemicalStackTemplate(chemicalHolder, 1),
                        new FluidStackTemplate(fluid, 1)
                ).unlockedBy("has_condensentrator", has(MekanismBlocks.ROTARY_CONDENSENTRATOR.asItem()))
                .save(output, rl("rotary/" + chemical.identifier().getPath()));
    }

    private ChemicalStackIngredient chemical(ResourceKey<Chemical> chemical, int amount) {
        return IngredientCreatorAccess.chemicalStack().from(chemicals, chemical, amount);
    }

    private ChemicalStackTemplate chemicalOutput(ResourceKey<Chemical> chemical, int amount) {
        return new ChemicalStackTemplate(chemicals.getOrThrow(chemical), amount);
    }

    private Holder<Item> vanilla(String name) {
        return items.getOrThrow(ResourceKey.create(Registries.ITEM, Identifier.withDefaultNamespace(name)));
    }

    private HolderSet<Item> itemTag(TagKey<Item> tag) {
        return items.getOrThrow(tag);
    }

    private static Identifier rl(String path) {
        return MekanismGeneticEngineering.rl(path);
    }
}
