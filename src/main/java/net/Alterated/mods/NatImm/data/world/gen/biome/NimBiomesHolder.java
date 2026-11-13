package net.Alterated.mods.NatImm.data.world.gen.biome;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class NimBiomesHolder {
    public static final ResourceKey<Biome> SALT_CANYON = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "salt_canyon"));

    public static void bootstrap(BootstrapContext<Biome> context) {
        context.register(SALT_CANYON, SaltCanyon.saltCanyon(context));
    }
}
