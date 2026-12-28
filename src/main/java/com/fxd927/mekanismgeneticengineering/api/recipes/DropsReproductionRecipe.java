package com.fxd927.mekanismgeneticengineering.api.recipes;

import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.DropsReproductionBookCategory.DropsReproductionBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.DropsReproductionRecipeDisplay;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mekanism.api.SerializationConstants;
import mekanism.api.chemical.Chemical;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.SingleInputRecipe.ChemicalInputRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.display.slot.ChanceSlotDisplay;
import net.minecraft.core.TypedInstance;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

/**
 * ドロップ生成: DNA（ケミカル）→ アイテム。1つ目は必ず出て、2つ目と3つ目は確率で出る。
 * <p>
 * 1.21.1 版の DropsReproductionRecipe + BasicDropsProductionRecipe を1つにまとめたもの。
 * 確率の扱いは Mekanism 10.8 の精密製材機（BasicSawmillRecipe）と同じ。
 */
public class DropsReproductionRecipe extends ChemicalInputRecipe<DropsReproductionRecipe.ChanceOutput, DropsReproductionBookCategory, DropsReproductionBookInfo> {

    private static final RandomSource RANDOM = RandomSource.create();

    private final ChemicalStackIngredient input;
    private final ItemStackTemplate firstOutput;
    @Nullable
    private final ItemStackTemplate secondOutput;
    @Nullable
    private final ItemStackTemplate thirdOutput;
    private final double secondChance;
    private final double thirdChance;

    public DropsReproductionRecipe(CommonInfo commonInfo, DropsReproductionBookInfo bookInfo, ChemicalStackIngredient input, float experience,
          ItemStackTemplate firstOutput, @Nullable ItemStackTemplate secondOutput, double secondChance, @Nullable ItemStackTemplate thirdOutput, double thirdChance) {
        this.input = Objects.requireNonNull(input, "Input cannot be null.");
        this.firstOutput = Objects.requireNonNull(firstOutput, "First output cannot be null.");
        checkChance(secondOutput, secondChance, "Second");
        checkChance(thirdOutput, thirdChance, "Third");
        this.secondOutput = secondOutput;
        this.secondChance = secondChance;
        this.thirdOutput = thirdOutput;
        this.thirdChance = thirdChance;
        super(commonInfo, bookInfo, experience);
    }

    private static void checkChance(@Nullable ItemStackTemplate output, double chance, String name) {
        if (chance < 0 || chance > 1) {
            throw new IllegalArgumentException(name + " output chance must be at least zero and at most one.");
        } else if (output == null && chance != 0) {
            throw new IllegalArgumentException("If there is no " + name.toLowerCase() + " output, its chance should be zero.");
        } else if (output != null && chance == 0) {
            throw new IllegalArgumentException(name + " output must have a chance greater than zero.");
        }
    }

    @Override
    public ChemicalStackIngredient getInput() {
        return input;
    }

    @Override
    @Contract("_ -> new")
    public ChanceOutput getOutput(TypedInstance<Chemical> input) {
        return new ChanceOutput();
    }

    @Override
    public List<ChanceOutput> getOutputDefinition(ContextMap contextMap) {
        return Collections.singletonList(new ChanceOutput());
    }

    public ItemStackTemplate getFirstOutput() {
        return firstOutput;
    }

    @Nullable
    public ItemStackTemplate getSecondOutput() {
        return secondOutput;
    }

    @Nullable
    public ItemStackTemplate getThirdOutput() {
        return thirdOutput;
    }

    public double getSecondChance() {
        return secondChance;
    }

    public double getThirdChance() {
        return thirdChance;
    }

    @Override
    public SlotDisplay getOutputDisplay() {
        List<SlotDisplay> displays = new ArrayList<>(3);
        displays.add(new SlotDisplay.ItemStackSlotDisplay(firstOutput));
        displays.add(chanceDisplay(secondOutput, secondChance));
        displays.add(chanceDisplay(thirdOutput, thirdChance));
        return new SlotDisplay.Composite(displays);
    }

