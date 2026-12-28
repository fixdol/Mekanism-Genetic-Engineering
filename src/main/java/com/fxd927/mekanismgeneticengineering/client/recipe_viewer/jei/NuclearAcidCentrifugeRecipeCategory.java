package com.fxd927.mekanismgeneticengineering.client.recipe_viewer.jei;

import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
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

/**
 * JEI: 核酸遠心分離（アイテム + ケミカル2つ → DNA）。
 */
public class NuclearAcidCentrifugeRecipeCategory extends HolderRecipeCategory<NuclearAcidCentrifugeRecipe> {

    private final GuiSlot input;
    private final GuiGauge<?> firstInput;
    private final GuiGauge<?> secondInput;
    private final GuiGauge<?> output;

    public NuclearAcidCentrifugeRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<NuclearAcidCentrifugeRecipe> recipeType) {
        super(helper, recipeType);
        input = addSlot(SlotType.INPUT, 54, 40);
        firstInput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT_1), this, 5, 15));
        secondInput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT_2), this, 28, 15));
        output = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT), this, 133, 13));
        addSlot(SlotType.OUTPUT, 154, 56).with(SlotOverlay.PLUS);
        addSlot(SlotType.POWER, 154, 14).with(SlotOverlay.POWER);
        addConstantProgress(ProgressType.LARGE_RIGHT, 77, 43);
        addElement(new GuiHorizontalPowerBar(this, RecipeViewerUtils.FULL_BAR, 115, 75));
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<NuclearAcidCentrifugeRecipe> recipeHolder, IFocusGroup focusGroup) {
        NuclearAcidCentrifugeRecipe recipe = recipeHolder.value();
        initItem(builder, RecipeIngredientRole.INPUT, input, recipe.getItemInput().display());
        initChemical(builder, RecipeIngredientRole.INPUT, firstInput, recipe.getFirstInput().display());
        initChemical(builder, RecipeIngredientRole.INPUT, secondInput, recipe.getSecondInput().display());
        initChemical(builder, RecipeIngredientRole.OUTPUT, output, new ChemicalStackSlotDisplay(recipe.getOutput()));
    }
}
