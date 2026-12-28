package com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input;

import mekanism.api.chemical.ChemicalStack;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

/**
 * アイテム1つ + ケミカル2つの入力（核酸遠心分離機）。
 */
public record ItemBiChemicalRecipeInput(ItemStack item, ChemicalStack first, ChemicalStack second) implements RecipeInput {

    @Override
    public ItemStack getItem(int index) {
        if (index != 0) {
            throw new IllegalArgumentException("No item for index " + index);
        }
        return item;
    }

    public ChemicalStack getChemical(int index) {
        return switch (index) {
            case 0 -> first;
            case 1 -> second;
            default -> throw new IllegalArgumentException("No chemical for index " + index);
        };
    }

    @Override
    public int size() {
        //バニラから見えるのはアイテム1つだけ
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return item.isEmpty() || first.isEmpty() || second.isEmpty();
    }
}
