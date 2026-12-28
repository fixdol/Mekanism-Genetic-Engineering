package com.fxd927.mekanismgeneticengineering.client.recipe_viewer.jei;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import mekanism.api.recipes.display.slot.ChanceSlotDisplay;
import mekanism.common.util.text.TextUtils;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.display.SlotDisplay;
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
 * JEI: ドロップ生成（DNA → アイテム3つ。2つ目・3つ目は確率）。確率はスロットの下に % で出す（Mekanism の精密製材機と同じ）。
 */
public class DropsReproductionRecipeCategory extends HolderRecipeCategory<DropsReproductionRecipe> {

    private final GuiGauge<?> input;
    private final GuiSlot firstOutput;
    private final GuiSlot secondOutput;
    private final GuiSlot thirdOutput;

    public DropsReproductionRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<DropsReproductionRecipe> recipeType) {
        super(helper, recipeType);
        input = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 7, 4));
        addSlot(SlotType.POWER, 153, 7).with(SlotOverlay.POWER);
        addSlot(SlotType.INPUT, 8, 65).with(SlotOverlay.MINUS);
        firstOutput = addSlot(SlotType.OUTPUT, 100, 35);
        secondOutput = addSlot(SlotType.OUTPUT, 118, 35);
        thirdOutput = addSlot(SlotType.OUTPUT, 136, 35);
        addElement(new GuiVerticalPowerBar(this, RecipeViewerUtils.FULL_BAR, 158, 25));
        addSimpleProgress(ProgressType.LARGE_RIGHT, 40, 40);
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<DropsReproductionRecipe> recipeHolder, IFocusGroup focuses) {
        super.createRecipeExtras(builder, recipeHolder, focuses);
        DropsReproductionRecipe recipe = recipeHolder.value();
        addChanceText(builder, secondOutput, recipe.getSecondOutput(), recipe.getSecondChance());
        addChanceText(builder, thirdOutput, recipe.getThirdOutput(), recipe.getThirdChance());
    }

    private void addChanceText(IRecipeExtrasBuilder builder, GuiSlot slot, ItemStackTemplate output, double chance) {
        if (output != null && chance > 0 && chance < 1) {
            builder.addText(TextUtils.getPercent(chance), slot.getWidth(), font().lineHeight)
                  .setPosition(getLeftPos() + slot.getRelativeX(), getTopPos() + slot.getRelativeBottom() + 1)
                  .setTextAlignment(HorizontalAlignment.CENTER)
                  .setColor(titleTextColor());
        }
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<DropsReproductionRecipe> recipeHolder, IFocusGroup focusGroup) {
        DropsReproductionRecipe recipe = recipeHolder.value();
        initChemical(builder, RecipeIngredientRole.INPUT, input, recipe.getInput().display());
        initItem(builder, RecipeIngredientRole.OUTPUT, firstOutput, new SlotDisplay.ItemStackSlotDisplay(recipe.getFirstOutput()));
        if (recipe.getSecondOutput() != null) {
            initItem(builder, RecipeIngredientRole.OUTPUT, secondOutput, chanceDisplay(recipe.getSecondOutput(), recipe.getSecondChance()));
        }
        if (recipe.getThirdOutput() != null) {
            initItem(builder, RecipeIngredientRole.OUTPUT, thirdOutput, chanceDisplay(recipe.getThirdOutput(), recipe.getThirdChance()));
        }
    }

    private static SlotDisplay chanceDisplay(ItemStackTemplate output, double chance) {
        SlotDisplay display = new SlotDisplay.ItemStackSlotDisplay(output);
        return chance >= 1 ? display : ChanceSlotDisplay.create(display, chance);
    }
}
