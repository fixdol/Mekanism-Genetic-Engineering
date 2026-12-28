package com.fxd927.mekanismgeneticengineering.common.tile.machine;

import com.fxd927.mekanismgeneticengineering.api.recipes.GeneAnalysisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.GeneAnalysisBookCategory.GeneAnalysisBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.outputs.MGEOutputHelper;
import com.fxd927.mekanismgeneticengineering.client.recipe_viewer.MGERecipeViewerRecipeType;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import java.util.List;
import mekanism.api.IContentsListener;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.cache.OneInputCachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.container.IContainerHolder;
import mekanism.common.capabilities.holder.container.MekContainerHelper;
import mekanism.common.capabilities.holder.single.ISingleContainerHolder;
import mekanism.common.capabilities.holder.single.SingleConfigHolder;
import mekanism.common.integration.computer.ComputerConstants;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerChemicalTankWrapper;
import mekanism.common.integration.computer.SpecialComputerMethodWrapper.ComputerIInventorySlotWrapper;
import mekanism.common.integration.computer.annotation.ComputerMethod;
import mekanism.common.integration.computer.annotation.WrappingComputerMethod;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.slot.ChemicalInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.recipe.lookup.ISingleRecipeLookupHandler.ChemicalRecipeLookupHandler;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidInstance;
import org.jetbrains.annotations.UnknownNullability;
import org.jspecify.annotations.Nullable;

/**
 * 遺伝子解析機: DNA → 遺伝子3つ。
 */
public class TileEntityGeneAnalyzer extends TileEntityProgressMachine<GeneAnalysisRecipe> implements ChemicalRecipeLookupHandler<GeneAnalysisRecipe> {

