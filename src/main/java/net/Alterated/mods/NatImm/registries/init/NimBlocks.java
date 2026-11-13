package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NimBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, NaturaeImmersus.MODID);

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_RED =
            BLOCKS.register(
                    "salt_crystals_red",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_WHITE =
            BLOCKS.register(
                    "salt_crystals_white",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_GREY =
            BLOCKS.register(
                    "salt_crystals_grey",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_GREEN =
            BLOCKS.register(
                    "salt_crystals_green",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_BLACK =
            BLOCKS.register(
                    "salt_crystals_black",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static <T extends Block> DeferredHolder<Item, Item> registerBlockItem(String name, DeferredHolder<Block, T> blockHolder) {
        return NimItems.ITEMS.register(name, () -> new BlockItem(blockHolder.get(), new Item.Properties()));
    }

    public static void register(IEventBus modEventbus) {
        BLOCKS.register(modEventbus);
    }
}
