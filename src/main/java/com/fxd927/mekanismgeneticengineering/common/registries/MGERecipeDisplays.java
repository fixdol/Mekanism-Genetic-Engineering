package com.fxd927.mekanismgeneticengineering.common.registries;

import com.fxd927.mekanismgeneticengineering.api.recipes.MGERecipeTypes;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.DropsReproductionRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.GeneAnalysisRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.NuclearAcidCentrifugeRecipeDisplay;
import com.fxd927.mekanismgeneticengineering.api.recipes.display.StructuralRestorationSynthesisRecipeDisplay;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import mekanism.api.recipes.display.recipe.MekanismRecipeDisplay;
import mekanism.common.registration.impl.RecipeDisplayDeferredRegister;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * レシピ本・JEI 用の「レシピの見せ方」の登録（10.8 で必須になった）。
 */
public class MGERecipeDisplays {

    private MGERecipeDisplays() {
    }

    public static final RecipeDisplayDeferredRegister RECIPE_DISPLAY_TYPE = new RecipeDisplayDeferredRegister(MGERecipeTypes.MODID);

    public static final DeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<GeneAnalysisRecipeDisplay>> GENE_ANALYSIS =
          RECIPE_DISPLAY_TYPE.registerOneInput(MGERecipeTypes.NAME_GENE_ANALYSIS, GeneAnalysisRecipeDisplay::new);

    public static final DeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<DropsReproductionRecipeDisplay>> DROPS_REPRODUCTION =
          RECIPE_DISPLAY_TYPE.registerOneInput(MGERecipeTypes.NAME_DROPS_REPRODUCTION, DropsReproductionRecipeDisplay::new);

    public static final DeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<StructuralRestorationSynthesisRecipeDisplay>> STRUCTURAL_RESTORATION_SYNTHESIS =
          RECIPE_DISPLAY_TYPE.register(MGERecipeTypes.NAME_STRUCTURAL_RESTORATION_SYNTHESIS, () -> RecordCodecBuilder.mapCodec(i -> i.group(
                SlotDisplay.CODEC.fieldOf("first_ingredient").forGetter(StructuralRestorationSynthesisRecipeDisplay::firstIngredient),
                SlotDisplay.CODEC.fieldOf("second_ingredient").forGetter(StructuralRestorationSynthesisRecipeDisplay::secondIngredient),
                SlotDisplay.CODEC.fieldOf("third_ingredient").forGetter(StructuralRestorationSynthesisRecipeDisplay::thirdIngredient),
                SlotDisplay.CODEC.fieldOf("result").forGetter(RecipeDisplay::result),
                SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(RecipeDisplay::craftingStation),
                ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("experience", 0F).forGetter(MekanismRecipeDisplay::experience)
          ).apply(i, StructuralRestorationSynthesisRecipeDisplay::new)), () -> StreamCodec.composite(
                SlotDisplay.STREAM_CODEC, StructuralRestorationSynthesisRecipeDisplay::firstIngredient,
                SlotDisplay.STREAM_CODEC, StructuralRestorationSynthesisRecipeDisplay::secondIngredient,
                SlotDisplay.STREAM_CODEC, StructuralRestorationSynthesisRecipeDisplay::thirdIngredient,
                SlotDisplay.STREAM_CODEC, RecipeDisplay::result,
                SlotDisplay.STREAM_CODEC, RecipeDisplay::craftingStation,
                ByteBufCodecs.FLOAT, MekanismRecipeDisplay::experience,
                StructuralRestorationSynthesisRecipeDisplay::new
          ));

    public static final DeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<NuclearAcidCentrifugeRecipeDisplay>> NUCLEAR_ACID_CENTRIFUGE =
          RECIPE_DISPLAY_TYPE.register(MGERecipeTypes.NAME_NUCLEAR_ACID_CENTRIFUGE, () -> RecordCodecBuilder.mapCodec(i -> i.group(
                SlotDisplay.CODEC.fieldOf("item_ingredient").forGetter(NuclearAcidCentrifugeRecipeDisplay::itemIngredient),
                SlotDisplay.CODEC.fieldOf("first_chemical_ingredient").forGetter(NuclearAcidCentrifugeRecipeDisplay::firstChemicalIngredient),
                SlotDisplay.CODEC.fieldOf("second_chemical_ingredient").forGetter(NuclearAcidCentrifugeRecipeDisplay::secondChemicalIngredient),
                SlotDisplay.CODEC.fieldOf("result").forGetter(RecipeDisplay::result),
                SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(RecipeDisplay::craftingStation),
                ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("experience", 0F).forGetter(MekanismRecipeDisplay::experience)
          ).apply(i, NuclearAcidCentrifugeRecipeDisplay::new)), () -> StreamCodec.composite(
                SlotDisplay.STREAM_CODEC, NuclearAcidCentrifugeRecipeDisplay::itemIngredient,
                SlotDisplay.STREAM_CODEC, NuclearAcidCentrifugeRecipeDisplay::firstChemicalIngredient,
                SlotDisplay.STREAM_CODEC, NuclearAcidCentrifugeRecipeDisplay::secondChemicalIngredient,
                SlotDisplay.STREAM_CODEC, RecipeDisplay::result,
                SlotDisplay.STREAM_CODEC, RecipeDisplay::craftingStation,
                ByteBufCodecs.FLOAT, MekanismRecipeDisplay::experience,
                NuclearAcidCentrifugeRecipeDisplay::new
          ));
}
