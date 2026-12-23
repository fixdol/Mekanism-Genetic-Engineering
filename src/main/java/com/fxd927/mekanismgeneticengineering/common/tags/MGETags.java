package com.fxd927.mekanismgeneticengineering.common.tags;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public class MGETags {

    private MGETags() {
    }

    public static class Fluids {

        private Fluids() {
        }

        public static final TagKey<Fluid> METHANE = commonTag("methane");
        public static final TagKey<Fluid> CHLOROFORM = commonTag("chloroform");
        public static final TagKey<Fluid> PHENOL = commonTag("phenol");

        private static TagKey<Fluid> commonTag(String name) {
            return FluidTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
        }
    }
}
