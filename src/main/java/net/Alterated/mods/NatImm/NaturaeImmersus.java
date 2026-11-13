package net.Alterated.mods.NatImm;

import com.mojang.logging.LogUtils;
import net.Alterated.mods.NatImm.data.world.gen.NimOverworldModif;
import net.Alterated.mods.NatImm.data.world.gen.surface.NimSurfaceRules;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

import java.util.function.Supplier;

@Mod(NaturaeImmersus.MODID)
public class NaturaeImmersus {
    public static Item.Properties props() {
        return new Item.Properties();
    }

    // Creative Mode Tab
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, NaturaeImmersus.MODID);

    public static final String MODID = "naturae_immersus";

    public static final Logger LOGGER = LogUtils.getLogger();

    public NaturaeImmersus(IEventBus modEventBus, ModContainer container) {
        // Won't be used till later
        /*container.registerConfig(
                ModConfig.Type.COMMON,
                NimConfig.SPEC,
                "naturae_immersus.toml"
        ); */

        NimBlocks.register(modEventBus);
        NimItems.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        LOGGER.info("Hello, World!");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Regions.register(new NimOverworldModif(
                    ResourceLocation.fromNamespaceAndPath(MODID, "overworld"),
                    4
            ));

            SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, MODID, NimSurfaceRules.makeOverworldRules());
        });
    }

    public static Supplier<CreativeModeTab> NATURAE_IMMERSUS_COMMON = CREATIVE_MODE_TABS.register(
            "naturae_immersus_common",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(NimItems.SALT_CRYSTALS_RED_ITEM.get()))
                    .title(Component.translatable("creativemodetab.naturae_immersus.naturae_immersus_common"))
                    .displayItems((parameters, output) -> {
                        output.accept(NimItems.SALT_CRYSTALS_RED_ITEM.get());
                        output.accept(NimItems.SALT_CRYSTALS_WHITE_ITEM.get());
                        output.accept(NimItems.SALT_CRYSTALS_GREY_ITEM.get());
                        output.accept(NimItems.PLACE_HOLDER_ITEM.get());
                    })
                    .build()
    );
}
