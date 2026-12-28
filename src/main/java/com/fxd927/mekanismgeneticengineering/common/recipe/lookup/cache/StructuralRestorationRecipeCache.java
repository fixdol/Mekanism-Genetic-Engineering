package com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache;

import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.AbstractInputRecipeCache;
import net.minecraft.core.TypedInstance;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * 構造修復合成のレシピ検索。順番を問わない3入力なので、Mekanism の高速キャッシュは使わず全レシピを順に見る
 * （レシピ数は数十なので十分速い）。
 * <p>
 * 3つ目の材料があるレシピを先に調べる。こうしないと、2材料のレシピが3材料のレシピを横取りしてしまう。
 */
public class StructuralRestorationRecipeCache extends AbstractInputRecipeCache<StructuralRestorationSynthesisRecipe> {

    private final List<RecipeHolder<StructuralRestorationSynthesisRecipe>> recipes = new ArrayList<>();

    public StructuralRestorationRecipeCache(MekanismRecipeType<?, ?, ?, StructuralRestorationSynthesisRecipe, ?> recipeType) {
        super(recipeType);
    }

    @Override
    public void clear() {
        super.clear();
        recipes.clear();
    }

    @Override
    protected void initCache(List<RecipeHolder<StructuralRestorationSynthesisRecipe>> recipes) {
        this.recipes.clear();
        this.recipes.addAll(recipes);
        this.recipes.sort(Comparator.comparing(holder -> !holder.value().hasThirdInput()));
    }

    /**
     * このケミカルを使うレシピがあるか（タンクに入れてよいか）。
     */
    public boolean containsInput(@Nullable Level level, TypedInstance<Chemical> input) {
        if (MGEInputHelper.isEmptyChemical(input)) {
            return false;
        }
        initCacheIfNeeded(level);
        for (RecipeHolder<StructuralRestorationSynthesisRecipe> holder : recipes) {
            if (holder.value().containsType(input)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 他のタンクにすでに入っているケミカルと一緒に使うレシピがあるか。空のタンクは無視する。
     */
    public boolean containsInput(@Nullable Level level, TypedInstance<Chemical> input, TypedInstance<Chemical> other1, TypedInstance<Chemical> other2) {
        if (MGEInputHelper.isEmptyChemical(input)) {
            return false;
        }
        initCacheIfNeeded(level);
        boolean empty1 = MGEInputHelper.isEmptyChemical(other1);
        boolean empty2 = MGEInputHelper.isEmptyChemical(other2);
        for (RecipeHolder<StructuralRestorationSynthesisRecipe> holder : recipes) {
            StructuralRestorationSynthesisRecipe recipe = holder.value();
            if (recipe.containsType(input) && (empty1 || recipe.containsType(other1)) && (empty2 || recipe.containsType(other2))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public RecipeHolder<StructuralRestorationSynthesisRecipe> findFirstRecipe(@Nullable Level level, ChemicalStack first, ChemicalStack second, ChemicalStack third) {
        if (first.isEmpty() || second.isEmpty()) {
            return null;
        }
        initCacheIfNeeded(level);
        for (RecipeHolder<StructuralRestorationSynthesisRecipe> holder : recipes) {
            if (holder.value().test(first, second, third)) {
                return holder;
            }
        }
        return null;
    }
}
