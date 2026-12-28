package com.fxd927.mekanismgeneticengineering.api.recipes;

import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory.GeneAnalysisBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.GeneAnalysisRecipeDisplay;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mekanism.api.SerializationConstants;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.SingleInputRecipe.ChemicalInputRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import net.minecraft.core.TypedInstance;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

/**
 * 遺伝子解析: DNA（ケミカル1つ）→ 遺伝子（ケミカル最大3つ）。
 * <p>
 * 1.21.1 版の ChemicalToTripleChemicalRecipe + BasicGeneAnalysisRecipe を1つにまとめたもの。
 */
public class GeneAnalysisRecipe extends ChemicalInputRecipe<GeneAnalysisRecipe.Output, GeneAnalysisBookCategory, GeneAnalysisBookInfo> {

    private final ChemicalStackIngredient input;
    private final ChemicalStackTemplate firstOutput;
    @Nullable
    private final ChemicalStackTemplate secondOutput;
    @Nullable
    private final ChemicalStackTemplate thirdOutput;
    private final Output output;

    public GeneAnalysisRecipe(CommonInfo commonInfo, GeneAnalysisBookInfo bookInfo, ChemicalStackIngredient input, float experience, ChemicalStackTemplate firstOutput,
          @Nullable ChemicalStackTemplate secondOutput, @Nullable ChemicalStackTemplate thirdOutput) {
        this.input = Objects.requireNonNull(input, "Input cannot be null.");
        this.firstOutput = Objects.requireNonNull(firstOutput, "First output cannot be null.");
        this.secondOutput = secondOutput;
        this.thirdOutput = thirdOutput;
        this.output = new Output(firstOutput, secondOutput, thirdOutput);
        super(commonInfo, bookInfo, experience);
    }

    @Override
    public ChemicalStackIngredient getInput() {
        return input;
    }

    @Override
    @Contract(pure = true)
    public Output getOutput(TypedInstance<Chemical> input) {
        return output;
    }

    @Override
    public List<Output> getOutputDefinition(ContextMap contextMap) {
        return Collections.singletonList(output);
    }

    public ChemicalStackTemplate getFirstOutput() {
        return firstOutput;
    }

    @Nullable
    public ChemicalStackTemplate getSecondOutput() {
        return secondOutput;
    }

    @Nullable
    public ChemicalStackTemplate getThirdOutput() {
        return thirdOutput;
    }

    @Override
    public SlotDisplay getOutputDisplay() {
        List<SlotDisplay> displays = new ArrayList<>(3);
        displays.add(new ChemicalStackSlotDisplay(firstOutput));
        displays.add(secondOutput == null ? SlotDisplay.Empty.INSTANCE : new ChemicalStackSlotDisplay(secondOutput));
        displays.add(thirdOutput == null ? SlotDisplay.Empty.INSTANCE : new ChemicalStackSlotDisplay(thirdOutput));
        return new SlotDisplay.Composite(displays);
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of(new GeneAnalysisRecipeDisplay(input.display(), getOutputDisplay(), MGERecipeTypes.machineDisplay("gene_analyzer"), experience()));
    }

    @Override
    public RecipeType<GeneAnalysisRecipe> getType() {
        return MGERecipeTypes.TYPE_GENE_ANALYSIS.value();
    }

    @Override
    public RecipeSerializer<GeneAnalysisRecipe> getSerializer() {
        return MGERecipeSerializers.GENE_ANALYSIS.value();
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GeneAnalysisRecipe other = (GeneAnalysisRecipe) o;
        return input.equals(other.input) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        return 31 * input.hashCode() + output.hashCode();
    }

    /**
     * 1回の処理で出てくる遺伝子。2つ目と3つ目は無いこともある。
     */
    public record Output(ChemicalStackTemplate first, @Nullable ChemicalStackTemplate second, @Nullable ChemicalStackTemplate third) {
    }

    public static final MapCodec<GeneAnalysisRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
          CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
          GeneAnalysisBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
          ChemicalStackIngredient.CODEC.fieldOf(SerializationConstants.INPUT).forGetter(GeneAnalysisRecipe::getInput),
          ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
          ChemicalStackTemplate.MAP_CODEC.codec().fieldOf("first_output").forGetter(GeneAnalysisRecipe::getFirstOutput),
          ChemicalStackTemplate.MAP_CODEC.codec().optionalFieldOf("second_output").forGetter(r -> Optional.ofNullable(r.secondOutput)),
          ChemicalStackTemplate.MAP_CODEC.codec().optionalFieldOf("third_output").forGetter(r -> Optional.ofNullable(r.thirdOutput))
    ).apply(instance, (commonInfo, bookInfo, input, experience, first, second, third) ->
          new GeneAnalysisRecipe(commonInfo, bookInfo, input, experience, first, second.orElse(null), third.orElse(null))));

    public static final StreamCodec<RegistryFriendlyByteBuf, GeneAnalysisRecipe> STREAM_CODEC = StreamCodec.composite(
          CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
          GeneAnalysisBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
          ChemicalStackIngredient.STREAM_CODEC, GeneAnalysisRecipe::getInput,
          ByteBufCodecs.FLOAT, MekanismRecipe::experience,
          ChemicalStackTemplate.STREAM_CODEC, GeneAnalysisRecipe::getFirstOutput,
          ByteBufCodecs.optional(ChemicalStackTemplate.STREAM_CODEC), r -> Optional.ofNullable(r.secondOutput),
          ByteBufCodecs.optional(ChemicalStackTemplate.STREAM_CODEC), r -> Optional.ofNullable(r.thirdOutput),
          (commonInfo, bookInfo, input, experience, first, second, third) ->
                new GeneAnalysisRecipe(commonInfo, bookInfo, input, experience, first, second.orElse(null), third.orElse(null))
    );
}
