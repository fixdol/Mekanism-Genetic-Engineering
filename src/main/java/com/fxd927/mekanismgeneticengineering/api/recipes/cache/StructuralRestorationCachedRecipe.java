package com.fxd927.mekanismgeneticengineering.api.recipes.cache;

import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

/**
 * 構造修復合成の処理。タンク3つ（3つ目は空でもよい）→ タンク1つ。
 * <p>
 * 材料をどのタンクに入れても動くように、毎回「材料 → タンク」の割り当てを調べてから、そのタンクから消費する。
 */
public class StructuralRestorationCachedRecipe extends CachedRecipe<StructuralRestorationSynthesisRecipe> {

    private final IInputHandler<Chemical, ChemicalStack>[] inputHandlers;
    private final IOutputHandler<ChemicalStackTemplate> outputHandler;

    /** 材料 i を消費するタンクの番号。 */
    private int @Nullable [] assignment;
    /** 材料 i として実際に使う量（getRecipeInput の結果）。 */
    private final ChemicalStack[] recipeInputs = new ChemicalStack[3];

    @SuppressWarnings("unchecked")
    public StructuralRestorationCachedRecipe(StructuralRestorationSynthesisRecipe recipe, BooleanSupplier recheckAllErrors, IInputHandler<Chemical, ChemicalStack> firstInputHandler,
          IInputHandler<Chemical, ChemicalStack> secondInputHandler, IInputHandler<Chemical, ChemicalStack> thirdInputHandler, IOutputHandler<ChemicalStackTemplate> outputHandler) {
        super(recipe, recheckAllErrors);
        this.inputHandlers = new IInputHandler[]{
              Objects.requireNonNull(firstInputHandler, "First input handler cannot be null."),
              Objects.requireNonNull(secondInputHandler, "Second input handler cannot be null."),
              Objects.requireNonNull(thirdInputHandler, "Third input handler cannot be null.")
        };
        this.outputHandler = Objects.requireNonNull(outputHandler, "Output handler cannot be null.");
    }

    private int inputCount() {
        return recipe.hasThirdInput() ? 3 : 2;
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (!tracker.shouldContinueChecking()) {
            return;
        }
        assignment = recipe.findAssignment(inputHandlers[0].getInput(), inputHandlers[1].getInput(), inputHandlers[2].getInput());
        if (assignment == null) {
            //タンクの中身がレシピに合わない
            tracker.mismatchedRecipe();
            return;
        }
        int inputs = inputCount();
        for (int i = 0; i < inputs; i++) {
            IInputHandler<Chemical, ChemicalStack> handler = inputHandlers[assignment[i]];
            ChemicalStack input = handler.getRecipeInput(Objects.requireNonNull(recipe.getInput(i)));
            if (handler.isEmpty(input)) {
                tracker.mismatchedRecipe();
                return;
            }
            recipeInputs[i] = input;
        }
        for (int i = 0; i < inputs && tracker.shouldContinueChecking(); i++) {
            inputHandlers[assignment[i]].calculateOperationsCanSupport(tracker, recipeInputs[i]);
        }
        if (tracker.shouldContinueChecking()) {
            outputHandler.calculateOperationsCanSupport(tracker, recipe.getOutput());
        }
    }

    @Override
    public boolean isInputValid() {
        ChemicalStack first = inputHandlers[0].getInput();
        ChemicalStack second = inputHandlers[1].getInput();
        if (inputHandlers[0].isEmpty(first) || inputHandlers[1].isEmpty(second)) {
            return false;
        }
        return recipe.test(first, second, inputHandlers[2].getInput());
    }

    @Override
    protected boolean finishProcessing(int operations, TransactionContext transaction) {
        if (assignment == null) {
            return false;
        }
        int inputs = inputCount();
        for (int i = 0; i < inputs; i++) {
            if (!inputHandlers[assignment[i]].use(recipeInputs[i], operations, transaction)) {
                return false;
            }
        }
        return outputHandler.handleOutput(recipe.getOutput(), operations, transaction);
    }
}
