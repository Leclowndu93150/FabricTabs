package com.leclowndu93150.fabrictabs.neoforge;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(FabricTabs.MODID)
public class FabricTabs {
    public static final String MODID = "fabrictabs";

    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    static {
        if (!FMLEnvironment.production) {
            for (int i = 1; i <= 5; i++) {
                final int idx = i;
                TABS.register("dev_tab_" + i, () -> CreativeModeTab.builder()
                        .title(Component.literal("Dev Tab " + idx))
                        .icon(() -> Items.PAPER.getDefaultInstance())
                        .displayItems((params, output) -> output.accept(Items.PAPER))
                        .build());
            }
        }
    }

    public FabricTabs(IEventBus modEventBus, ModContainer modContainer) {
        TABS.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientInit.register(modContainer);
        }
    }
}
