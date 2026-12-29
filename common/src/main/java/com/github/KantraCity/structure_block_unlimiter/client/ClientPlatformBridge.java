package com.github.KantraCity.structure_block_unlimiter.client;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public interface ClientPlatformBridge {
    void sendToServer(CustomPacketPayload payload);
}
