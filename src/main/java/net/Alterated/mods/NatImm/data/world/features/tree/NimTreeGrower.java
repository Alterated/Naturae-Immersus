package net.Alterated.mods.NatImm.data.world.features.tree;

import net.Alterated.mods.NatImm.data.world.features.NimConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class NimTreeGrower {
    public static final TreeGrower REDWOOD = new TreeGrower(
            "your_modid:redwood",                 // Unique name for codec serialization
            0.1F,                                 // secondaryChance (0.0F if no secondary variant)
            Optional.of(NimConfiguredFeatures.REDWOOD_KEY), // 2x2 mega tree ResourceKey
            Optional.empty(),                     // 2x2 secondary mega tree ResourceKey
            Optional.empty(),                     // 1x1 single sapling tree (or Optional.empty())
            Optional.empty(),                     // 1x1 secondary tree
            Optional.empty(),                     // 1x1 tree with flowers/bee nest
            Optional.empty()                      // 1x1 secondary tree with flowers/bee nest
    );
}
