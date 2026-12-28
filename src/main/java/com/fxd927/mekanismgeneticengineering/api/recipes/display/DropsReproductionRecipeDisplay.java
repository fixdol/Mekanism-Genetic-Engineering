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

public record DropsReproductionRecipeDisplay(SlotDisplay ingredient, SlotDisplay result, SlotDisplay craftingStation, float experience) implements OneInputRecipeDisplay {

    private static final DeferredHolder<Type<?>, Type<DropsReproductionRecipeDisplay>> TYPE = DeferredHolder.create(Registries.RECIPE_DISPLAY, MGERecipeTypes.NAME_DROPS_REPRODUCTION);

    public DropsReproductionRecipeDisplay {
        Objects.requireNonNull(ingredient);
        Objects.requireNonNull(result);
        Objects.requireNonNull(craftingStation);
        Preconditions.checkArgument(experience >= 0, "Experience produced must not be negative");
    }

    @Override
    public Type<DropsReproductionRecipeDisplay> type() {
        return TYPE.value();
    }

    @Override
    public List<SlotDisplay> rawOutputs() {
        if (result instanceof SlotDisplay.Composite(List<SlotDisplay> contents)) {
            return contents.stream().filter(display -> display != SlotDisplay.Empty.INSTANCE).toList();
        }
        return List.of(result);
    }
}
