package com.github.KantraCity.structure_block_unlimiter.fabric;

import com.github.KantraCity.structure_block_unlimiter.PlatformBridge;
import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.net.CustomSetStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.RequestStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ResizeStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ShiftStructureBlockPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

import java.nio.file.Path;

public class StructureBlockUnlimiterFabric implements ModInitializer, PlatformBridge {
    @Override
    public void onInitialize() {
        StructureBlockUnlimiter.init(this);
        FabricCompat.registerPayloadTypes();

        ServerPlayNetworking.registerGlobalReceiver(CustomSetStructureBlockPacket.TYPE, (payload, context) ->
                context.server().execute(() -> CustomSetStructureBlockPacket.handle(payload, context.player())));

        ServerPlayNetworking.registerGlobalReceiver(RequestStructureBlockGUIPacket.TYPE, (payload, context) ->
                context.server().execute(() -> RequestStructureBlockGUIPacket.handle(payload, context.player())));

        ServerPlayNetworking.registerGlobalReceiver(ResizeStructureBlockPacket.TYPE, (payload, context) ->
                context.server().execute(() -> ResizeStructureBlockPacket.handle(payload, context.player())));

        ServerPlayNetworking.registerGlobalReceiver(ShiftStructureBlockPacket.TYPE, (payload, context) ->
                context.server().execute(() -> ShiftStructureBlockPacket.handle(payload, context.player())));
    }

    @Override
    public Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    @Override
    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        ServerPlayNetworking.send(player, payload);
    }
}
