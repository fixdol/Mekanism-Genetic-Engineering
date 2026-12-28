package com.fxd927.mekanismgeneticengineering.api.recipes;

import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory.StructuralRestorationBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.StructuralRestorationSynthesisRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.TriChemicalRecipeInput;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mekanism.api.SerializationConstants;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import net.minecraft.core.TypedInstance;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * 構造修復合成: 遺伝子（ケミカル2〜3つ）→ DNA（ケミカル1つ）。
 * <p>
 * 入れる順番は問わない（1.21.1 版と同じ）。3つ目が無いレシピは、1つ目と2つ目のタンクだけを見る。
 * 1.21.1 版の TriChemicalToChemicalRecipe + BasicStructuralRestorationSynthesisRecipe を1つにまとめたもの。
 */
public class StructuralRestorationSynthesisRecipe extends MekanismRecipe<TriChemicalRecipeInput, StructuralRestorationBookCategory, StructuralRestorationBookInfo> {

    private static final PlacementInfo IS_PLACEABLE_2 = PlacementInfo.createFromOptionals(List.of(Optional.empty(), Optional.empty()));
    private static final PlacementInfo IS_PLACEABLE_3 = PlacementInfo.createFromOptionals(List.of(Optional.empty(), Optional.empty(), Optional.empty()));
    /** 3つの材料をどのタンクに割り当てるかの全パターン（材料の番号 → タンクの番号）。 */
    private static final int[][] PERMUTATIONS_3 = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 0, 1}, {2, 1, 0}};
    private static final int[][] PERMUTATIONS_2 = {{0, 1}, {1, 0}};

    private final ChemicalStackIngredient firstInput;
    private final ChemicalStackIngredient secondInput;
    @Nullable
    private final ChemicalStackIngredient thirdInput;
    private final ChemicalStackTemplate output;
    @Nullable
    private PlacementInfo placementInfo;

    public StructuralRestorationSynthesisRecipe(CommonInfo commonInfo, StructuralRestorationBookInfo bookInfo, ChemicalStackIngredient firstInput,
          ChemicalStackIngredient secondInput, @Nullable ChemicalStackIngredient thirdInput, float experience, ChemicalStackTemplate output) {
        this.firstInput = Objects.requireNonNull(firstInput, "First input cannot be null.");
        this.secondInput = Objects.requireNonNull(secondInput, "Second input cannot be null.");
        this.thirdInput = thirdInput;
        this.output = Objects.requireNonNull(output, "Output cannot be null.");
        super(commonInfo, bookInfo, experience);
    }

    public ChemicalStackIngredient getFirstInput() {
        return firstInput;
    }

    public ChemicalStackIngredient getSecondInput() {
        return secondInput;
    }

    @Nullable
    public ChemicalStackIngredient getThirdInput() {
        return thirdInput;
    }

    public boolean hasThirdInput() {
        return thirdInput != null;
    }

    /** 材料を番号で取り出す（0〜2）。 */
    @Nullable
    public ChemicalStackIngredient getInput(int index) {
        return switch (index) {
            case 0 -> firstInput;
            case 1 -> secondInput;
            case 2 -> thirdInput;
            default -> null;
        };
    }

    public ChemicalStackTemplate getOutput() {
        return output;
    }

    /**
     * タンクの中身に合う「材料 → タンク」の割り当てを探す。
     *
     * @return 材料 i を入れるタンクの番号が result[i] に入った配列。合わなければ null。
     */
    public int @Nullable [] findAssignment(ChemicalStack first, ChemicalStack second, ChemicalStack third) {
        ChemicalStack[] tanks = {first, second, third};
        int[][] permutations = thirdInput == null ? PERMUTATIONS_2 : PERMUTATIONS_3;
        int inputs = thirdInput == null ? 2 : 3;
        for (int[] permutation : permutations) {
            boolean matches = true;
            for (int i = 0; i < inputs && matches; i++) {
                matches = Objects.requireNonNull(getInput(i)).test(tanks[permutation[i]]);
            }
            if (matches) {
                return permutation;
            }
        }
        return null;
    }

    /** 量を無視して、種類だけ合っているか（タンクに入れてよいかの判定用）。 */
    public boolean containsType(TypedInstance<Chemical> stack) {
        return firstInput.testType(stack) || secondInput.testType(stack) || (thirdInput != null && thirdInput.testType(stack));
    }

    public boolean test(ChemicalStack first, ChemicalStack second, ChemicalStack third) {
        return findAssignment(first, second, third) != null;
    }

    @Override
    public boolean matches(TriChemicalRecipeInput input, Level level) {
        return test(input.first(), input.second(), input.third());
    }

    @Override
    public PlacementInfo placementInfo() {
        if (this.placementInfo == null) {
            if (firstInput.hasNoMatchingInstances() || secondInput.hasNoMatchingInstances() || (thirdInput != null && thirdInput.hasNoMatchingInstances())) {
                this.placementInfo = PlacementInfo.NOT_PLACEABLE;
            } else {
                this.placementInfo = thirdInput == null ? IS_PLACEABLE_2 : IS_PLACEABLE_3;
            }
        }
        return this.placementInfo;
    }

    @Override
    public void logMissingTags() {
        firstInput.logMissingTags();
        secondInput.logMissingTags();
        if (thirdInput != null) {
            thirdInput.logMissingTags();
        }
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new StructuralRestorationSynthesisRecipeDisplay(
              firstInput.display(),
              secondInput.display(),
              thirdInput == null ? SlotDisplay.Empty.INSTANCE : thirdInput.display(),
              new ChemicalStackSlotDisplay(output),
              MGERecipeTypes.machineDisplay("structural_restoration_synthesis_machine"),
              experience()
        ));
    }

    @Override
    public RecipeType<StructuralRestorationSynthesisRecipe> getType() {
        return MGERecipeTypes.TYPE_STRUCTURAL_RESTORATION_SYNTHESIS.value();
    }

    @Override
    public RecipeSerializer<StructuralRestorationSynthesisRecipe> getSerializer() {
        return MGERecipeSerializers.STRUCTURAL_RESTORATION_SYNTHESIS.value();
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StructuralRestorationSynthesisRecipe other = (StructuralRestorationSynthesisRecipe) o;
        return firstInput.equals(other.firstInput) && secondInput.equals(other.secondInput) && Objects.equals(thirdInput, other.thirdInput) &&
               output.equals(other.output);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstInput, secondInput, thirdInput, output);
    }

    public static final MapCodec<StructuralRestorationSynthesisRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
          CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
          StructuralRestorationBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
          ChemicalStackIngredient.CODEC.fieldOf("first_input").forGetter(StructuralRestorationSynthesisRecipe::getFirstInput),
          ChemicalStackIngredient.CODEC.fieldOf("second_input").forGetter(StructuralRestorationSynthesisRecipe::getSecondInput),
          ChemicalStackIngredient.CODEC.optionalFieldOf("third_input").forGetter(r -> Optional.ofNullable(r.thirdInput)),
          ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
          ChemicalStackTemplate.MAP_CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(StructuralRestorationSynthesisRecipe::getOutput)
    ).apply(instance, (commonInfo, bookInfo, first, second, third, experience, output) ->
          new StructuralRestorationSynthesisRecipe(commonInfo, bookInfo, first, second, third.orElse(null), experience, output)));

    public static final StreamCodec<RegistryFriendlyByteBuf, StructuralRestorationSynthesisRecipe> STREAM_CODEC = StreamCodec.composite(
          CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
          StructuralRestorationBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
          ChemicalStackIngredient.STREAM_CODEC, StructuralRestorationSynthesisRecipe::getFirstInput,
          ChemicalStackIngredient.STREAM_CODEC, StructuralRestorationSynthesisRecipe::getSecondInput,
          ByteBufCodecs.optional(ChemicalStackIngredient.STREAM_CODEC), r -> Optional.ofNullable(r.thirdInput),
          ByteBufCodecs.FLOAT, MekanismRecipe::experience,
          ChemicalStackTemplate.STREAM_CODEC, StructuralRestorationSynthesisRecipe::getOutput,
          (commonInfo, bookInfo, first, second, third, experience, output) ->
                new StructuralRestorationSynthesisRecipe(commonInfo, bookInfo, first, second, third.orElse(null), experience, output)
    );
}
