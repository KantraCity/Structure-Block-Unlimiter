package com.github.KantraCity.structure_block_unlimiter;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

import java.nio.file.Path;

public interface PlatformBridge {
    Path getConfigDir();

    void sendToPlayer(ServerPlayer player, CustomPacketPayload payload);
}
