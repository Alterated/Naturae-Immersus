package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

public class NimBlockStateProvider extends BlockStateProvider {
    public NimBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NaturaeImmersus.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(
                NimBlocks.SALT_CRYSTALS_RED,
                NimBlocks.SALT_CRYSTALS_WHITE,
                NimBlocks.SALT_CRYSTALS_GREY,
                NimBlocks.SALT_CRYSTALS_GREEN,
                NimBlocks.SALT_CRYSTALS_BLACK,

                NimBlocks.REDWOOD_LEAVES
        );

        saplingBlock(NimBlocks.REDWOOD_SAPLING);

        logBlock((RotatedPillarBlock) NimBlocks.REDWOOD_LOG.get());
    }

    private void blockWithItem(DeferredHolder<Block, Block>... blockRegistryObject) {
        for (DeferredHolder<Block, Block> value : blockRegistryObject) {
            simpleBlockWithItem(value.get(), cubeAll(value.get()));
        }
    }

    private void saplingBlock(DeferredHolder<Block, ? extends Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void blockWithItem(DeferredHolder<Block, Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
