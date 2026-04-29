package com.leclowndu93150.fabrictabs.forge;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;

public class StyleConfigScreen extends Screen {
    private final Screen parent;

    public StyleConfigScreen(Screen parent) {
        super(new TranslatableComponent("fabrictabs.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 20;

        this.addRenderableWidget(CycleButton.builder((Style s) -> (Component) new TranslatableComponent("fabrictabs.config.style." + s.name()))
                .withValues(Style.values())
                .withInitialValue(Config.STYLE.get())
                .create(cx - 100, y, 200, 20,
                        new TranslatableComponent("fabrictabs.config.style"),
                        (btn, val) -> Config.STYLE.set(val)));

        this.addRenderableWidget(new Button(cx - 100, y + 30, 200, 20,
                new TranslatableComponent("gui.done"), b -> this.onClose()));
    }

    @Override
    public void render(PoseStack pose, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(pose);
        drawCenteredString(pose, this.font, this.title, this.width / 2, 20, 0xFFFFFF);
        super.render(pose, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        Config.SPEC.save();
        this.minecraft.setScreen(parent);
    }
}
