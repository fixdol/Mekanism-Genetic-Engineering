package com.fxd927.mekanismgeneticengineering.common.datagen.lang;

import mekanism.api.chemical.Chemical;
import mekanism.api.text.IHasTranslationKey;
import mekanism.common.config.IConfigTranslation;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.data.LanguageProvider;

public abstract class MGELangProvider extends LanguageProvider {

    protected MGELangProvider(PackOutput output, String locale) {
        super(output, locale);
    }

    protected void add(IHasTranslationKey key, String value) {
        add(key.getTranslationKey(), value);
    }

    protected void addMachine(BlockRegistryObject<?, ?> machine, String name) {
        add(machine, name);
        add(machine.getId().toLanguageKey("container"), name);
    }

    protected void addFluid(FluidRegistryObject<?, ?, ?> fluid, String name, String bucketName) {
        add(fluid.getBlock(), name);
        add(fluid.getBucket(), bucketName);
    }

    protected void addChemical(ResourceKey<Chemical> chemical, String name) {
        add(Chemical.getTranslationKey(chemical), name);
    }

    protected void addConfig(IConfigTranslation translation, String title, String tooltip) {
        add(translation, title);
        add(translation.getTranslationKey() + ".tooltip", tooltip);
        String button = translation.button();
        if (button != null) {
            add(translation.getTranslationKey() + ".button", button);
        }
    }
}