    private static SlotDisplay chanceDisplay(@Nullable ItemStackTemplate output, double chance) {
        if (output == null) {
            return SlotDisplay.Empty.INSTANCE;
        }
        SlotDisplay display = new SlotDisplay.ItemStackSlotDisplay(output);
        return chance >= 1 ? display : ChanceSlotDisplay.create(display, chance);
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new DropsReproductionRecipeDisplay(input.display(), getOutputDisplay(), MGERecipeTypes.machineDisplay("drops_reproducer"), experience()));
    }

    @Override
    public RecipeType<DropsReproductionRecipe> getType() {
        return MGERecipeTypes.TYPE_DROPS_REPRODUCTION.value();
    }

    @Override
    public RecipeSerializer<DropsReproductionRecipe> getSerializer() {
        return MGERecipeSerializers.DROPS_REPRODUCTION.value();
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DropsReproductionRecipe other = (DropsReproductionRecipe) o;
        return secondChance == other.secondChance && thirdChance == other.thirdChance && input.equals(other.input) && firstOutput.equals(other.firstOutput) &&
               Objects.equals(secondOutput, other.secondOutput) && Objects.equals(thirdOutput, other.thirdOutput);
    }

    @Override
    public int hashCode() {
        return Objects.hash(input, firstOutput, secondOutput, thirdOutput, secondChance, thirdChance);
    }

    /**
     * 確率つきの出力。2つ目と3つ目は処理1回ごとに抽選する。
     */
    public class ChanceOutput {

        public ItemStackTemplate getFirstOutput() {
            return firstOutput;
        }

        /** 空き容量の計算用。確率を無視した最大の出力。 */
        @Nullable
        public ItemStackTemplate getMaxSecondOutput() {
            return secondOutput;
        }

        @Nullable
        public ItemStackTemplate getMaxThirdOutput() {
            return thirdOutput;
        }

        @Nullable
        public ItemStackTemplate nextSecondOutput() {
            return roll(secondOutput, secondChance);
        }

        @Nullable
        public ItemStackTemplate nextThirdOutput() {
            return roll(thirdOutput, thirdChance);
        }

        @Nullable
        private static ItemStackTemplate roll(@Nullable ItemStackTemplate output, double chance) {
            if (output != null && chance > 0 && (chance >= 1 || RANDOM.nextDouble() <= chance)) {
                return output;
            }
            return null;
        }
    }

    private static final Codec<Double> CHANCE_CODEC = Codec.DOUBLE.validate(d -> d > 0 && d <= 1 ? DataResult.success(d)
                                                                                                 : DataResult.error(() -> "Expected chance to be greater than zero, and less than or equal to one. Found " + d));

    public static final MapCodec<DropsReproductionRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
          CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
          DropsReproductionBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
          ChemicalStackIngredient.CODEC.fieldOf(SerializationConstants.INPUT).forGetter(DropsReproductionRecipe::getInput),
          ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
          ItemStackTemplate.CODEC.fieldOf("first_output").forGetter(DropsReproductionRecipe::getFirstOutput),
          ItemStackTemplate.CODEC.optionalFieldOf("second_output").forGetter(r -> Optional.ofNullable(r.secondOutput)),
          CHANCE_CODEC.optionalFieldOf("second_chance").forGetter(r -> r.secondChance == 0 ? Optional.empty() : Optional.of(r.secondChance)),
          ItemStackTemplate.CODEC.optionalFieldOf("third_output").forGetter(r -> Optional.ofNullable(r.thirdOutput)),
          CHANCE_CODEC.optionalFieldOf("third_chance").forGetter(r -> r.thirdChance == 0 ? Optional.empty() : Optional.of(r.thirdChance))
    ).apply(instance, (commonInfo, bookInfo, input, experience, first, second, secondChance, third, thirdChance) ->
          //確率を書き忘れた出力は「必ず出る」扱いにする
          new DropsReproductionRecipe(commonInfo, bookInfo, input, experience, first,
                second.orElse(null), second.isPresent() ? secondChance.orElse(1D) : 0,
                third.orElse(null), third.isPresent() ? thirdChance.orElse(1D) : 0)));

    public static final StreamCodec<RegistryFriendlyByteBuf, DropsReproductionRecipe> STREAM_CODEC = StreamCodec.composite(
          CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
          DropsReproductionBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
          ChemicalStackIngredient.STREAM_CODEC, DropsReproductionRecipe::getInput,
          ByteBufCodecs.FLOAT, MekanismRecipe::experience,
          ItemStackTemplate.STREAM_CODEC, DropsReproductionRecipe::getFirstOutput,
          ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC), r -> Optional.ofNullable(r.secondOutput),
          ByteBufCodecs.DOUBLE, DropsReproductionRecipe::getSecondChance,
          ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC), r -> Optional.ofNullable(r.thirdOutput),
          ByteBufCodecs.DOUBLE, DropsReproductionRecipe::getThirdChance,
          (commonInfo, bookInfo, input, experience, first, second, secondChance, third, thirdChance) ->
                new DropsReproductionRecipe(commonInfo, bookInfo, input, experience, first, second.orElse(null), secondChance, third.orElse(null), thirdChance)
    );
}
