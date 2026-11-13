package net.Alterated.mods.NatImm.data.generation.loot;

import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class NimBlockLootTables extends BlockLootSubProvider {
    public NimBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        this.dropSelf(NimBlocks.SALT_CRYSTALS_RED.get());
        this.dropSelf(NimBlocks.SALT_CRYSTALS_WHITE.get());
        this.dropSelf(NimBlocks.SALT_CRYSTALS_GREY.get());
        this.dropSelf(NimBlocks.SALT_CRYSTALS_GREEN.get());
        this.dropSelf(NimBlocks.SALT_CRYSTALS_BLACK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return NimBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    protected LootTable.Builder createSaltCrystalBlockDrops(Block block, Item item, float lowerBound, float higherBound) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block,
                this.applyExplosionDecay(block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(lowerBound, higherBound)))
                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }
}
