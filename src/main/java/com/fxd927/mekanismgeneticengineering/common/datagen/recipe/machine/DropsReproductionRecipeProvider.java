package com.fxd927.mekanismgeneticengineering.common.datagen.recipe.machine;

import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.MGESubRecipeProvider;
import com.fxd927.mekanismgeneticengineering.common.datagen.recipe.builder.DropsReproductionRecipeBuilder;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEBlocks;
import com.fxd927.mekanismgeneticengineering.common.registries.MGEChemicals;
import mekanism.api.chemical.Chemical;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;

public class DropsReproductionRecipeProvider extends MGESubRecipeProvider {

    public DropsReproductionRecipeProvider(HolderGetter<Item> items, HolderGetter<Chemical> chemicals) {
        super(items, chemicals);
    }

    @Override
    public void addRecipes(RecipeOutput output) {
        reproduce(output, "cod_dna", MGEChemicals.COD_DNA, 1000, drop("cod"), chance(drop("bone_meal"), 0.1));
        reproduce(output, "chicken_dna", MGEChemicals.CHICKEN_DNA, 1000, drop("chicken"), chance(drop("feather"), 1.0), chance(drop("egg"), 0.05));
        reproduce(output, "cow_dna", MGEChemicals.COW_DNA, 1000, drop("beef", 2), chance(drop("leather"), 1.0));
        reproduce(output, "dolphin_dna", MGEChemicals.DOLPHIN_DNA, 1000, drop("cod"));
        reproduce(output, "donkey_dna", MGEChemicals.DONKEY_DNA, 1000, drop("leather"));
        reproduce(output, "horse_dna", MGEChemicals.HORSE_DNA, 1000, drop("leather"));
        reproduce(output, "mule_dna", MGEChemicals.MULE_DNA, 1000, drop("leather"));
        reproduce(output, "rabbit_dna", MGEChemicals.RABBIT_DNA, 1000, drop("rabbit"), chance(drop("rabbit_hide"), 1.0), chance(drop("rabbit_foot"), 0.2));
        reproduce(output, "salmon_dna", MGEChemicals.SALMON_DNA, 1000, drop("salmon"), chance(drop("bone_meal"), 0.1));
        reproduce(output, "squid_dna", MGEChemicals.SQUID_DNA, 1000, drop("ink_sac", 2));
        reproduce(output, "glow_squid_dna", MGEChemicals.GLOW_SQUID_DNA, 1000, drop("glow_ink_sac", 2));
        reproduce(output, "armadillo_dna", MGEChemicals.ARMADILLO_DNA, 1000, drop("armadillo_scute"));
        reproduce(output, "blaze_dna", MGEChemicals.BLAZE_DNA, 1000, drop("blaze_rod"), chance(drop("blaze_powder"), 0.05));
        reproduce(output, "breeze_dna", MGEChemicals.BREEZE_DNA, 1000, drop("breeze_rod"), chance(drop("wind_charge"), 0.05));
        reproduce(output, "enderman_dna", MGEChemicals.ENDERMAN_DNA, 1000, drop("ender_pearl"));
        reproduce(output, "ghast_dna", MGEChemicals.GHAST_DNA, 1000, drop("ghast_tear"), chance(drop("gunpowder"), 1.0));
        reproduce(output, "magma_cube_dna", MGEChemicals.MAGMA_CUBE_DNA, 1000, drop("magma_cream"));
        reproduce(output, "phantom_dna", MGEChemicals.PHANTOM_DNA, 1000, drop("phantom_membrane"));
        reproduce(output, "pig_dna", MGEChemicals.PIG_DNA, 1000, drop("porkchop", 2));
        reproduce(output, "pufferfish_dna", MGEChemicals.PUFFERFISH_DNA, 1000, drop("pufferfish"), chance(drop("bone_meal"), 0.1));
        reproduce(output, "sheep_dna", MGEChemicals.SHEEP_DNA, 1000, drop("mutton"), chance(drop("white_wool"), 1.0));
        reproduce(output, "slime_dna", MGEChemicals.SLIME_DNA, 1000, drop("slime_ball"));
        reproduce(output, "shulker_dna", MGEChemicals.SHULKER_DNA, 1000, drop("shulker_shell"));
        reproduce(output, "spider_dna", MGEChemicals.SPIDER_DNA, 1000, drop("string"), chance(drop("spider_eye"), 0.5));
        reproduce(output, "tropical_fish_dna", MGEChemicals.TROPICAL_FISH_DNA, 1000, drop("tropical_fish"), chance(drop("bone_meal"), 0.1));
        reproduce(output, "warden_dna", MGEChemicals.WARDEN_DNA, 1000, drop("sculk_catalyst"));
        reproduce(output, "wither_dna", MGEChemicals.WITHER_DNA, 1000, drop("nether_star"));
        reproduce(output, "wither_skeleton_dna", MGEChemicals.WITHER_SKELETON_DNA, 1000, drop("bone"), chance(drop("coal"), 1.0), chance(drop("wither_skeleton_skull"), 0.03));
        reproduce(output, "mooshroom_dna", MGEChemicals.MOOSHROOM_DNA, 1000, drop("beef", 2), chance(drop("leather"), 1.0));
        reproduce(output, "cat_dna", MGEChemicals.CAT_DNA, 1000, drop("string"));
        reproduce(output, "llama_dna", MGEChemicals.LLAMA_DNA, 1000, drop("leather"));
        reproduce(output, "panda_dna", MGEChemicals.PANDA_DNA, 1000, drop("bamboo"));
        reproduce(output, "parrot_dna", MGEChemicals.PARROT_DNA, 1000, drop("feather"));
        reproduce(output, "polar_bear_dna", MGEChemicals.POLAR_BEAR_DNA, 1000, drop("cod"), chance(drop("salmon"), 1.0));
        reproduce(output, "strider_dna", MGEChemicals.STRIDER_DNA, 1000, drop("string", 3));
        reproduce(output, "cave_spider_dna", MGEChemicals.CAVE_SPIDER_DNA, 1000, drop("string"), chance(drop("coal"), 0.3));
        reproduce(output, "creeper_dna", MGEChemicals.CREEPER_DNA, 1000, drop("gunpowder"));
        reproduce(output, "drowned_dna", MGEChemicals.DROWNED_DNA, 1000, drop("rotten_flesh"), chance(drop("copper_ingot"), 0.22));
        reproduce(output, "elder_guardian_dna", MGEChemicals.ELDER_GUARDIAN_DNA, 1000, drop("prismarine_shard"), chance(drop("prismarine_crystals"), 1.0), chance(drop("wet_sponge"), 0.02));
        reproduce(output, "evoker_dna", MGEChemicals.EVOKER_DNA, 1000, drop("emerald"), chance(drop("totem_of_undying"), 0.02));
        reproduce(output, "guardian_dna", MGEChemicals.GUARDIAN_DNA, 200, drop("prismarine_shard"), chance(drop("prismarine_crystals"), 1.0), chance(drop("cod"), 0.5));
        reproduce(output, "hoglin_dna", MGEChemicals.HOGLIN_DNA, 200, drop("porkchop", 3), chance(drop("leather"), 1.0));
        reproduce(output, "pillager_dna", MGEChemicals.PILLAGER_DNA, 1000, drop("arrow"));
        reproduce(output, "ravager_dna", MGEChemicals.RAVAGER_DNA, 1000, drop("saddle"));
        reproduce(output, "skeleton_dna", MGEChemicals.SKELETON_DNA, 1000, drop("bone"), chance(drop("arrow"), 1.0));
        reproduce(output, "stray_dna", MGEChemicals.STRAY_DNA, 1000, drop("bone"), chance(drop("arrow"), 1.0));
        reproduce(output, "vindicator_dna", MGEChemicals.VINDICATOR_DNA, 1000, drop("emerald"));
        reproduce(output, "witch_dna", MGEChemicals.WITCH_DNA, 1000, drop("glass_bottle"), chance(drop("glowstone_dust"), 1.0), chance(drop("redstone"), 1.0));
        reproduce(output, "zoglin_dna", MGEChemicals.ZOGLIN_DNA, 1000, drop("rotten_flesh", 2));
        reproduce(output, "zombie_dna", MGEChemicals.ZOMBIE_DNA, 1000, drop("rotten_flesh"), chance(drop("iron_ingot"), 0.05));
        reproduce(output, "husk_dna", MGEChemicals.HUSK_DNA, 1000, drop("rotten_flesh"), chance(drop("iron_ingot"), 0.05));
        reproduce(output, "zombie_villager_dna", MGEChemicals.ZOMBIE_VILLAGER_DNA, 1000, drop("rotten_flesh"), chance(drop("iron_ingot"), 0.05));
        reproduce(output, "zombified_piglin_dna", MGEChemicals.ZOMBIFIED_PIGLIN_DNA, 1000, drop("rotten_flesh"), chance(drop("gold_nugget"), 1.0), chance(drop("gold_ingot"), 0.05));
        reproduce(output, "bogged_dna", MGEChemicals.BOGGED_DNA, 1000, drop("bone"), chance(drop("arrow"), 1.0));
        reproduce(output, "frostbite_dna", MGEChemicals.FROSTBITE_DNA, 1000, drop("rotten_flesh"), chance(drop("ice_ball"), 0.75));
        reproduce(output, "nautilus_dna", MGEChemicals.NAUTILUS_DNA, 1000, drop("nautilus_shell"));
        reproduce(output, "zombie_nautilus_dna", MGEChemicals.ZOMBIE_NAUTILUS_DNA, 1000, drop("rotten_flesh"));
        reproduce(output, "camel_husk_dna", MGEChemicals.CAMEL_HUSK_DNA, 1000, drop("rotten_flesh", 2));
        reproduce(output, "parched_dna", MGEChemicals.PARCHED_DNA, 1000, drop("bone"), chance(drop("arrow"), 1.0), chance(tippedArrow("weakness"), 0.5));
    }

