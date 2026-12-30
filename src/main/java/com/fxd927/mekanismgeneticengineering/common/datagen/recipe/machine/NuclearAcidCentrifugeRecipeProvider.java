package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine;

import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.MGESubRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.NuclearAcidCentrifugeRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class NuclearAcidCentrifugeRecipeProvider extends MGESubRecipeProvider {

    private static final int PHENOL_AMOUNT = 100;
    private static final int CHLOROFORM_AMOUNT = 100;

    public NuclearAcidCentrifugeRecipeProvider(HolderGetter<Item> items, HolderGetter<Chemical> chemicals) {
        super(items, chemicals);
    }

    @Override
    public void addRecipes(RecipeOutput output) {
        extract(output, "armadillo_dna", "armadillo_scute", MGEChemicals.ARMADILLO_DNA, 250);
        extract(output, "blaze_dna", "blaze_rod", MGEChemicals.BLAZE_DNA, 250);
        extract(output, "breeze_dna", "breeze_rod", MGEChemicals.BREEZE_DNA, 250);
        extract(output, "chicken_dna", "chicken", MGEChemicals.CHICKEN_DNA, 250);
        extract(output, "cod_dna", "cod", MGEChemicals.COD_DNA, 250);
        extract(output, "cow_dna", "beef", MGEChemicals.COW_DNA, 125);
        extract(output, "creeper_dna", "creeper_head", MGEChemicals.CREEPER_DNA, 250);
        extract(output, "ender_dragon_dna", "dragon_head", MGEChemicals.ENDER_DRAGON_DNA, 250);
        extract(output, "enderman_dna", "ender_pearl", MGEChemicals.ENDERMAN_DNA, 250);
        extract(output, "frog_dna", "frogspawn", MGEChemicals.FROG_DNA, 250);
        extract(output, "ghast_dna", "ghast_tear", MGEChemicals.GHAST_DNA, 250);
        extract(output, "glow_squid_dna", "glow_ink_sac", MGEChemicals.GLOW_SQUID_DNA, 125);
        extract(output, "goat_dna", "goat_horn", MGEChemicals.GOAT_DNA, 250);
        extract(output, "magma_cube_dna", "magma_cream", MGEChemicals.MAGMA_CUBE_DNA, 250);
        extract(output, "phantom_dna", "phantom_membrane", MGEChemicals.PHANTOM_DNA, 250);
        extract(output, "pig_dna", "porkchop", MGEChemicals.PIG_DNA, 125);
        extract(output, "piglin_dna", "piglin_head", MGEChemicals.PIGLIN_DNA, 250);
        extract(output, "pufferfish_dna", "pufferfish", MGEChemicals.PUFFERFISH_DNA, 250);
        extract(output, "rabbit_dna", "rabbit", MGEChemicals.RABBIT_DNA, 250);
        extract(output, "salmon_dna", "salmon", MGEChemicals.SALMON_DNA, 250);
        extract(output, "sheep_dna", "mutton", MGEChemicals.SHEEP_DNA, 125);
        extract(output, "shulker_dna", "shulker_shell", MGEChemicals.SHULKER_DNA, 250);
        extract(output, "slime_dna", "slime_ball", MGEChemicals.SLIME_DNA, 250);
        extract(output, "sniffer_dna", "sniffer_egg", MGEChemicals.SNIFFER_DNA, 250);
        extract(output, "spider_dna", "spider_eye", MGEChemicals.SPIDER_DNA, 250);
        extract(output, "squid_dna", "ink_sac", MGEChemicals.SQUID_DNA, 125);
        extract(output, "tropical_fish_dna", "tropical_fish", MGEChemicals.TROPICAL_FISH_DNA, 250);
        extract(output, "turtle_dna", "turtle_scute", MGEChemicals.TURTLE_DNA, 250);
        extract(output, "wither_dna", "nether_star", MGEChemicals.WITHER_DNA, 250);
        extract(output, "wither_skeleton_dna", "wither_skeleton_skull", MGEChemicals.WITHER_SKELETON_DNA, 250);
        extract(output, "zombie_dna", "zombie_head", MGEChemicals.ZOMBIE_DNA, 250);
        extract(output, "skeleton_dna", "skeleton_skull", MGEChemicals.SKELETON_DNA, 250);
        extract(output, "frostbite_dna", "ice_ball", MGEChemicals.FROSTBITE_DNA, 125);
        extract(output, "nautilus_dna", "nautilus_shell", MGEChemicals.NAUTILUS_DNA, 250);
        extract(output, "happy_ghast_dna", "dried_ghast", MGEChemicals.HAPPY_GHAST_DNA, 250);
    }

    private void extract(RecipeOutput output, String name, String material, ResourceKey<Chemical> dna, int dnaAmount) {
        NuclearAcidCentrifugeRecipeBuilder.nuclearAcidCentrifuge(
                        vanillaItem(material, 1),
                        chemical(MGEChemicals.PHENOL, PHENOL_AMOUNT),
                        chemical(MGEChemicals.CHLOROFORM, CHLOROFORM_AMOUNT),
                        chemicalOutput(dna, dnaAmount)
                ).unlockedBy("has_nuclear_acid_centrifuge", has(MGEBlocks.NUCLEAR_ACID_CENTRIFUGE.asItem()))
                .save(output, rl("nuclear_acid_centrifuge/" + name));
    }
}
