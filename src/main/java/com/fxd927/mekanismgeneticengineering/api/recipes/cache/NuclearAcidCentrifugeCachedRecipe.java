package com.fxd927.mekanismgeneticengineering.api.recipes.cache;

import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

/**
 * 核酸遠心分離の処理。アイテム1つ + タンク2つ → タンク1つ。ケミカル2つはどちらのタンクに入れても動く。
 */
public class NuclearAcidCentrifugeCachedRecipe extends CachedRecipe<NuclearAcidCentrifugeRecipe> {

    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> firstInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> secondInputHandler;
    private final IOutputHandler<ChemicalStackTemplate> outputHandler;

    private boolean swapped;
    @Nullable
    private ItemStack itemInput;
    @Nullable
    private ChemicalStack firstInput;
    @Nullable
    private ChemicalStack secondInput;

    public NuclearAcidCentrifugeCachedRecipe(NuclearAcidCentrifugeRecipe recipe, BooleanSupplier recheckAllErrors, IInputHandler<Item, ItemStack> itemInputHandler,
          IInputHandler<Chemical, ChemicalStack> firstInputHandler, IInputHandler<Chemical, ChemicalStack> secondInputHandler, IOutputHandler<ChemicalStackTemplate> outputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = Objects.requireNonNull(itemInputHandler, "Item input handler cannot be null.");
        this.firstInputHandler = Objects.requireNonNull(firstInputHandler, "First input handler cannot be null.");
        this.secondInputHandler = Objects.requireNonNull(secondInputHandler, "Second input handler cannot be null.");
        this.outputHandler = Objects.requireNonNull(outputHandler, "Output handler cannot be null.");
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (!tracker.shouldContinueChecking()) {
            return;
        }
        Boolean swap = recipe.findSwap(itemInputHandler.getInput(), firstInputHandler.getInput(), secondInputHandler.getInput());
        if (swap == null) {
            tracker.mismatchedRecipe();
            return;
        }
        swapped = swap;
        itemInput = itemInputHandler.getRecipeInput(recipe.getItemInput());
        //入れ替えのときは、1つ目のタンクから2つ目の材料を使う
        firstInput = firstInputHandler.getRecipeInput(swapped ? recipe.getSecondInput() : recipe.getFirstInput());
        secondInput = secondInputHandler.getRecipeInput(swapped ? recipe.getFirstInput() : recipe.getSecondInput());
        if (itemInputHandler.isEmpty(itemInput) || firstInputHandler.isEmpty(firstInput) || secondInputHandler.isEmpty(secondInput)) {
            tracker.mismatchedRecipe();
            return;
        }
        itemInputHandler.calculateOperationsCanSupport(tracker, itemInput);
        if (tracker.shouldContinueChecking()) {
            firstInputHandler.calculateOperationsCanSupport(tracker, firstInput);
        }
        if (tracker.shouldContinueChecking()) {
            secondInputHandler.calculateOperationsCanSupport(tracker, secondInput);
        }
        if (tracker.shouldContinueChecking()) {
            outputHandler.calculateOperationsCanSupport(tracker, recipe.getOutput());
        }
    }

    @Override
    public boolean isInputValid() {
        ItemStack item = itemInputHandler.getInput();
        ChemicalStack first = firstInputHandler.getInput();
        ChemicalStack second = secondInputHandler.getInput();
        if (itemInputHandler.isEmpty(item) || firstInputHandler.isEmpty(first) || secondInputHandler.isEmpty(second)) {
            return false;
        }
        return recipe.test(item, first, second);
    }

    @Override
    protected boolean finishProcessing(int operations, TransactionContext transaction) {
        return itemInputHandler.use(itemInput, operations, transaction) &&
               firstInputHandler.use(firstInput, operations, transaction) &&
               secondInputHandler.use(secondInput, operations, transaction) &&
               outputHandler.handleOutput(recipe.getOutput(), operations, transaction);
    }
}
