package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Oxidizable;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("removal")
public class NimDataMapProvider extends DataMapProvider {
    protected NimDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {

    }
}