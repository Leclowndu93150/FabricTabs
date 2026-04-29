package com.leclowndu93150.fabrictabs.forge;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class StyleConfigScreen extends Screen {
    private final Screen parent;

    public StyleConfigScreen(Screen parent) {
        super(Component.translatable("fabrictabs.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 20;

        this.addRenderableWidget(CycleButton.builder((Style s) -> Component.translatable("fabrictabs.config.style." + s.name()))
                .withValues(Style.values())
                .withInitialValue(Config.STYLE.get())
                .create(cx - 100, y, 200, 20,
                        Component.translatable("fabrictabs.config.style"),
                        (btn, val) -> Config.STYLE.set(val)));

        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> this.onClose())
                .bounds(cx - 100, y + 30, 200, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 20, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        Config.SPEC.save();
        this.minecraft.setScreen(parent);
    }
}
