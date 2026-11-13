package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class NimTags {
    public static TagKey<Item> createItemTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }

    public static TagKey<Block> createBlockTag(String name) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }

    public static final TagKey<Block> SALT_BLOCKS = createBlockTag("salt_blocks");
}
