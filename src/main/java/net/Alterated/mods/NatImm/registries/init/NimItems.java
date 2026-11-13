package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NimItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, NaturaeImmersus.MODID);

    public static final DeferredHolder<Item, Item> PLACE_HOLDER_ITEM =
            ITEMS.register(
                    "place_holder_item",
                    () -> new Item(NaturaeImmersus.props())
            );

    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_RED_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_red",
            NimBlocks.SALT_CRYSTALS_RED
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_WHITE_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_white",
            NimBlocks.SALT_CRYSTALS_RED
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_GREY_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_grey",
            NimBlocks.SALT_CRYSTALS_RED
    );

    public static void register(IEventBus modEventbus) {
        ITEMS.register(modEventbus);
    }
}
