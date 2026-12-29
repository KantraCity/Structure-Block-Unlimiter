package com.github.KantraCity.structure_block_unlimiter.client;

import com.github.KantraCity.structure_block_unlimiter.compat.InputCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.KeyMappingCompat;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

import java.util.List;

public final class KeyBindings {
    public static final KeyMapping OPEN_LAST_STRUCTURE_BLOCK = KeyMappingCompat.create(
            "key.structure_block_unlimiter.open_last_structure_block",
            InputCompat.keyboardType(),
            InputConstants.KEY_G
    );

    public static final KeyMapping INCREASE_GRID_IN_VIEW_DIRECTION = KeyMappingCompat.create(
            "key.structure_block_unlimiter.increase_grid",
            InputCompat.keyboardType(),
            InputConstants.KEY_UP
    );

    public static final KeyMapping DECREASE_GRID_IN_VIEW_DIRECTION = KeyMappingCompat.create(
            "key.structure_block_unlimiter.decrease_grid",
            InputCompat.keyboardType(),
            InputConstants.KEY_DOWN
    );

    public static final KeyMapping SHIFT_GRID_FORWARD = KeyMappingCompat.create(
            "key.structure_block_unlimiter.shift_grid_forward",
            InputCompat.keyboardType(),
            InputConstants.KEY_V
    );

    public static List<KeyMapping> all() {
        return List.of(
                OPEN_LAST_STRUCTURE_BLOCK,
                INCREASE_GRID_IN_VIEW_DIRECTION,
                DECREASE_GRID_IN_VIEW_DIRECTION,
                SHIFT_GRID_FORWARD
        );
    }

    private KeyBindings() {
    }
}
