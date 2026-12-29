package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class MessageCompat {
    private MessageCompat() {
    }

    public static void sendSystem(ServerPlayer player, Component message) {
        player.displayClientMessage(message, false);
    }
}
