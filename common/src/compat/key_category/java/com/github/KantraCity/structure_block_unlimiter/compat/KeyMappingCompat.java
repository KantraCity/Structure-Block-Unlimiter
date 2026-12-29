package com.github.KantraCity.structure_block_unlimiter.compat;

import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public final class KeyMappingCompat {
    public static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "main"));

    private KeyMappingCompat() {
    }

    public static KeyMapping create(String name, InputConstants.Type type, int keyCode) {
        return new KeyMapping(name, type, keyCode, CATEGORY);
    }
}
