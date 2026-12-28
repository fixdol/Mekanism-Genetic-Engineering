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
 * 遺伝子解析のレシピ本の表示。DNA 1つから遺伝子を最大3つ。
 */
public record GeneAnalysisRecipeDisplay(SlotDisplay ingredient, SlotDisplay result, SlotDisplay craftingStation, float experience) implements OneInputRecipeDisplay {

    private static final DeferredHolder<Type<?>, Type<GeneAnalysisRecipeDisplay>> TYPE = DeferredHolder.create(Registries.RECIPE_DISPLAY, MGERecipeTypes.NAME_GENE_ANALYSIS);

    public GeneAnalysisRecipeDisplay {
        Objects.requireNonNull(ingredient);
        Objects.requireNonNull(result);
        Objects.requireNonNull(craftingStation);
        Preconditions.checkArgument(experience >= 0, "Experience produced must not be negative");
    }

    @Override
    public Type<GeneAnalysisRecipeDisplay> type() {
        return TYPE.value();
    }

    @Override
    public List<SlotDisplay> rawOutputs() {
        //result は出力をまとめた Composite。中身を1つずつに分けて返す
        //無い出力（Empty）は除く
        if (result instanceof SlotDisplay.Composite(List<SlotDisplay> contents)) {
            return contents.stream().filter(display -> display != SlotDisplay.Empty.INSTANCE).toList();
        }
        return List.of(result);
    }
}
