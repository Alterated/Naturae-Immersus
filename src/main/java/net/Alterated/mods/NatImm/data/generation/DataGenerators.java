package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.generation.tags.NimBiomeTagProvider;
import net.Alterated.mods.NatImm.data.generation.tags.NimBlockTagProvider;
import net.Alterated.mods.NatImm.data.generation.tags.NimItemTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = NaturaeImmersus.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), NimLootTableProvider.create(packOutput, lookupProvider));

        generator.addProvider(event.includeServer(), new NimDataMapProvider(packOutput, lookupProvider));
        NimRegistryDataGenerator worldGenGenerator = generator.addProvider(event.includeServer(), new NimRegistryDataGenerator(packOutput, lookupProvider));
        // Made this ^^^^^ a variable i can call that registers itself

        generator.addProvider(event.includeServer(), new NimRecipeProvider(packOutput, lookupProvider));

        BlockTagsProvider blockTagsProvider = new NimBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new NimItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new NimBiomeTagProvider(packOutput, worldGenGenerator.getRegistryProvider(), existingFileHelper));
        //                                                                      Used it here ^^^^^ and got registry provider


        generator.addProvider(event.includeClient(), new NimLanguageProvider(packOutput));

        generator.addProvider(event.includeClient(), new NimItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new NimBlockStateProvider(packOutput, existingFileHelper));
    }
}
