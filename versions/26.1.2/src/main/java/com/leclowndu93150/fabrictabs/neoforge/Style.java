package com.leclowndu93150.fabrictabs.neoforge;

import net.minecraft.resources.Identifier;

public enum Style {
    MODERN(Identifier.fromNamespaceAndPath("fabrictabs", "textures/gui/creative_buttons_modern.png"), 10, 20),
    OLD(Identifier.fromNamespaceAndPath("fabrictabs", "textures/gui/creative_buttons_old.png"), 11, 22);

    public final Identifier texture;
    public final int width;
    public final int hoverU;

    Style(Identifier texture, int width, int hoverU) {
        this.texture = texture;
        this.width = width;
        this.hoverU = hoverU;
    }
}
