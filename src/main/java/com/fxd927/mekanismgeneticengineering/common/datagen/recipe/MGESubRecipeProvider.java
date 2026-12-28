package com.fxd927.mekanismgeneticengineering.common.datagen.recipe;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger.TriggerInstance;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.ItemLike;

public abstract class MGESubRecipeProvider {

    protected final HolderGetter<Item> items;
    protected final HolderGetter<Chemical> chemicals;

    protected MGESubRecipeProvider(HolderGetter<Item> items, HolderGetter<Chemical> chemicals) {
        this.items = items;
        this.chemicals = chemicals;
    }

    public abstract void addRecipes(RecipeOutput output);

    protected ChemicalStackIngredient chemical(ResourceKey<Chemical> chemical, int amount) {
        return IngredientCreatorAccess.chemicalStack().from(chemicals, chemical, amount);
    }

    protected ChemicalStackTemplate chemicalOutput(ResourceKey<Chemical> chemical, int amount) {
        return new ChemicalStackTemplate(chemicals.getOrThrow(chemical), amount);
    }

    protected ItemStackIngredient vanillaItem(String name, int count) {
        return IngredientCreatorAccess.item().from(items, vanilla(name), count);
    }

    protected ItemStackTemplate vanillaOutput(String name, int count) {
        return new ItemStackTemplate(items.getOrThrow(vanilla(name)), count);
    }

    protected Criterion<TriggerInstance> has(ItemLike item) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, item));
    }

    protected static ResourceKey<Item> vanilla(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.withDefaultNamespace(name));
    }

    protected static Identifier rl(String path) {
        return MekanismGeneticEngineering.rl(path);
    }
}
