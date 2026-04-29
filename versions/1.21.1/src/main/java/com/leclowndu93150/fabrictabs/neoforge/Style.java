package com.leclowndu93150.fabrictabs.neoforge;

import net.minecraft.resources.ResourceLocation;

public enum Style {
    MODERN(ResourceLocation.fromNamespaceAndPath("fabrictabs", "textures/gui/creative_buttons_modern.png"), 10, 20),
    OLD(ResourceLocation.fromNamespaceAndPath("fabrictabs", "textures/gui/creative_buttons_old.png"), 11, 22);

    public final ResourceLocation texture;
    public final int width;
    public final int hoverU;

    Style(ResourceLocation texture, int width, int hoverU) {
        this.texture = texture;
        this.width = width;
        this.hoverU = hoverU;
    }
}
