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

public class NimSaltRegion extends Region {

    public NimSaltRegion(int weight) {
        super(
                ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "salt"),
                RegionType.OVERWORLD,
                weight
        );
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {});

        this.addBiome(mapper, saltCanyonTarget, NimBiomesHolder.SALT_CANYON);
        this.addBiome(mapper, saltCavesTarget, NimBiomesHolder.SALT_CAVES);
    }

    private final Climate.ParameterPoint saltCanyonTarget = Climate.parameters(
            ParameterUtils.Temperature.span(ParameterUtils.Temperature.WARM, ParameterUtils.Temperature.HOT),
            ParameterUtils.Humidity.span(ParameterUtils.Humidity.ARID, ParameterUtils.Humidity.DRY),
            ParameterUtils.Continentalness.span(ParameterUtils.Continentalness.MID_INLAND, ParameterUtils.Continentalness.FAR_INLAND),
            ParameterUtils.Erosion.span(ParameterUtils.Erosion.EROSION_1, ParameterUtils.Erosion.EROSION_4),
            ParameterUtils.Depth.SURFACE.parameter(),
            ParameterUtils.Weirdness.span(ParameterUtils.Weirdness.LOW_SLICE_NORMAL_DESCENDING, ParameterUtils.Weirdness.LOW_SLICE_VARIANT_ASCENDING),
            0.0F
    );

    private final Climate.ParameterPoint saltCavesTarget = Climate.parameters(
            ParameterUtils.Temperature.span(ParameterUtils.Temperature.WARM, ParameterUtils.Temperature.HOT),
            ParameterUtils.Humidity.span(ParameterUtils.Humidity.ARID, ParameterUtils.Humidity.DRY),
            ParameterUtils.Continentalness.span(ParameterUtils.Continentalness.MID_INLAND, ParameterUtils.Continentalness.FAR_INLAND),
            ParameterUtils.Erosion.span(ParameterUtils.Erosion.EROSION_1, ParameterUtils.Erosion.EROSION_4),
            ParameterUtils.Depth.UNDERGROUND.parameter(),
            ParameterUtils.Weirdness.span(ParameterUtils.Weirdness.LOW_SLICE_NORMAL_DESCENDING, ParameterUtils.Weirdness.LOW_SLICE_VARIANT_ASCENDING),
            0.0F
    );
}
