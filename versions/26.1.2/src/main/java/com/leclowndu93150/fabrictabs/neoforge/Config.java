package com.leclowndu93150.fabrictabs.neoforge;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.EnumValue<Style> STYLE;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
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
