package com.leclowndu93150.fabrictabs.forge;

import com.leclowndu93150.fabrictabs.mixin.CreativeScreenAccessor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FabricTabs.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ScreenEvents {

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof CreativeModeInventoryScreen screen)) return;

        var pages = ((CreativeScreenAccessor) screen).fabrictabs$pages();
        if (pages.size() <= 1) return;

        Button prev = null, next = null;
        for (GuiEventListener child : event.getListenersList()) {
            if (!(child instanceof Button b)) continue;
            if (b.getWidth() != 20 || b.getHeight() != 20) continue;
            String msg = b.getMessage().getString();
            if (msg.equals("<")) prev = b;
            else if (msg.equals(">")) next = b;
        }
        if (prev == null || next == null) return;

        int prevX = prev.getX();
        int prevY = prev.getY();

        event.removeListener(prev);
        event.removeListener(next);

        Style style = Config.style();
        int x = prevX + 171;
        int y = prevY + 54;

        event.addListener(new PageButton(x, y, PageButton.Direction.PREVIOUS, style, screen, () -> pages));
        event.addListener(new PageButton(x + style.width, y, PageButton.Direction.NEXT, style, screen, () -> pages));
    }
}
