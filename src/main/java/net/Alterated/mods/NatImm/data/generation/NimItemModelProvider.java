package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

public class NimItemModelProvider extends ItemModelProvider {
    public NimItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, NaturaeImmersus.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(NimItems.PLACE_HOLDER_ITEM);

    }

    private ItemModelBuilder simpleItem(DeferredHolder<Item, Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, "item/" + item.getId().getPath())
        );
    }
}