    private static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
          RecipeError.NOT_ENOUGH_ENERGY,
          RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
          RecipeError.NOT_ENOUGH_INPUT,
          RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
          RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT
    );

    public static final long MAX_CHEMICAL = 10L * FluidInstance.BUCKET_VOLUME;
    public static final int BASE_TICKS_REQUIRED = SharedConstants.TICKS_PER_SECOND;

    @UnknownNullability//Initialized via getInitialChemicalTanks
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getInput", "getInputCapacity", "getInputNeeded",
                                                                                        "getInputFilledPercentage"}, docPlaceholder = "input tank")
    public IChemicalTank inputTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getFirstOutput", "getFirstOutputCapacity", "getFirstOutputNeeded",
                                                                                        "getFirstOutputFilledPercentage"}, docPlaceholder = "first output tank")
    public IChemicalTank firstOutputTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getSecondOutput", "getSecondOutputCapacity", "getSecondOutputNeeded",
                                                                                        "getSecondOutputFilledPercentage"}, docPlaceholder = "second output tank")
    public IChemicalTank secondOutputTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getThirdOutput", "getThirdOutputCapacity", "getThirdOutputNeeded",
                                                                                        "getThirdOutputFilledPercentage"}, docPlaceholder = "third output tank")
    public IChemicalTank thirdOutputTank;

    private final IInputHandler<Chemical, ChemicalStack> inputHandler;
    private final IOutputHandler<GeneAnalysisRecipe.Output> outputHandler;
    private final RecipeContainers recipeContainers;

    @UnknownNullability//Initialized via getInitialEnergyContainer
    private MachineEnergyContainer<TileEntityGeneAnalyzer> energyContainer;
    @UnknownNullability//Initialized via getInitialInventory
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getInputItem", docPlaceholder = "input slot")
    ChemicalInventorySlot inputSlot;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getEnergyItem", docPlaceholder = "energy slot")
    EnergyInventorySlot energySlot;

    public TileEntityGeneAnalyzer(BlockPos pos, BlockState state) {
        super(MGEBlocks.GENE_ANALYZER, pos, state, TRACKED_ERROR_TYPES, BASE_TICKS_REQUIRED);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        if (itemConfig != null) {
            itemConfig.addSlotInfo(DataType.INPUT, new InventorySlotInfo(true, true, inputSlot));
            itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, energySlot));
        }
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        if (chemicalConfig != null) {
            chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, inputTank));
            chemicalConfig.addSlotInfo(DataType.OUTPUT_1, new ChemicalSlotInfo(false, true, firstOutputTank));
            chemicalConfig.addSlotInfo(DataType.OUTPUT_2, new ChemicalSlotInfo(false, true, secondOutputTank));
            chemicalConfig.addSlotInfo(DataType.OUTPUT, new ChemicalSlotInfo(false, true, thirdOutputTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT, new ChemicalSlotInfo(true, true, inputTank, firstOutputTank, secondOutputTank, thirdOutputTank));
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);

        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM, TransmissionType.CHEMICAL)
              .setCanChemicalTankEject((_, tank) -> tank != inputTank);

        inputHandler = InputHelper.getInputHandler(inputTank, RecipeError.NOT_ENOUGH_INPUT);
        outputHandler = MGEOutputHelper.getOutputHandler(firstOutputTank, secondOutputTank, thirdOutputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        recipeContainers = new RecipeContainers(inputTank, List.of(firstOutputTank, secondOutputTank, thirdOutputTank));
    }

    @Override
    protected boolean hasItemOutput() {
        return false;
    }

    @Override
    public IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener, IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(inputTank = BasicChemicalTank.input(MAX_CHEMICAL, this::containsRecipe, recipeCacheListener));
        builder.addContainer(firstOutputTank = BasicChemicalTank.output(MAX_CHEMICAL, recipeCacheUnpauseListener));
        builder.addContainer(secondOutputTank = BasicChemicalTank.output(MAX_CHEMICAL, recipeCacheUnpauseListener));
        builder.addContainer(thirdOutputTank = BasicChemicalTank.output(MAX_CHEMICAL, recipeCacheUnpauseListener));
        return builder.build();
    }

    @Override
    protected ISingleContainerHolder<IEnergyContainer> getInitialEnergyContainer(IContentsListener listener, IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        energyContainer = MachineEnergyContainer.input(this, recipeCacheUnpauseListener);
        return SingleConfigHolder.energy(energyContainer, this);
    }

    @Override
    protected IContainerHolder<IInventorySlot> getInitialInventory(IContentsListener listener, IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IInventorySlot> builder = MekContainerHelper.forSideWithItemConfig(this);
        builder.addContainer(inputSlot = ChemicalInventorySlot.fill(inputTank, listener, 8, 65, Slot.Section.INPUT))
              .tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE, getWarningCheck(RecipeError.NOT_ENOUGH_INPUT)));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 153, 7));
        inputSlot.setSlotOverlay(SlotOverlay.MINUS);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        energySlot.fillContainerOrConvert(null);
        inputSlot.fillTankFromSlot(null);
        recipeCacheLookupMonitor.updateAndProcess(level);
        return sendUpdatePacket;
    }

    @Override
    public IMekanismRecipeTypeProvider<SingleChemicalRecipeInput, GeneAnalysisBookCategory, GeneAnalysisBookInfo, GeneAnalysisRecipe, SingleChemical<GeneAnalysisRecipe>> getRecipeType() {
        return MGERecipeType.GENE_ANALYSIS;
    }

    @Override
    public IRecipeViewerRecipeType<GeneAnalysisRecipe> recipeViewerType() {
        return MGERecipeViewerRecipeType.GENE_ANALYSIS;
    }

    @Nullable
    @Override
    public RecipeHolder<GeneAnalysisRecipe> getRecipe(int cacheIndex) {
        return findFirstRecipe(inputHandler);
    }

    @Override
    public CachedRecipe<GeneAnalysisRecipe> createNewCachedRecipe(GeneAnalysisRecipe recipe, int cacheIndex, ContextMap recipeContext) {
        return setCommonSettings(new OneInputCachedRecipe<>(recipe, recheckAllRecipeErrors, inputHandler, outputHandler));
    }

    @Override
    public RecipeContainers getRecipeContainers(int cacheIndex) {
        return recipeContainers;
    }

    @Override
    public MachineEnergyContainer<TileEntityGeneAnalyzer> energyContainer() {
        return energyContainer;
    }

    //Methods relating to IComputerTile
    @ComputerMethod(methodDescription = ComputerConstants.DESCRIPTION_GET_ENERGY_USAGE)
    long getEnergyUsage() {
        return getActive() ? energyContainer.getEnergyPerTick() : 0L;
    }
    //End methods IComputerTile
}
