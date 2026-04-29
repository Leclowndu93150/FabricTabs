package com.leclowndu93150.fabrictabs.forge;

import com.leclowndu93150.fabrictabs.mixin.CreativeScreenAccessor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;

public class PageButton extends Button {
    private final CreativeModeInventoryScreen screen;
    private final Direction direction;
    private final Style style;

    public PageButton(int x, int y, Direction direction, Style style, CreativeModeInventoryScreen screen) {
        super(x, y, style.width, 12, new TextComponent(direction == Direction.NEXT ? ">" : "<"),
                b -> {}, NO_TOOLTIP);
        this.screen = screen;
        this.direction = direction;
        this.style = style;
    }

    @Override
    public void onPress() {
        int max = ((CreativeScreenAccessor) screen).fabrictabs$getMaxPages();
        int cur = CreativeScreenAccessor.fabrictabs$getTabPage();
        int target = direction == Direction.NEXT
                ? Math.min(cur + 1, max)
                : Math.max(cur - 1, 0);
        if (target != cur) {
            CreativeScreenAccessor.fabrictabs$setTabPage(target);
        }
    }

    @Override
    public void renderButton(PoseStack pose, int mouseX, int mouseY, float delta) {
        int cur = CreativeScreenAccessor.fabrictabs$getTabPage();
        int max = ((CreativeScreenAccessor) screen).fabrictabs$getMaxPages();

        this.active = direction == Direction.NEXT ? cur < max : cur > 0;
        this.visible = max > 0;
        if (!this.visible) return;

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, style.texture);

        int u = active && this.isHoveredOrFocused() ? style.hoverU : 0;
        int v = active ? 0 : 12;
        this.blit(pose, this.x, this.y, u + (direction == Direction.NEXT ? style.width : 0), v, style.width, 12);

        if (this.isHoveredOrFocused()) {
            screen.renderTooltip(pose,
                    new TranslatableComponent("fabrictabs.gui.creativeTabPage", cur + 1, max + 1),
                    mouseX, mouseY);
        }
    }

    public enum Direction { NEXT, PREVIOUS }
}
