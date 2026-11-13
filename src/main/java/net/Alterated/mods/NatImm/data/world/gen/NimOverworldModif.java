package net.Alterated.mods.NatImm.data.world.gen;

import com.mojang.datafixers.util.Pair;
import net.Alterated.mods.NatImm.data.world.gen.biome.NimBiomesHolder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class NimOverworldModif extends Region {
    public NimOverworldModif(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        Climate.ParameterPoint saltCanyonTarget = Climate.parameters(
                ParameterUtils.Temperature.HOT.parameter(),
                ParameterUtils.Humidity.span(ParameterUtils.Humidity.ARID, ParameterUtils.Humidity.DRY),
                ParameterUtils.Continentalness.span(ParameterUtils.Continentalness.MID_INLAND, ParameterUtils.Continentalness.FAR_INLAND),
                ParameterUtils.Erosion.span(ParameterUtils.Erosion.EROSION_2, ParameterUtils.Erosion.EROSION_3),
                ParameterUtils.Weirdness.span(ParameterUtils.Weirdness.LOW_SLICE_NORMAL_DESCENDING, ParameterUtils.Weirdness.LOW_SLICE_VARIANT_ASCENDING),
                ParameterUtils.Depth.SURFACE.parameter(),
                -0.05F
        );

        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {});

        this.addBiome(mapper, saltCanyonTarget, NimBiomesHolder.SALT_CANYON);
    }
}
