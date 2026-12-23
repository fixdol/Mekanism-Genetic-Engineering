package com.fxd927.mekanismgeneticengineering.common.datagen.providers;

import com.fxd927.mekanismgeneticengineering.common.MekanismGeneticEngineering;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;

public class MGEItemModelProvider extends ItemModelProvider {

    private static final List<String> UNREGISTERED = List.of(
            "coal_tar", "syringe", "methane_bucket", "phenol_bucket", "chloroform_bucket");

    public MGEItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MekanismGeneticEngineering.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (Item item : BuiltInRegistries.ITEM) {
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
            if (!MekanismGeneticEngineering.MODID.equals(id.getNamespace())) {
                continue;
            }
            if (item instanceof BlockItem) {
                continue;
            }
            basicItem(item);
        }
    }

    private ItemModelBuilder generated(String name, ResourceLocation texture) {
        return singleTexture(name, mcLoc("item/generated"), "layer0", texture);
    }
}
