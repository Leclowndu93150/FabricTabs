package com.leclowndu93150.fabrictabs.mixin;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CreativeModeInventoryScreen.class)
public interface CreativeScreenAccessor {
    @Accessor("tabPage")
    static int fabrictabs$getTabPage() { throw new AssertionError(); }

    @Accessor("tabPage")
    static void fabrictabs$setTabPage(int value) { throw new AssertionError(); }

    @Accessor("maxPages")
    int fabrictabs$getMaxPages();
}
