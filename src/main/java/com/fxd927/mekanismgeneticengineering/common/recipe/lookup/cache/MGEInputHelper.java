package com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache;

import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalIds;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.chemical.ChemicalStack;
import net.minecraft.core.TypedInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.transfer.item.ItemResource;
import org.jspecify.annotations.Nullable;

/**
 * 入力が空かどうかの判定。Mekanism の ChemicalInputCache / ItemInputCache と同じ判定。
 */
public class MGEInputHelper {

    private MGEInputHelper() {
    }

    public static boolean isEmpty(@Nullable TypedInstance<?> input) {
        return switch (input) {
            case null -> true;
            case ChemicalStack stack -> stack.isEmpty();
            case ChemicalResource resource -> resource.isEmpty();
            case ItemStack stack -> stack.isEmpty();
            case ItemResource resource -> resource.isEmpty();
            default -> input.typeHolder().value() == Items.AIR || input.typeHolder().unwrapKey().filter(ChemicalIds.EMPTY::equals).isPresent();
        };
    }

    public static boolean isEmptyChemical(@Nullable TypedInstance<Chemical> input) {
        return isEmpty(input);
    }

    public static boolean isEmptyItem(@Nullable TypedInstance<Item> input) {
        return isEmpty(input);
    }
}
