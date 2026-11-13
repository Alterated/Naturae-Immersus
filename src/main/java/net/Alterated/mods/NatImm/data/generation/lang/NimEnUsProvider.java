package net.Alterated.mods.NatImm.data.generation.lang;

import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class NimEnUsProvider extends LanguageProvider {
    public NimEnUsProvider(PackOutput output, String modid) {
        super(output, modid, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Creative Mode Tab
        add("creativemodetab.naturae_immersus.naturae_immersus_common", "Naturae Immersus Common");

        // Blocks
        add(NimBlocks.SALT_CRYSTALS_RED.get(), "Red Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_WHITE.get(), "White Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_GREY.get(), "Grey Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_GREEN.get(), "Green Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_BLACK.get(), "Black Salt Crystal Block");

        // Items
        add(NimItems.PLACE_HOLDER_ITEM.get(), "PlaceHolder Item");
    }
}
