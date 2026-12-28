package com.fxd927.mekanismgeneticengineering.common.tile.machine;

import com.fxd927.mekanismgeneticengineering.api.recipes.NuclearAcidCentrifugeRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory;
import com.fxd927.mekanismgeneticengineering.api.recipes.book.NuclearAcidCentrifugingBookCategory.NuclearAcidCentrifugingBookInfo;
import com.fxd927.mekanismgeneticengineering.api.recipes.cache.NuclearAcidCentrifugeCachedRecipe;
import com.fxd927.mekanismgeneticengineering.api.recipes.vanilla_input.ItemBiChemicalRecipeInput;
import com.fxd927.mekanismgeneticengineering.common.recipe.lookup.cache.NuclearAcidCentrifugeRecipeCache;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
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
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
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
 * 核酸遠心分離機: アイテム + フェノール・クロロホルム → DNA。ケミカルはどちらのタンクに入れてもよい。
 */
public class TileEntityNuclearAcidCentrifuge extends TileEntityProgressMachine<NuclearAcidCentrifugeRecipe> {

    private static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
          RecipeError.NOT_ENOUGH_ENERGY,
          RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
          RecipeError.NOT_ENOUGH_INPUT,
          RecipeError.NOT_ENOUGH_LEFT_INPUT,
          RecipeError.NOT_ENOUGH_RIGHT_INPUT,
          RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
          RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT
    );

    public static final long MAX_CHEMICAL = 10L * FluidInstance.BUCKET_VOLUME;
    public static final int BASE_TICKS_REQUIRED = SharedConstants.TICKS_PER_SECOND;

    @UnknownNullability//Initialized via getInitialChemicalTanks
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getLeftInput", "getLeftInputCapacity", "getLeftInputNeeded",
                                                                                        "getLeftInputFilledPercentage"}, docPlaceholder = "first input tank")
    public IChemicalTank firstInputTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getRightInput", "getRightInputCapacity", "getRightInputNeeded",
                                                                                        "getRightInputFilledPercentage"}, docPlaceholder = "second input tank")
    public IChemicalTank secondInputTank;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerChemicalTankWrapper.class, methodNames = {"getOutput", "getOutputCapacity", "getOutputNeeded",
                                                                                        "getOutputFilledPercentage"}, docPlaceholder = "output tank")
    public IChemicalTank outputTank;

    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> firstInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> secondInputHandler;
    private final IOutputHandler<ChemicalStackTemplate> outputHandler;
    private final RecipeContainers recipeContainers;

    @UnknownNullability//Initialized via getInitialEnergyContainer
    private MachineEnergyContainer<TileEntityNuclearAcidCentrifuge> energyContainer;
    @UnknownNullability//Initialized via getInitialInventory
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getInputItem", docPlaceholder = "input slot")
    InputInventorySlot inputSlot;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getOutputItem", docPlaceholder = "output slot")
    ChemicalInventorySlot outputSlot;
    @UnknownNullability
    @WrappingComputerMethod(wrapper = ComputerIInventorySlotWrapper.class, methodNames = "getEnergyItem", docPlaceholder = "energy slot")
    EnergyInventorySlot energySlot;

    public TileEntityNuclearAcidCentrifuge(BlockPos pos, BlockState state) {
        super(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE, pos, state, TRACKED_ERROR_TYPES, BASE_TICKS_REQUIRED);
        ConfigInfo itemConfig = configComponent.getConfig(TransmissionType.ITEM);
        if (itemConfig != null) {
            itemConfig.addSlotInfo(DataType.INPUT, new InventorySlotInfo(true, true, inputSlot));
            itemConfig.addSlotInfo(DataType.OUTPUT, new InventorySlotInfo(true, true, outputSlot));
            itemConfig.addSlotInfo(DataType.ENERGY, new InventorySlotInfo(true, true, energySlot));
        }
        ConfigInfo chemicalConfig = configComponent.getConfig(TransmissionType.CHEMICAL);
        if (chemicalConfig != null) {
            chemicalConfig.addSlotInfo(DataType.INPUT_1, new ChemicalSlotInfo(true, false, firstInputTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_2, new ChemicalSlotInfo(true, false, secondInputTank));
            chemicalConfig.addSlotInfo(DataType.OUTPUT, new ChemicalSlotInfo(false, true, outputTank));
            chemicalConfig.addSlotInfo(DataType.INPUT_OUTPUT, new ChemicalSlotInfo(true, true, firstInputTank, secondInputTank, outputTank));
        }
        configComponent.setupInputConfig(TransmissionType.ENERGY, energyContainer);

        ejectorComponent.setOutputData(configComponent, TransmissionType.ITEM, TransmissionType.CHEMICAL)
              .setCanChemicalTankEject((_, tank) -> tank == outputTank);

        itemInputHandler = InputHelper.getInputHandler(inputSlot, RecipeError.NOT_ENOUGH_INPUT);
        firstInputHandler = InputHelper.getInputHandler(firstInputTank, RecipeError.NOT_ENOUGH_LEFT_INPUT);
        secondInputHandler = InputHelper.getInputHandler(secondInputTank, RecipeError.NOT_ENOUGH_RIGHT_INPUT);
        outputHandler = OutputHelper.getOutputHandler(outputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        recipeContainers = new RecipeContainers(List.of(inputSlot, firstInputTank, secondInputTank), outputTank);
    }

    @Override
    protected boolean hasItemOutput() {
        return false;
    }

    private NuclearAcidCentrifugeRecipeCache cache() {
        return MGERecipeType.NUCLEAR_ACID_CENTRIFUGE.getInputCache();
    }

    @Override
    public IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener, IContentsListener recipeCacheListener, IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(firstInputTank = BasicChemicalTank.input(MAX_CHEMICAL,
              (chemical, _) -> cache().containsChemicalInput(level, chemical, inputSlot.resource(), secondInputTank.resource()),
              chemical -> cache().containsChemicalInput(level, chemical), recipeCacheListener));
        builder.addContainer(secondInputTank = BasicChemicalTank.input(MAX_CHEMICAL,
              (chemical, _) -> cache().containsChemicalInput(level, chemical, inputSlot.resource(), firstInputTank.resource()),
              chemical -> cache().containsChemicalInput(level, chemical), recipeCacheListener));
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
        builder.addContainer(inputSlot = InputInventorySlot.at(
                    (item, _) -> cache().containsItemInput(level, item, firstInputTank.resource(), secondInputTank.resource()),
                    item -> cache().containsItemInput(level, item), recipeCacheListener, 54, 40, Slot.Section.INPUT))
              .tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE, getWarningCheck(RecipeError.NOT_ENOUGH_INPUT)));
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
    public IMekanismRecipeTypeProvider<ItemBiChemicalRecipeInput, NuclearAcidCentrifugingBookCategory, NuclearAcidCentrifugingBookInfo, NuclearAcidCentrifugeRecipe, NuclearAcidCentrifugeRecipeCache> getRecipeType() {
        return MGERecipeType.NUCLEAR_ACID_CENTRIFUGE;
    }

    @Override
    public IRecipeViewerRecipeType<NuclearAcidCentrifugeRecipe> recipeViewerType() {
        return MGERecipeViewerRecipeType.NUCLEAR_ACID_CENTRIFUGE;
    }

    @Nullable
    @Override
    public RecipeHolder<NuclearAcidCentrifugeRecipe> getRecipe(int cacheIndex) {
        return cache().findFirstRecipe(level, itemInputHandler.getInput(), firstInputHandler.getInput(), secondInputHandler.getInput());
    }

    @Override
    public CachedRecipe<NuclearAcidCentrifugeRecipe> createNewCachedRecipe(NuclearAcidCentrifugeRecipe recipe, int cacheIndex, ContextMap recipeContext) {
        return setCommonSettings(new NuclearAcidCentrifugeCachedRecipe(recipe, recheckAllRecipeErrors, itemInputHandler, firstInputHandler, secondInputHandler, outputHandler));
    }

    @Override
    public RecipeContainers getRecipeContainers(int cacheIndex) {
        return recipeContainers;
    }

    @Override
    public MachineEnergyContainer<TileEntityNuclearAcidCentrifuge> energyContainer() {
        return energyContainer;
    }

    //Methods relating to IComputerTile
    @ComputerMethod(methodDescription = ComputerConstants.DESCRIPTION_GET_ENERGY_USAGE)
    long getEnergyUsage() {
        return getActive() ? energyContainer.getEnergyPerTick() : 0L;
    }
    //End methods IComputerTile
}
