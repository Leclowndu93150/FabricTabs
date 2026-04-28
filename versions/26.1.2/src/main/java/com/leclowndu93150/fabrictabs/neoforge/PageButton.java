package com.leclowndu93150.fabrictabs.neoforge;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.gui.CreativeTabsScreenPage;

import java.util.List;
import java.util.function.Supplier;

public class PageButton extends Button {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("fabrictabs", "textures/gui/creative_buttons.png");

    private final CreativeModeInventoryScreen screen;
    private final Direction direction;
    private final Supplier<List<CreativeTabsScreenPage>> pagesSupplier;

    public PageButton(int x, int y, Direction direction, CreativeModeInventoryScreen screen, Supplier<List<CreativeTabsScreenPage>> pagesSupplier) {
        super(x, y, 11, 12, Component.literal(direction == Direction.NEXT ? ">" : "<"), b -> {}, DEFAULT_NARRATION);
        this.screen = screen;
        this.direction = direction;
        this.pagesSupplier = pagesSupplier;
    }

    private int currentIndex() {
        return pagesSupplier.get().indexOf(screen.getCurrentPage());
    }

    @Override
    public void onPress(net.minecraft.client.input.InputWithModifiers input) {
        List<CreativeTabsScreenPage> pages = pagesSupplier.get();
        int idx = currentIndex();
        int target = direction == Direction.NEXT
                ? Math.min(idx + 1, pages.size() - 1)
                : Math.max(idx - 1, 0);
        if (target != idx) {
            screen.setCurrentPage(pages.get(target));
        }
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        List<CreativeTabsScreenPage> pages = pagesSupplier.get();
        int idx = currentIndex();

        this.active = direction == Direction.NEXT ? idx + 1 < pages.size() : idx > 0;
        this.visible = pages.size() > 1;
        if (!this.visible) return;

        int u = active && this.isHovered() ? 22 : 0;
        int v = active ? 0 : 12;
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, this.getX(), this.getY(),
                u + (direction == Direction.NEXT ? 11 : 0), v, 11, 12, 256, 256);

        if (this.isHovered()) {
            graphics.setTooltipForNextFrame(
                    Component.translatable("fabrictabs.gui.creativeTabPage", idx + 1, pages.size()),
                    mouseX, mouseY
            );
        }
    }

    public enum Direction { NEXT, PREVIOUS }
}
