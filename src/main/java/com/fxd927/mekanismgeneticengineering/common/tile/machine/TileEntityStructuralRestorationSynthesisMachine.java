package com.fxd927.mekanismgeneticengineering.common.tile.machine;

import com.fxd927.mekanismgeneticengineering.api.recipes.StructuralRestorationSynthesisRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.StructuralRestorationBookCategory.StructuralRestorationBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.cache.StructuralRestorationCachedRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.TriChemicalRecipeInput;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.StructuralRestorationRecipeCache;
import com.fxd927.mekanismgeneticengineering.client.recipe_viewer.MGERecipeViewerRecipeType;
import com.fxd927.mekanismgeneticengineering.common.recipe.MGERecipeType;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import java.util.List;
import mekanism.api.IContentsListener;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.inventory.IInventorySlot;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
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
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.ChemicalSlotInfo;
import mekanism.common.tile.component.config.slot.InventorySlotInfo;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.SharedConstants;
import net.minecraft.core.TypedInstance;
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
 * 構造修復合成機: 遺伝子（2〜3つ）→ DNA。どのタンクに何を入れてもよい。
 */
public class TileEntityStructuralRestorationSynthesisMachine extends TileEntityProgressMachine<StructuralRestorationSynthesisRecipe> {

    private static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
          RecipeError.NOT_ENOUGH_ENERGY,
          RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
          RecipeError.NOT_ENOUGH_LEFT_INPUT,
          RecipeError.NOT_ENOUGH_RIGHT_INPUT,
          RecipeError.NOT_ENOUGH_INPUT,
          RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
          RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT
    );

    public static final long MAX_CHEMICAL = 10L * FluidInstance.BUCKET_VOLUME;
    public static final int BASE_TICKS_REQUIRED = SharedConstants.TICKS_PER_SECOND;

    @UnknownNullability//Initialized via getInitialChemicalTanks
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getLeftInput", "getLeftInputCapacity", "getLeftInputNeeded",
                                                                                        "getLeftInputFilledPercentage"}, docPlaceholder = "first input tank")
    public IChemicalTank firstTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getRightInput", "getRightInputCapacity", "getRightInputNeeded",
                                                                                        "getRightInputFilledPercentage"}, docPlaceholder = "second input tank")
    public IChemicalTank secondTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getThirdInput", "getThirdInputCapacity", "getThirdInputNeeded",
                                                                                        "getThirdInputFilledPercentage"}, docPlaceholder = "third input tank")
    public IChemicalTank thirdTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getOutput", "getOutputCapacity", "getOutputNeeded",
                                                                                        "getOutputFilledPercentage"}, docPlaceholder = "output tank")
    public IChemicalTank outputTank;

    private final IInputHandler<Chemical, ChemicalStack> firstInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> secondInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> thirdInputHandler;
    private final IOutputHandler<ChemicalStackTemplate> outputHandler;
    private final RecipeContainers recipeContainers;

    @UnknownNullability//Initialized via getInitialEnergyContainer
    private MachineEnergyContainer<TileEntityStructuralRestorationSynthesisMachine> energyContainer;
    @UnknownNullability//Initialized via getInitialInventory
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getOutputItem", docPlaceholder = "output item slot")
    ChemicalInventorySlot outputSlot;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getEnergyItem", docPlaceholder = "energy slot")
    EnergyInventorySlot energySlot;

    public TileEntityStructuralRestorationSynthesisMachine(BlockPos pos, BlockState state) {
        super(MGEBlocks.STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE, pos, state, TRACKED_ERROR_TYPES, BASE_TICKS_REQUIRED);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        if (itemConfig != null) {
            itemConfig.addSlotInfo(DataType.OUTPUT, new InventorySlotInfo(true, true, outputSlot));
            itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, energySlot));
        }
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        if (chemicalConfig != null) {
            chemicalConfig.addSlotInfo(DataType.INPUT_1, new ChemicalSlotInfo(true, false, firstTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_2, new ChemicalSlotInfo(true, false, secondTank));
            chemicalConfig.addSlotInfo(DataType.INPUT, new ChemicalSlotInfo(true, false, thirdTank));
            chemicalConfig.addSlotInfo(DataType.OUTPUT, new ChemicalSlotInfo(false, true, outputTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT, new ChemicalSlotInfo(true, true, firstTank, secondTank, thirdTank, outputTank));
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);

        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM, TransmissionType.CHEMICAL)
              .setCanChemicalTankEject((_, tank) -> tank == outputTank);

        firstInputHandler = InputHelper.getInputHandler(firstTank, RecipeError.NOT_ENOUGH_LEFT_INPUT);
        secondInputHandler = InputHelper.getInputHandler(secondTank, RecipeError.NOT_ENOUGH_RIGHT_INPUT);
        thirdInputHandler = InputHelper.getInputHandler(thirdTank, RecipeError.NOT_ENOUGH_INPUT);
        outputHandler = OutputHelper.getOutputHandler(outputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        recipeContainers = new RecipeContainers(List.of(firstTank, secondTank, thirdTank), outputTank);
    }

    @Override
    protected boolean hasItemOutput() {
        return false;
    }

    private StructuralRestorationRecipeCache cache() {
        return MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS.getInputCache();
    }

    /** このタンクに入れてよいか。他の2つのタンクの中身と一緒に使えるレシピがあるときだけ入れられる。 */
    private boolean canInsert(TypedInstance<Chemical> chemical, IChemicalTank other1, IChemicalTank other2) {
        return cache().containsInput(level, chemical, other1.resource(), other2.resource());
    }

    private boolean isValidInput(TypedInstance<Chemical> chemical) {
        return cache().containsInput(level, chemical);
    }

    @Override
    public IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener, IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(firstTank = BasicChemicalTank.input(MAX_CHEMICAL, (chemical, _) -> canInsert(chemical, secondTank, thirdTank), this::isValidInput, recipeCacheListener));
        builder.addContainer(secondTank = BasicChemicalTank.input(MAX_CHEMICAL, (chemical, _) -> canInsert(chemical, firstTank, thirdTank), this::isValidInput, recipeCacheListener));
        builder.addContainer(thirdTank = BasicChemicalTank.input(MAX_CHEMICAL, (chemical, _) -> canInsert(chemical, firstTank, secondTank), this::isValidInput, recipeCacheListener));
        builder.addContainer(outputTank = BasicChemicalTank.output(MAX_CHEMICAL, recipeCacheUnpauseListener));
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
        builder.addContainer(outputSlot = ChemicalInventorySlot.drain(outputTank, listener, 154, 56, Slot.Section.RESULT));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 154, 14));
        outputSlot.setSlotOverlay(SlotOverlay.PLUS);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        energySlot.fillContainerOrConvert(null);
        outputSlot.drainTankIntoSlot(null);
        recipeCacheLookupMonitor.updateAndProcess(level);
        return sendUpdatePacket;
    }

    @Override
    public IMekanismRecipeTypeProvider<TriChemicalRecipeInput, StructuralRestorationBookCategory, StructuralRestorationBookInfo, StructuralRestorationSynthesisRecipe, StructuralRestorationRecipeCache> getRecipeType() {
        return MGERecipeType.STRUCTURAL_RESTORATION_SYNTHESIS;
    }

    @Override
    public IRecipeViewerRecipeType<StructuralRestorationSynthesisRecipe> recipeViewerType() {
        return MGERecipeViewerRecipeType.STRUCTURAL_RESTORATION_SYNTHESIS;
    }

    @Nullable
    @Override
    public RecipeHolder<StructuralRestorationSynthesisRecipe> getRecipe(int cacheIndex) {
        return cache().findFirstRecipe(level, firstInputHandler.getInput(), secondInputHandler.getInput(), thirdInputHandler.getInput());
    }

    @Override
    public CachedRecipe<StructuralRestorationSynthesisRecipe> createNewCachedRecipe(StructuralRestorationSynthesisRecipe recipe, int cacheIndex, ContextMap recipeContext) {
        return setCommonSettings(new StructuralRestorationCachedRecipe(recipe, recheckAllRecipeErrors, firstInputHandler, secondInputHandler, thirdInputHandler, outputHandler));
    }

    @Override
    public RecipeContainers getRecipeContainers(int cacheIndex) {
        return recipeContainers;
    }

    @Override
    public MachineEnergyContainer<TileEntityStructuralRestorationSynthesisMachine> energyContainer() {
        return energyContainer;
    }

    //Methods relating to IComputerTile
    @ComputerMethod(methodDescription = ComputerConstants.DESCRIPTION_GET_ENERGY_USAGE)
    long getEnergyUsage() {
        return getActive() ? energyContainer.getEnergyPerTick() : 0L;
    }
    //End methods IComputerTile
}
