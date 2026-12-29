package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class ScreenCompat {
    private ScreenCompat() {
    }

    public static Screen current(Minecraft mc) {
        return mc.gui.screen();
    }

    public static void set(Minecraft mc, Screen screen) {
        mc.gui.setScreen(screen);
    }
}
