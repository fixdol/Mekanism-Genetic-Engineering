package com.fxd927.mekanismgeneticengineering.client.recipe_viewer.jei;

import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import mekanism.client.gui.element.bar.GuiHorizontalPowerBar;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.RecipeViewerUtils;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplay;

import javax.annotation.Nullable;

public class GeneAnalysisRecipeCategory extends HolderRecipeCategory<GeneAnalysisRecipe> {

    private final GuiGauge<?> input;
    private final GuiGauge<?> firstOutput;
    private final GuiGauge<?> secondOutput;
    private final GuiGauge<?> thirdOutput;

    public GeneAnalysisRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<GeneAnalysisRecipe> recipeType) {
        super(helper, recipeType);
        input = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 7, 4));
        firstOutput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT_1), this, 83, 17));
        secondOutput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT_2), this, 106, 17));
        thirdOutput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT), this, 129, 17));
        addSlot(SlotType.INPUT, 8, 65).with(SlotOverlay.MINUS);
        addSlot(SlotType.POWER, 153, 7).with(SlotOverlay.POWER);
        addConstantProgress(ProgressType.LARGE_RIGHT, 30, 43);
        addElement(new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR, 158, 25));
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<GeneAnalysisRecipe> recipeHolder, IFocusGroup focusGroup) {
        GeneAnalysisRecipe recipe = recipeHolder.value();
        initChemical(builder, RecipeIngredientRole.INPUT, input, recipe.getInput().display());
        initChemical(builder, RecipeIngredientRole.OUTPUT, firstOutput, new ChemicalStackSlotDisplay(recipe.getFirstOutput()));
        initChemical(builder, RecipeIngredientRole.OUTPUT, secondOutput, chemicalOrEmpty(recipe.getSecondOutput()));
        initChemical(builder, RecipeIngredientRole.OUTPUT, thirdOutput, chemicalOrEmpty(recipe.getThirdOutput()));
    }

    private static SlotDisplay chemicalOrEmpty(@Nullable ChemicalStackTemplate output) {
        return output == null ? SlotDisplay.Empty.INSTANCE : new ChemicalStackSlotDisplay(output);
    }
}
