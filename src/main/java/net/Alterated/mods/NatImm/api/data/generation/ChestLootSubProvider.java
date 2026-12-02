package net.Alterated.mods.NatImm.api.data.generation;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.BiConsumer;

/**
 * An abstract base sub-provider for generating chest loot tables in NeoForge 1.21.1.
 * Extend this class and implement {@link #generate()} using the provided helper methods.
 */
public abstract class ChestLootSubProvider implements LootTableSubProvider {

    protected final HolderLookup.Provider registries;
    private BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output;
    private final String modId;

    /**
     * @param modId      Your mod's ID (used by helper methods to build ResourceKeys).
     * @param registries The registry lookup provider passed by LootTableProvider.
     */
    public ChestLootSubProvider(String modId, HolderLookup.Provider registries) {
        this.modId = modId;
        this.registries = registries;
    }

    @Override
    public final void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        this.output = output;
        this.generate();
    }

    /**
     * Override this method in your subclass to register all of your chest loot tables.
     */
    protected abstract void generate();

    /**
     * Registers a chest loot table using an existing ResourceKey.
     *
     * @param key     The ResourceKey<LootTable> (e.g., ResourceKey.create(Registries.LOOT_TABLE, ...)).
     * @param builder The LootTable.Builder defining pools, rolls, and entries.
     */
    protected void add(ResourceKey<LootTable> key, LootTable.Builder builder) {
        if (this.output == null) {
            throw new IllegalStateException("LootTable output consumer is not initialized outside of generate()!");
        }
        this.output.accept(key, builder);
    }

    /**
     * Convenience method that automatically prefixes the path with "chests/" under your modId.
     * Example: addChest("dungeon_chest", builder) -> data/<modid>/loot_table/chests/dungeon_chest.json
     *
     * @param name    The name of the chest loot table (without "chests/" prefix).
     * @param builder The LootTable.Builder defining pools, rolls, and entries.
     */
    protected void addChest(String name, LootTable.Builder builder) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(this.modId, "chests/" + name);
        ResourceKey<LootTable> key = ResourceKey.create(Registries.LOOT_TABLE, id);
        this.add(key, builder);
    }

    /**
     * Helper to create a ResourceKey for referencing your chest loot tables elsewhere in code
     * (such as in structure processors or custom block entities).
     */
    public static ResourceKey<LootTable> createChestKey(String modId, String name) {
        return ResourceKey.create(
                Registries.LOOT_TABLE,
                ResourceLocation.fromNamespaceAndPath(modId, "chests/" + name)
        );
    }
}


