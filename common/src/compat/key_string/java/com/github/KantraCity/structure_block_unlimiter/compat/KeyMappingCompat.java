package com.github.KantraCity.structure_block_unlimiter.compat;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public final class KeyMappingCompat {
    private static final String CATEGORY = "key.categories.structure_block_unlimiter";

    private KeyMappingCompat() {
    }

    public static KeyMapping create(String name, InputConstants.Type type, int keyCode) {
        return new KeyMapping(name, type, keyCode, CATEGORY);
    }
}
