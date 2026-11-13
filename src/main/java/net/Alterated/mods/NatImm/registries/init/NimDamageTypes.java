package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;

public class NimDamageTypes {
    public static ResourceKey<DamageType> registerType(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }

    public static ResourceKey<DamageType> THIRST = registerType("thirst");
    public static ResourceKey<DamageType> HEATSTROKE = registerType("heatstroke");
    public static ResourceKey<DamageType> HYPOTHERMIA = registerType("hypothermia");

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(THIRST, new DamageType(THIRST.location().getPath(), DamageScaling.ALWAYS, 0.3f));
        context.register(HEATSTROKE, new DamageType(HEATSTROKE.location().getPath(), DamageScaling.ALWAYS, 0.7f));
        context.register(HYPOTHERMIA, new DamageType(HYPOTHERMIA.location().getPath(), DamageScaling.ALWAYS, 0.9f));
    }
}
