package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

public class NimBlockStateProvider extends BlockStateProvider {
    public NimBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NaturaeImmersus.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(NimBlocks.SALT_CRYSTALS_RED);
        blockWithItem(NimBlocks.SALT_CRYSTALS_WHITE);
        blockWithItem(NimBlocks.SALT_CRYSTALS_GREY);
        blockWithItem(NimBlocks.SALT_CRYSTALS_GREEN);
        blockWithItem(NimBlocks.SALT_CRYSTALS_BLACK);
    }

    private void blockWithItem(DeferredHolder<Block, Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
