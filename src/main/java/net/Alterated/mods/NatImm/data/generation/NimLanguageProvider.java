package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.generation.lang.NimEnUsProvider;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class NimLanguageProvider extends LanguageProvider implements DataProvider {
    private final List<LanguageProvider> providers = new ArrayList<>();

    public NimLanguageProvider(PackOutput output) {
        super(output, NaturaeImmersus.MODID, "en_us");

        this.providers.add(new NimEnUsProvider(output, NaturaeImmersus.MODID));
    }

    @Override
    protected void addTranslations() {

    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        CompletableFuture<?>[] futures = providers.stream()
                .map(provider -> provider.run(cache))
                .toArray(CompletableFuture[]::new);
        return CompletableFuture.allOf(futures);
    }
}