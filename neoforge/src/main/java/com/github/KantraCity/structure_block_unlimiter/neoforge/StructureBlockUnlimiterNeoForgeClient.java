package com.github.KantraCity.structure_block_unlimiter.neoforge;

import com.github.KantraCity.structure_block_unlimiter.client.ClientEvents;
import com.github.KantraCity.structure_block_unlimiter.client.ClientPacketHandler;
import com.github.KantraCity.structure_block_unlimiter.client.KeyBindings;
import com.github.KantraCity.structure_block_unlimiter.net.OpenStructureBlockGUIPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class StructureBlockUnlimiterNeoForgeClient {
    private StructureBlockUnlimiterNeoForgeClient() {
    }

    public static void init(IEventBus modEventBus) {
        ClientEvents.init(NeoForgeClientCompat::sendToServer);
        modEventBus.addListener(StructureBlockUnlimiterNeoForgeClient::onRegisterKeyMappings);
        NeoForge.EVENT_BUS.addListener(StructureBlockUnlimiterNeoForgeClient::onClientTick);
    }

    public static void registerClientPayloads(PayloadRegistrar registrar) {
        registrar.playToClient(
                OpenStructureBlockGUIPacket.TYPE,
                OpenStructureBlockGUIPacket.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> ClientPacketHandler.handleOpenStructureBlockGui(payload))
        );
    }

    private static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        for (KeyMapping mapping : KeyBindings.all()) {
            event.register(mapping);
        }
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        ClientEvents.onClientTick(Minecraft.getInstance());
    }
}
