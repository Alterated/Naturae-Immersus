package net.Alterated.mods.NatImm.data.world.gen.regions;

import com.mojang.datafixers.util.Pair;
import net.Alterated.mods.NatImm.NaturaeImmersus;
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

public class NimForestRegion extends Region {
    public NimForestRegion(int weight) {
        super(
                ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "forests"),
                RegionType.OVERWORLD,
                weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {});

        this.addBiome(mapper, redwoodForestTarget, NimBiomesHolder.REDWOOD_FOREST);
    }

    private final Climate.ParameterPoint redwoodForestTarget = Climate.parameters(
            ParameterUtils.Temperature.span(ParameterUtils.Temperature.COOL, ParameterUtils.Temperature.NEUTRAL),
            ParameterUtils.Humidity.span(ParameterUtils.Humidity.WET, ParameterUtils.Humidity.HUMID),
            ParameterUtils.Continentalness.span(ParameterUtils.Continentalness.COAST, ParameterUtils.Continentalness.MID_INLAND),
            ParameterUtils.Erosion.span(ParameterUtils.Erosion.EROSION_2, ParameterUtils.Erosion.EROSION_4),
            ParameterUtils.Depth.SURFACE.parameter(),
            ParameterUtils.Weirdness.span(ParameterUtils.Weirdness.LOW_SLICE_VARIANT_ASCENDING, ParameterUtils.Weirdness.MID_SLICE_VARIANT_DESCENDING),
            0.0F
    );
}
