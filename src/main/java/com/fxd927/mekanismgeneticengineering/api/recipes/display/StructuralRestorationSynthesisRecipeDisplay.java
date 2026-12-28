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
 * 構造修復合成のレシピ本の表示。遺伝子 2〜3 つから DNA。3つ目が無いレシピは thirdIngredient が Empty。
 */
public record StructuralRestorationSynthesisRecipeDisplay(SlotDisplay firstIngredient, SlotDisplay secondIngredient, SlotDisplay thirdIngredient, SlotDisplay result,
                                                          SlotDisplay craftingStation, float experience) implements MekanismRecipeDisplay {

    private static final DeferredHolder<Type<?>, Type<StructuralRestorationSynthesisRecipeDisplay>> TYPE = DeferredHolder.create(Registries.RECIPE_DISPLAY, MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS);

    public StructuralRestorationSynthesisRecipeDisplay {
        Objects.requireNonNull(firstIngredient);
        Objects.requireNonNull(secondIngredient);
        Objects.requireNonNull(thirdIngredient);
        Objects.requireNonNull(result);
        Objects.requireNonNull(craftingStation);
        Preconditions.checkArgument(experience >= 0, "Experience produced must not be negative");
    }

    @Override
    public Type<StructuralRestorationSynthesisRecipeDisplay> type() {
        return TYPE.value();
    }

    @Override
    public List<SlotDisplay> ingredients() {
        if (thirdIngredient == SlotDisplay.Empty.INSTANCE) {
            return List.of(firstIngredient, secondIngredient);
        }
        return List.of(firstIngredient, secondIngredient, thirdIngredient);
    }
}
