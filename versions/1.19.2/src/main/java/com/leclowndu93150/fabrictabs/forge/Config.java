package com.leclowndu93150.fabrictabs.forge;

import net.minecraftforge.common.ForgeConfigSpec;

public final class Config {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.EnumValue<Style> STYLE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        STYLE = builder
                .comment("Button style: MODERN (10x12, Fabric 1.21.11+) or OLD (11x12, Fabric 1.20.1).")
                .translation("fabrictabs.config.style")
                .defineEnum("style", Style.MODERN);
        SPEC = builder.build();
    }

    public static Style style() {
        return SPEC.isLoaded() ? STYLE.get() : Style.MODERN;
    }

    private Config() {}
}
