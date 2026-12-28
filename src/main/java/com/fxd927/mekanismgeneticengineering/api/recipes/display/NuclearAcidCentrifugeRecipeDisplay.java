package com.fxd927.mekanismgeneticengineering.api.recipes.display;

import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.Objects;
import mekanism.api.recipes.display.recipe.MekanismRecipeDisplay;
import mekanism.api.recipes.display.recipe.OneInputRecipeDisplay;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * 核酸遠心分離のレシピ本の表示。アイテム1つとケミカル2つから DNA。
 */
public record NuclearAcidCentrifugeRecipeDisplay(SlotDisplay itemIngredient, SlotDisplay firstChemicalIngredient, SlotDisplay secondChemicalIngredient, SlotDisplay result,
                                                 SlotDisplay craftingStation, float experience) implements MekanismRecipeDisplay {

    private static final DeferredHolder<Type<?>, Type<NuclearAcidCentrifugeRecipeDisplay>> TYPE = DeferredHolder.create(Registries.RECIPE_DISPLAY, MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE);

    public NuclearAcidCentrifugeRecipeDisplay {
        Objects.requireNonNull(itemIngredient);
        Objects.requireNonNull(firstChemicalIngredient);
        Objects.requireNonNull(secondChemicalIngredient);
        Objects.requireNonNull(result);
        Objects.requireNonNull(craftingStation);
        Preconditions.checkArgument(experience >= 0, "Experience produced must not be negative");
    }

    @Override
    public Type<NuclearAcidCentrifugeRecipeDisplay> type() {
        return TYPE.value();
    }

    @Override
    public List<SlotDisplay> ingredients() {
        return List.of(itemIngredient, firstChemicalIngredient, secondChemicalIngredient);
    }
}
