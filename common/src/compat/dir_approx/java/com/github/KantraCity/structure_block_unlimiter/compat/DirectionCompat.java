package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.core.Direction;

public final class DirectionCompat {
    private DirectionCompat() {
    }

    public static Direction getNearest(double x, double y, double z) {
        return Direction.getApproximateNearest(x, y, z);
    }
}
