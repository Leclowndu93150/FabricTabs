package com.leclowndu93150.fabrictabs.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(FabricTabs.MODID)
public class FabricTabs {
    public static final String MODID = "fabrictabs";

    public FabricTabs(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ClientInit.register(modContainer);
        }
    }
}
