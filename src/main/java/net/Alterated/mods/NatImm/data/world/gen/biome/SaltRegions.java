package net.Alterated.mods.NatImm.data.world.gen.biome;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.biome.*;

public class SaltRegions {
    private static void globalOverworldGeneration(BiomeGenerationSettings.Builder builder, int... wanted) {
        for (int i = 0; i < wanted.length; i++) {
            if (wanted[i] == 1) { BiomeDefaultFeatures.addDefaultCarversAndLakes(builder); }
            if (wanted[i] == 2) { BiomeDefaultFeatures.addDefaultCrystalFormations(builder); }
            if (wanted[i] == 3) { BiomeDefaultFeatures.addDefaultUndergroundVariety(builder); }
            if (wanted[i] == 4) { BiomeDefaultFeatures.addDefaultSprings(builder); }
            if (wanted[i] == 5) { BiomeDefaultFeatures.addSurfaceFreezing(builder); }
        }
    }

    protected static Biome saltCanyon(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));

        globalOverworldGeneration(biomeBuilder, 2, 3);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addExtraGold(biomeBuilder);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(-0.5f)
                .temperature(0.55f)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(0x437d76)
                        .waterFogColor(0x437d76)
                        .skyColor(0x99ccff)
                        .fogColor(0xc0d8ff)
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_BADLANDS)).build())
                .build();
    }

    protected static Biome saltCaverns(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.caveSpawns(spawnBuilder);

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));

        globalOverworldGeneration(biomeBuilder, 2, 3);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addExtraGold(biomeBuilder);

        return new Biome.BiomeBuilder()
                .temperature(0.2F)
                .downfall(0.0F)
                .temperature(-0.1F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(0x437d76)
                        .waterFogColor(0x437d76)
                        .skyColor(0x99ccff)
                        .fogColor(0xc0d8ff)
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_BADLANDS)).build())
                .build();
    }
}
