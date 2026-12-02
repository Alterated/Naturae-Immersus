package net.Alterated.mods.NatImm.data.generation.tags;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.world.gen.biome.NimBiomesHolder;
import net.Alterated.mods.NatImm.registries.init.NimTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class NimBiomeTagProvider extends BiomeTagsProvider {
    public NimBiomeTagProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, lookupProvider, NaturaeImmersus.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BiomeTags.IS_OVERWORLD)
                .add(NimBiomesHolder.SALT_CANYON);
        tag(BiomeTags.HAS_MINESHAFT_MESA)
                .add(NimBiomesHolder.SALT_CANYON);

        tag(NimTags.IS_SALT_BIOME)
                .add(NimBiomesHolder.SALT_CANYON);
    }
}
