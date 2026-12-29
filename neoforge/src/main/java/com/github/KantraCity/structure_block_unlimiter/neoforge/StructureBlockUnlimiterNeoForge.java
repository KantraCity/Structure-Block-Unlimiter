package com.github.KantraCity.structure_block_unlimiter.neoforge;

import com.github.KantraCity.structure_block_unlimiter.PlatformBridge;
import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.net.CustomSetStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.OpenStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.RequestStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ResizeStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ShiftStructureBlockPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.nio.file.Path;

@Mod(StructureBlockUnlimiter.MOD_ID)
public class StructureBlockUnlimiterNeoForge implements PlatformBridge {
    public StructureBlockUnlimiterNeoForge(IEventBus modEventBus) {
        StructureBlockUnlimiter.init(this);
        modEventBus.addListener(this::onRegisterPayloads);

        if (NeoForgeEnvCompat.isClient()) {
            StructureBlockUnlimiterNeoForgeClient.init(modEventBus);
        }
    }

    private void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = NeoForgeRegistrarCompat.registrar(event);

        registrar.playToServer(
                CustomSetStructureBlockPacket.TYPE,
                CustomSetStructureBlockPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        CustomSetStructureBlockPacket.handle(payload, player);
                    }
                })
        );

        registrar.playToServer(
                RequestStructureBlockGUIPacket.TYPE,
                RequestStructureBlockGUIPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        RequestStructureBlockGUIPacket.handle(payload, player);
                    }
                })
        );

        registrar.playToServer(
                ResizeStructureBlockPacket.TYPE,
                ResizeStructureBlockPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        ResizeStructureBlockPacket.handle(payload, player);
                    }
                })
        );

        registrar.playToServer(
                ShiftStructureBlockPacket.TYPE,
                ShiftStructureBlockPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        ShiftStructureBlockPacket.handle(payload, player);
                    }
                })
        );

        if (NeoForgeEnvCompat.isClient()) {
            StructureBlockUnlimiterNeoForgeClient.registerClientPayloads(registrar);
        } else {
            registrar.playToClient(
                    OpenStructureBlockGUIPacket.TYPE,
                    OpenStructureBlockGUIPacket.STREAM_CODEC,
                    (payload, context) -> {
                    }
            );
        }
    }

    @Override
    public Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }
}
