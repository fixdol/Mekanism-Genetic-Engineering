package com.fxd927.mekanismgeneticengineering.api.recipes;

import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory.NuclearAcidCentrifugingBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.NuclearAcidCentrifugeRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.ItemBiChemicalRecipeInput;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Objects;
import mekanism.api.SerializationConstants;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import net.minecraft.core.TypedInstance;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * 核酸遠心分離: アイテム1つ + ケミカル2つ → DNA（ケミカル1つ）。
 * <p>
 * ケミカル2つの順番は問わない（1.21.1 版と同じ）。
 * 1.21.1 版の ItemChemicalChemicalToChemicalRecipe + BasicNuclearAcidCentrifugeRecipe を1つにまとめたもの。
 */
public class NuclearAcidCentrifugeRecipe extends MekanismRecipe<ItemBiChemicalRecipeInput, NuclearAcidCentrifugingBookCategory, NuclearAcidCentrifugingBookInfo> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient firstInput;
    private final ChemicalStackIngredient secondInput;
    private final ChemicalStackTemplate output;
    @Nullable
    private PlacementInfo placementInfo;

    public NuclearAcidCentrifugeRecipe(CommonInfo commonInfo, NuclearAcidCentrifugingBookInfo bookInfo, ItemStackIngredient itemInput,
          ChemicalStackIngredient firstInput, ChemicalStackIngredient secondInput, float experience, ChemicalStackTemplate output) {
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.firstInput = Objects.requireNonNull(firstInput, "First input cannot be null.");
        this.secondInput = Objects.requireNonNull(secondInput, "Second input cannot be null.");
        this.output = Objects.requireNonNull(output, "Output cannot be null.");
        super(commonInfo, bookInfo, experience);
    }

    public ItemStackIngredient getItemInput() {
        return itemInput;
    }

    public ChemicalStackIngredient getFirstInput() {
        return firstInput;
    }

    public ChemicalStackIngredient getSecondInput() {
        return secondInput;
    }

    public ChemicalStackTemplate getOutput() {
        return output;
    }

    /**
     * ケミカルの割り当てが「入れたまま」なら false、「入れ替え」（1つ目のタンクに2つ目の材料）なら true。合わなければ null。
     */
    @Nullable
    public Boolean findSwap(ItemStack item, ChemicalStack first, ChemicalStack second) {
        if (!itemInput.test(item)) {
            return null;
        } else if (firstInput.test(first) && secondInput.test(second)) {
            return false;
        } else if (firstInput.test(second) && secondInput.test(first)) {
            return true;
        }
        return null;
    }

    public boolean test(ItemStack item, ChemicalStack first, ChemicalStack second) {
        return findSwap(item, first, second) != null;
    }

    /** 量を無視して、ケミカルの種類だけ合っているか。 */
    public boolean containsChemicalType(TypedInstance<Chemical> stack) {
        return firstInput.testType(stack) || secondInput.testType(stack);
    }

    /** 量を無視して、アイテムの種類だけ合っているか。 */
    public boolean containsItemType(TypedInstance<Item> stack) {
        return itemInput.testType(stack);
    }

    @Override
    public boolean matches(ItemBiChemicalRecipeInput input, Level level) {
        return test(input.item(), input.first(), input.second());
    }

    @Override
    public PlacementInfo placementInfo() {
        if (this.placementInfo == null) {
            if (firstInput.hasNoMatchingInstances() || secondInput.hasNoMatchingInstances()) {
                this.placementInfo = PlacementInfo.NOT_PLACEABLE;
            } else {
                this.placementInfo = PlacementInfo.create(itemInput.ingredient().ingredient());
            }
        }
        return this.placementInfo;
    }

    @Override
    public void logMissingTags() {
        itemInput.logMissingTags();
        firstInput.logMissingTags();
        secondInput.logMissingTags();
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new NuclearAcidCentrifugeRecipeDisplay(
              itemInput.display(),
              firstInput.display(),
              secondInput.display(),
              new ChemicalStackSlotDisplay(output),
              MGERecipeTypes.machineDisplay("nuclear_acid_centrifuge"),
              experience()
        ));
    }

    @Override
    public RecipeType<NuclearAcidCentrifugeRecipe> getType() {
        return MGERecipeTypes.TYPE_NUCLEAR_ACID_CENTRIFUGE.value();
    }

    @Override
    public RecipeSerializer<NuclearAcidCentrifugeRecipe> getSerializer() {
        return MGERecipeSerializers.NUCLEAR_ACID_CENTRIFUGE.value();
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NuclearAcidCentrifugeRecipe other = (NuclearAcidCentrifugeRecipe) o;
        return itemInput.equals(other.itemInput) && firstInput.equals(other.firstInput) && secondInput.equals(other.secondInput) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemInput, firstInput, secondInput, output);
    }

    public static final MapCodec<NuclearAcidCentrifugeRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
          CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
          NuclearAcidCentrifugingBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
          ItemStackIngredient.CODEC.fieldOf(SerializationConstants.ITEM_INPUT).forGetter(NuclearAcidCentrifugeRecipe::getItemInput),
          ChemicalStackIngredient.CODEC.fieldOf("first_input").forGetter(NuclearAcidCentrifugeRecipe::getFirstInput),
          ChemicalStackIngredient.CODEC.fieldOf("second_input").forGetter(NuclearAcidCentrifugeRecipe::getSecondInput),
          ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
          ChemicalStackTemplate.MAP_CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(NuclearAcidCentrifugeRecipe::getOutput)
    ).apply(instance, NuclearAcidCentrifugeRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, NuclearAcidCentrifugeRecipe> STREAM_CODEC = StreamCodec.composite(
          CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
          NuclearAcidCentrifugingBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
          ItemStackIngredient.STREAM_CODEC, NuclearAcidCentrifugeRecipe::getItemInput,
          ChemicalStackIngredient.STREAM_CODEC, NuclearAcidCentrifugeRecipe::getFirstInput,
          ChemicalStackIngredient.STREAM_CODEC, NuclearAcidCentrifugeRecipe::getSecondInput,
          ByteBufCodecs.FLOAT, MekanismRecipe::experience,
          ChemicalStackTemplate.STREAM_CODEC, NuclearAcidCentrifugeRecipe::getOutput,
          NuclearAcidCentrifugeRecipe::new
    );
}
