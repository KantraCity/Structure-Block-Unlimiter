package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class PlayerCompat {
    private PlayerCompat() {
    }

    public static ServerLevel serverLevel(ServerPlayer player) {
        return player.serverLevel();
    }
}
