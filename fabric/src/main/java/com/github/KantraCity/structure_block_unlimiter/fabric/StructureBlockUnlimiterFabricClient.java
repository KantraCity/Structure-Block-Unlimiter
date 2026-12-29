package com.github.KantraCity.structure_block_unlimiter.fabric;

import com.github.KantraCity.structure_block_unlimiter.client.ClientEvents;
import com.github.KantraCity.structure_block_unlimiter.client.ClientPacketHandler;
import com.github.KantraCity.structure_block_unlimiter.client.KeyBindings;
import com.github.KantraCity.structure_block_unlimiter.net.OpenStructureBlockGUIPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;

public class StructureBlockUnlimiterFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (KeyMapping mapping : KeyBindings.all()) {
            FabricCompat.registerKeyMapping(mapping);
        }

        ClientEvents.init(ClientPlayNetworking::send);
        ClientTickEvents.END_CLIENT_TICK.register(ClientEvents::onClientTick);

        ClientPlayNetworking.registerGlobalReceiver(OpenStructureBlockGUIPacket.TYPE, (payload, context) ->
                context.client().execute(() -> ClientPacketHandler.handleOpenStructureBlockGui(payload)));
    }
}
