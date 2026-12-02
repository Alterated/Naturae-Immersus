package net.Alterated.mods.NatImm.data.world.gen.biome;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;

public class NimBiomesHolder {
    public static final ResourceKey<Biome> SALT_CANYON = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "salt_canyon"));
    public static final ResourceKey<Biome> SALT_CAVES = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "salt_caverns"));

    public static final ResourceKey<Biome> REDWOOD_FOREST = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "redwood_forest"));

    public static void bootstrap(BootstrapContext<Biome> context) {
        context.register(SALT_CANYON, SaltRegions.saltCanyon(context));
        context.register(SALT_CAVES, SaltRegions.saltCaverns(context));

        context.register(REDWOOD_FOREST, ForestRegions.redwoodForest(context));
    }

    public static void globalOverworldGeneration(BiomeGenerationSettings.Builder builder, int... wanted) {
        for (int j : wanted) {
            if (j == 1) BiomeDefaultFeatures.addDefaultCarversAndLakes(builder);
            if (j == 2) BiomeDefaultFeatures.addDefaultCrystalFormations(builder);
            if (j == 3) BiomeDefaultFeatures.addDefaultUndergroundVariety(builder);
            if (j == 4) BiomeDefaultFeatures.addDefaultSprings(builder);
            if (j == 5) BiomeDefaultFeatures.addSurfaceFreezing(builder);
        }
    }
}
