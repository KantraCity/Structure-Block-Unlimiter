package com.github.KantraCity.structure_block_unlimiter.compat;

import com.mojang.blaze3d.platform.InputConstants;

public final class InputCompat {
    private InputCompat() {
    }

    public static InputConstants.Type keyboardType() {
        return InputConstants.Type.KEYBOARD;
    }
}