    private ItemStackTemplate drop(String name) {
        return drop(name, 1);
    }

    private ItemStackTemplate drop(String name, int count) {
        return vanillaOutput(name, count);
    }

    private ItemStackTemplate tippedArrow(String potion) {
        Holder<Potion> holder = BuiltInRegistries.POTION.getOrThrow(ResourceKey.create(Registries.POTION, Identifier.withDefaultNamespace(potion)));
        DataComponentPatch patch = DataComponentPatch.builder()
                .set(DataComponents.POTION_CONTENTS, new PotionContents(holder))
                .build();
        return new ItemStackTemplate(items.getOrThrow(vanilla("tipped_arrow")), 1, patch);
    }

    private static Chance chance(ItemStackTemplate drop, double chance) {
        return new Chance(drop, chance);
    }

    private void reproduce(RecipeOutput output, String name, ResourceKey<Chemical> dna, int dnaAmount, ItemStackTemplate first, Chance... extra) {
        DropsReproductionRecipeBuilder builder = DropsReproductionRecipeBuilder.dropsReproduction(chemical(dna, dnaAmount), first);
        if (extra.length > 0) {
            builder.secondOutput(extra[0].drop(), extra[0].chance());
        }
        if (extra.length > 1) {
            builder.thirdOutput(extra[1].drop(), extra[1].chance());
        }
        builder.unlockedBy("has_drops_reproducer", has(MGEBlocks.DROPS_REPRODUCER.asItem()))
                .save(output, rl("drops_reproduction/" + name));
    }

    private record Chance(ItemStackTemplate drop, double chance) {
    }
}
