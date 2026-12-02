package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.data.generation.loot.NimBlockLootTables;
import net.Alterated.mods.NatImm.data.generation.loot.NimChestLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class NimLootTableProvider {
    public static LootTableProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        return new LootTableProvider(output, Set.of(),
                List.of(
                        new LootTableProvider.SubProviderEntry(NimBlockLootTables::new, LootContextParamSets.BLOCK),
                        new LootTableProvider.SubProviderEntry(NimChestLootTables::new, LootContextParamSets.CHEST)
                ),
                lookupProvider
                );
    }
}
