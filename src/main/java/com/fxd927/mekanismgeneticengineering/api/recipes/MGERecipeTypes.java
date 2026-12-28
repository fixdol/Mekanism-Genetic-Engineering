package com.fxd927.mekanismgeneticengineering.api.recipes;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * このmodのレシピの種類の名前と、登録済みの種類への参照。
 * 実際の登録は common.recipe.MGERecipeType で行う。
 */
public class MGERecipeTypes {

    private MGERecipeTypes() {
    }

    public static final String MODID = "mekanismgeneticengineering";

    public static final Identifier NAME_GENE_ANALYSIS = rl("gene_analysis");
    public static final Identifier NAME_STRUCTURAL_RESTORATION_SYNTHESIS = rl("structural_restoration_synthesis");
    public static final Identifier NAME_NUCLEAR_ACID_CENTRIFUGE = rl("nuclear_acid_centrifuge");
    public static final Identifier NAME_DROPS_REPRODUCTION = rl("drops_reproduction");

    public static final DeferredHolder<RecipeType<?>, RecipeType<GeneAnalysisRecipe>> TYPE_GENE_ANALYSIS = DeferredHolder.create(Registries.RECIPE_TYPE, NAME_GENE_ANALYSIS);
    public static final DeferredHolder<RecipeType<?>, RecipeType<StructuralRestorationSynthesisRecipe>> TYPE_STRUCTURAL_RESTORATION_SYNTHESIS = DeferredHolder.create(Registries.RECIPE_TYPE, NAME_STRUCTURAL_RESTORATION_SYNTHESIS);
    public static final DeferredHolder<RecipeType<?>, RecipeType<NuclearAcidCentrifugeRecipe>> TYPE_NUCLEAR_ACID_CENTRIFUGE = DeferredHolder.create(Registries.RECIPE_TYPE, NAME_NUCLEAR_ACID_CENTRIFUGE);
    public static final DeferredHolder<RecipeType<?>, RecipeType<DropsReproductionRecipe>> TYPE_DROPS_REPRODUCTION = DeferredHolder.create(Registries.RECIPE_TYPE, NAME_DROPS_REPRODUCTION);

    /**
     * レシピ本・JEI に「この機械で作る」と出すための表示。
     */
    public static SlotDisplay machineDisplay(String machine) {
        return new SlotDisplay.ItemSlotDisplay(DeferredHolder.create(ResourceKey.create(Registries.ITEM, rl(machine))));
    }

    public static Identifier rl(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
