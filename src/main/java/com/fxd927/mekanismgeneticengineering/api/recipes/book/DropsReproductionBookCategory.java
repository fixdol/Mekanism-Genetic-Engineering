package com.fxd927.mekanismgeneticengineering.api.recipes.book;

import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;
import mekanism.api.recipes.book.MekanismBookCategory;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;

/**
 * Mekanism 10.8 のレシピ本（機械 GUI の左のレシピ一覧）用のカテゴリ。分類は1つ（misc）だけ。
 * Mekanism の CentrifugingBookCategory と同じ作り。
 */
public enum DropsReproductionBookCategory implements MekanismBookCategory {
    MISC("misc");

    public static final IntFunction<DropsReproductionBookCategory> BY_ID = ByIdMap.continuous(DropsReproductionBookCategory::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final Codec<DropsReproductionBookCategory> CODEC = StringRepresentable.fromEnum(DropsReproductionBookCategory::values);
    public static final StreamCodec<ByteBuf, DropsReproductionBookCategory> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, DropsReproductionBookCategory::ordinal);

    private final Holder<RecipeBookCategory> categoryHolder;
    private final Holder<Item> primaryIcon;
    private final String name;

    DropsReproductionBookCategory(String name) {
        this.name = name;
        this.primaryIcon = MekanismBookCategory.createItem(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MGERecipeTypes.MODID, "drops_reproducer")));
        this.categoryHolder = MekanismBookCategory.createHolder(MGERecipeTypes.NAME_DROPS_REPRODUCTION, this.name);
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    @Override
    public RecipeBookCategory toRecipeBookCategory() {
        return categoryHolder.value();
    }

    @Override
    public Object getPrimaryIcon(Provider holderLookup) {
        return new ItemStack(primaryIcon);
    }

    /**
     * レシピ本の情報（分類とグループ）。
     */
    public record DropsReproductionBookInfo(DropsReproductionBookCategory category, String group) implements Recipe.BookInfo<DropsReproductionBookCategory> {

        public static final MapCodec<DropsReproductionBookInfo> MAP_CODEC = Recipe.BookInfo.mapCodec(CODEC, MISC, DropsReproductionBookInfo::new);
        public static final StreamCodec<RegistryFriendlyByteBuf, DropsReproductionBookInfo> STREAM_CODEC = Recipe.BookInfo.streamCodec(DropsReproductionBookCategory.STREAM_CODEC, DropsReproductionBookInfo::new);
    }
}
