package com.fxd927.mekanismgeneticengineering.api.recipes.outputs;

import com.fxd927.mekanismgeneticengineering.api.recipes.DropsReproductionRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import java.util.Objects;
import mekanism.api.AutomationType;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

/**
 * 出力が3つある機械用の出力処理。Mekanism の OutputHelper の「1つの入れ物」用の処理を3つ組み合わせている。
 */
public class MGEOutputHelper {

    private MGEOutputHelper() {
    }

    /**
     * 遺伝子解析機: 遺伝子を3つのタンクに入れる。2つ目・3つ目が無いレシピもある。
     */
    public static IOutputHandler<GeneAnalysisRecipe.Output> getOutputHandler(IChemicalTank firstTank, IChemicalTank secondTank, IChemicalTank thirdTank,
          RecipeError notEnoughSpaceError) {
        IOutputHandler<ChemicalStackTemplate> first = OutputHelper.getOutputHandler(firstTank, notEnoughSpaceError);
        IOutputHandler<ChemicalStackTemplate> second = OutputHelper.getOutputHandler(secondTank, notEnoughSpaceError);
        IOutputHandler<ChemicalStackTemplate> third = OutputHelper.getOutputHandler(thirdTank, notEnoughSpaceError);
        return new IOutputHandler<>() {
            @Override
            public boolean handleOutput(GeneAnalysisRecipe.@Nullable Output toOutput, int operations, TransactionContext transaction) {
                if (toOutput == null) {
                    return false;
                }
                return first.handleOutput(toOutput.first(), operations, transaction) &&
                       (toOutput.second() == null || second.handleOutput(toOutput.second(), operations, transaction)) &&
                       (toOutput.third() == null || third.handleOutput(toOutput.third(), operations, transaction));
            }

            @Override
            public void calculateOperationsCanSupport(OperationTracker tracker, GeneAnalysisRecipe.Output toOutput) {
                first.calculateOperationsCanSupport(tracker, toOutput.first());
                if (tracker.shouldContinueChecking() && toOutput.second() != null) {
                    second.calculateOperationsCanSupport(tracker, toOutput.second());
                }
                if (tracker.shouldContinueChecking() && toOutput.third() != null) {
                    third.calculateOperationsCanSupport(tracker, toOutput.third());
                }
            }
        };
    }

    /**
     * ドロップ生成機: 1つ目は必ず、2つ目・3つ目は確率でスロットに入れる。
     * 空き容量は「確率を無視して全部出た場合」で計算する（Mekanism の精密製材機と同じ考え方）。
     */
    public static IOutputHandler<DropsReproductionRecipe.ChanceOutput> getOutputHandler(IInventorySlot firstSlot, IInventorySlot secondSlot, IInventorySlot thirdSlot,
          RecipeError notEnoughSpaceError) {
        Objects.requireNonNull(firstSlot, "First slot cannot be null.");
        Objects.requireNonNull(secondSlot, "Second slot cannot be null.");
        Objects.requireNonNull(thirdSlot, "Third slot cannot be null.");
        IOutputHandler<ItemStackTemplate> first = OutputHelper.getOutputHandler(firstSlot, notEnoughSpaceError);
        IOutputHandler<ItemStackTemplate> second = OutputHelper.getOutputHandler(secondSlot, notEnoughSpaceError);
        IOutputHandler<ItemStackTemplate> third = OutputHelper.getOutputHandler(thirdSlot, notEnoughSpaceError);
        return new IOutputHandler<>() {
            @Override
            public boolean handleOutput(DropsReproductionRecipe.@Nullable ChanceOutput toOutput, int operations, TransactionContext transaction) {
                if (toOutput == null) {
                    return false;
                } else if (operations == 0) {
                    return true;
                }
                if (!first.handleOutput(toOutput.getFirstOutput(), operations, transaction)) {
                    return false;
                }
                //確率の出力は処理1回ごとに抽選して、出た分だけまとめて入れる
                int secondAmount = 0;
                int thirdAmount = 0;
                for (int i = 0; i < operations; i++) {
                    ItemStackTemplate nextSecond = toOutput.nextSecondOutput();
                    if (nextSecond != null) {
                        secondAmount += nextSecond.count();
                    }
                    ItemStackTemplate nextThird = toOutput.nextThirdOutput();
                    if (nextThird != null) {
                        thirdAmount += nextThird.count();
                    }
                }
                return insert(secondSlot, toOutput.getMaxSecondOutput(), secondAmount, transaction) &&
                       insert(thirdSlot, toOutput.getMaxThirdOutput(), thirdAmount, transaction);
            }

            @Override
            public void calculateOperationsCanSupport(OperationTracker tracker, DropsReproductionRecipe.ChanceOutput toOutput) {
                first.calculateOperationsCanSupport(tracker, toOutput.getFirstOutput());
                ItemStackTemplate maxSecond = toOutput.getMaxSecondOutput();
                if (tracker.shouldContinueChecking() && maxSecond != null) {
                    second.calculateOperationsCanSupport(tracker, maxSecond);
                }
                ItemStackTemplate maxThird = toOutput.getMaxThirdOutput();
                if (tracker.shouldContinueChecking() && maxThird != null) {
                    third.calculateOperationsCanSupport(tracker, maxThird);
                }
            }
        };
    }

    private static boolean insert(IInventorySlot slot, @Nullable ItemStackTemplate type, int amount, TransactionContext transaction) {
        if (type == null || amount <= 0) {
            return true;
        }
        return slot.insert(ItemResource.of(type), amount, transaction, AutomationType.INTERNAL) == amount;
    }
}
