package com.github.KantraCity.structure_block_unlimiter.fabric;

import com.github.KantraCity.structure_block_unlimiter.net.CustomSetStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.OpenStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.RequestStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ResizeStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ShiftStructureBlockPacket;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.KeyMapping;

public final class FabricCompat {
    private FabricCompat() {
    }

    public static void registerPayloadTypes() {
        PayloadTypeRegistry.playC2S().register(CustomSetStructureBlockPacket.TYPE, CustomSetStructureBlockPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(RequestStructureBlockGUIPacket.TYPE, RequestStructureBlockGUIPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ResizeStructureBlockPacket.TYPE, ResizeStructureBlockPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ShiftStructureBlockPacket.TYPE, ShiftStructureBlockPacket.STREAM_CODEC);
        PayloadTypeRegistry.playS2C().register(OpenStructureBlockGUIPacket.TYPE, OpenStructureBlockGUIPacket.STREAM_CODEC);
    }

    public static void registerKeyMapping(KeyMapping mapping) {
        KeyBindingHelper.registerKeyBinding(mapping);
    }
}
