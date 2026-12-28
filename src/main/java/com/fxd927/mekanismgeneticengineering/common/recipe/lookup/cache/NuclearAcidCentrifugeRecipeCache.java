package com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache;

import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import java.util.ArrayList;
import java.util.List;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.AbstractInputRecipeCache;
import net.minecraft.core.TypedInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * 核酸遠心分離のレシピ検索。アイテム + 順番を問わないケミカル2つなので、全レシピを順に見る。
 */
public class NuclearAcidCentrifugeRecipeCache extends AbstractInputRecipeCache<NuclearAcidCentrifugeRecipe> {

    private final List<RecipeHolder<NuclearAcidCentrifugeRecipe>> recipes = new ArrayList<>();

    public NuclearAcidCentrifugeRecipeCache(MekanismRecipeType<?, ?, ?, NuclearAcidCentrifugeRecipe, ?> recipeType) {
        super(recipeType);
    }

    @Override
    public void clear() {
        super.clear();
        recipes.clear();
    }

    @Override
    protected void initCache(List<RecipeHolder<NuclearAcidCentrifugeRecipe>> recipes) {
        this.recipes.clear();
        this.recipes.addAll(recipes);
    }

    public boolean containsItemInput(@Nullable Level level, TypedInstance<Item> input) {
        if (MGEInputHelper.isEmptyItem(input)) {
            return false;
        }
        initCacheIfNeeded(level);
        for (RecipeHolder<NuclearAcidCentrifugeRecipe> holder : recipes) {
            if (holder.value().containsItemType(input)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsChemicalInput(@Nullable Level level, TypedInstance<Chemical> input) {
        if (MGEInputHelper.isEmptyChemical(input)) {
            return false;
        }
        initCacheIfNeeded(level);
        for (RecipeHolder<NuclearAcidCentrifugeRecipe> holder : recipes) {
            if (holder.value().containsChemicalType(input)) {
                return true;
            }
        }
        return false;
    }

    /**
     * アイテムを、今入っているケミカルと一緒に使うレシピがあるか。空のタンクは無視する。
     */
    public boolean containsItemInput(@Nullable Level level, TypedInstance<Item> item, TypedInstance<Chemical> first, TypedInstance<Chemical> second) {
        if (MGEInputHelper.isEmptyItem(item)) {
            return false;
        }
        initCacheIfNeeded(level);
        boolean empty1 = MGEInputHelper.isEmptyChemical(first);
        boolean empty2 = MGEInputHelper.isEmptyChemical(second);
        for (RecipeHolder<NuclearAcidCentrifugeRecipe> holder : recipes) {
            NuclearAcidCentrifugeRecipe recipe = holder.value();
            if (recipe.containsItemType(item) && (empty1 || recipe.containsChemicalType(first)) && (empty2 || recipe.containsChemicalType(second))) {
                return true;
            }
        }
        return false;
    }

    /**
     * ケミカルを、今入っているアイテムともう一方のケミカルと一緒に使うレシピがあるか。空のものは無視する。
     */
    public boolean containsChemicalInput(@Nullable Level level, TypedInstance<Chemical> chemical, TypedInstance<Item> item, TypedInstance<Chemical> other) {
        if (MGEInputHelper.isEmptyChemical(chemical)) {
            return false;
        }
        initCacheIfNeeded(level);
        boolean emptyItem = MGEInputHelper.isEmptyItem(item);
        boolean emptyOther = MGEInputHelper.isEmptyChemical(other);
        for (RecipeHolder<NuclearAcidCentrifugeRecipe> holder : recipes) {
            NuclearAcidCentrifugeRecipe recipe = holder.value();
            if (recipe.containsChemicalType(chemical) && (emptyItem || recipe.containsItemType(item)) && (emptyOther || recipe.containsChemicalType(other))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public RecipeHolder<NuclearAcidCentrifugeRecipe> findFirstRecipe(@Nullable Level level, ItemStack item, ChemicalStack first, ChemicalStack second) {
        if (item.isEmpty() || first.isEmpty() || second.isEmpty()) {
            return null;
        }
        initCacheIfNeeded(level);
        for (RecipeHolder<NuclearAcidCentrifugeRecipe> holder : recipes) {
            if (holder.value().test(item, first, second)) {
                return holder;
            }
        }
        return null;
    }
}
