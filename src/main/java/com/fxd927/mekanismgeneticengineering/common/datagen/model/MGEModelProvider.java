package com.fxd927.mekanismgeneticengineering.common.datagen.model;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

public class MGEModelProvider implements DataProvider {

    private static final String NS = MekanismGeneticEngineering.MODID;
    private static final String STEEL_CASING = "mekanism:block/steel_casing";
    private static final String LIQUID_PARTICLE = "mekanism:mek_liquid/liquid";
    private static final String[] FLUIDS = {"methane", "chloroform", "phenol"};
    private static final String[] FLAT_ITEMS = {"coal_tar", "syringe"};

    private final PackOutput.PathProvider blockStates;
    private final PackOutput.PathProvider models;
    private final PackOutput.PathProvider items;

    private final Map<Identifier, JsonObject> blockStateJsons = new LinkedHashMap<>();
    private final Map<Identifier, JsonObject> modelJsons = new LinkedHashMap<>();
    private final Map<Identifier, JsonObject> itemJsons = new LinkedHashMap<>();

    public MGEModelProvider(PackOutput output) {
        this.blockStates = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
        this.models = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
        this.items = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "items");
    }

    @Override
    public String getName() {
        return "Models: " + NS;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        blockStateJsons.clear();
        modelJsons.clear();
        itemJsons.clear();
        registerModels();
        List<CompletableFuture<?>> futures = new ArrayList<>();
        blockStateJsons.forEach((id, json) -> futures.add(DataProvider.saveStable(cache, json, blockStates.json(id))));
        modelJsons.forEach((id, json) -> futures.add(DataProvider.saveStable(cache, json, models.json(id))));
        itemJsons.forEach((id, json) -> futures.add(DataProvider.saveStable(cache, json, items.json(id))));
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    protected void registerModels() {
        cubeMachineWithBackPort("gene_analyzer");
        machine("structural_restoration_synthesis_machine", MGEMachineModels.structuralRestorationSynthesisMachine(),
              MGEMachineModels.structuralRestorationSynthesisMachineActive());
        machine("nuclear_acid_centrifuge", MGEMachineModels.nuclearAcidCentrifuge(), null);
        machine("drops_reproducer", MGEMachineModels.dropsReproducer(), null);
        for (String fluid : FLUIDS) {
            fluid(fluid);
        }
        for (String item : FLAT_ITEMS) {
            flatItem(item);
        }
    }

    private void machine(String name, MGEModelBuilder inactive, @org.jspecify.annotations.Nullable MGEModelBuilder active) {
        addModel("block/" + name, inactive);
        String activeModel = "block/" + name;
        if (active != null) {
            addModel("block/" + name + "_active", active);
            activeModel = "block/" + name + "_active";
        }
        machineBlockState(name, "block/" + name, activeModel);
        blockItem(name);
    }

    private void cubeMachineWithBackPort(String name) {
        String folder = NS + ":block/" + name + "/";
        MGEModelBuilder inactive = MGEModelBuilder.withParent("mekanism:block/machine_back_port")
              .texture("down", folder + "bottom")
              .texture("up", folder + "top")
              .texture("north", folder + "front")
              .texture("south", folder + "back")
              .texture("east", folder + "side")
              .texture("west", folder + "side")
              .texture("particle", STEEL_CASING);
        MGEModelBuilder active = MGEModelBuilder.withParent(NS + ":block/" + name)
              .texture("north", folder + "front_active");
        addModel("block/" + name, inactive);
        addModel("block/" + name + "_active", active);
        machineBlockState(name, "block/" + name, "block/" + name + "_active");
        blockItem(name);
    }

    private void machineBlockState(String name, String inactiveModel, String activeModel) {
        JsonObject variants = new JsonObject();
        for (boolean active : new boolean[]{false, true}) {
            variant(variants, active, "east", active ? activeModel : inactiveModel, 90);
            variant(variants, active, "north", active ? activeModel : inactiveModel, 0);
            variant(variants, active, "south", active ? activeModel : inactiveModel, 180);
            variant(variants, active, "west", active ? activeModel : inactiveModel, 270);
        }
        JsonObject json = new JsonObject();
        json.add("variants", variants);
        blockStateJsons.put(rl(name), json);
    }

    private static void variant(JsonObject variants, boolean active, String facing, String model, int yRotation) {
        JsonObject variant = new JsonObject();
        variant.addProperty("model", NS + ":" + model);
        if (yRotation != 0) {
            variant.addProperty("y", yRotation);
        }
        variants.add("active=" + active + ",facing=" + facing, variant);
    }

    private void blockItem(String name) {
        addModel("item/" + name, MGEModelBuilder.withParent(NS + ":block/" + name));
        itemDefinition(name, plainModel(NS + ":item/" + name));
    }

    private void fluid(String name) {
        addModel("block/" + name, MGEModelBuilder.nested().texture("particle", LIQUID_PARTICLE));
        JsonObject variant = new JsonObject();
        variant.addProperty("model", NS + ":block/" + name);
        JsonObject variants = new JsonObject();
        variants.add("", variant);
        JsonObject blockState = new JsonObject();
        blockState.add("variants", variants);
        blockStateJsons.put(rl(name), blockState);

        JsonObject textures = new JsonObject();
        textures.addProperty("base", "minecraft:item/bucket");
        textures.addProperty("fluid", "neoforge:item/mask/bucket_fluid");
        JsonObject model = new JsonObject();
        model.addProperty("type", "neoforge:fluid_container");
        model.addProperty("cover_is_mask", false);
        model.addProperty("flip_gas", true);
        model.addProperty("fluid", NS + ":" + name);
        model.add("textures", textures);
        itemDefinition(name + "_bucket", model);
    }

    private void flatItem(String name) {
        addModel("item/" + name, MGEModelBuilder.withParent("minecraft:item/generated").texture("layer0", NS + ":item/" + name));
        itemDefinition(name, plainModel(NS + ":item/" + name));
    }

    private static JsonObject plainModel(String model) {
        JsonObject json = new JsonObject();
        json.addProperty("type", "minecraft:model");
        json.addProperty("model", model);
        return json;
    }

    private void itemDefinition(String name, JsonObject model) {
        JsonObject json = new JsonObject();
        json.add("model", model);
        itemJsons.put(rl(name), json);
    }

    private void addModel(String path, MGEModelBuilder model) {
        modelJsons.put(rl(path), model.toJson());
    }

    private static Identifier rl(String path) {
        return Identifier.fromNamespaceAndPath(NS, path);
    }
}
