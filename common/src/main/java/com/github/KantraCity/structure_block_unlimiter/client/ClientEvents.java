package com.github.KantraCity.structure_block_unlimiter.client;

import com.github.KantraCity.structure_block_unlimiter.compat.ScreenCompat;
import com.github.KantraCity.structure_block_unlimiter.net.RequestStructureBlockGUIPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ResizeStructureBlockPacket;
import com.github.KantraCity.structure_block_unlimiter.net.ShiftStructureBlockPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

public final class ClientEvents {
    private static ClientPlatformBridge clientPlatform;

    private ClientEvents() {
    }

    public static void init(ClientPlatformBridge bridge) {
        clientPlatform = bridge;
    }

    public static void onClientTick(Minecraft mc) {
        if (clientPlatform == null || mc.level == null || mc.player == null || ScreenCompat.current(mc) != null) {
            drainClicks();
            return;
        }
        if (ClientData.lastStructureBlockPos == null) {
            drainClicks();
            return;
        }

        int step = mc.player.isShiftKeyDown() ? 5 : 1;

        if (consumeSingleClick(KeyBindings.OPEN_LAST_STRUCTURE_BLOCK)) {
            clientPlatform.sendToServer(new RequestStructureBlockGUIPacket(ClientData.lastStructureBlockPos));
        } else if (consumeSingleClick(KeyBindings.INCREASE_GRID_IN_VIEW_DIRECTION)) {
            clientPlatform.sendToServer(new ResizeStructureBlockPacket(ClientData.lastStructureBlockPos, step));
        } else if (consumeSingleClick(KeyBindings.DECREASE_GRID_IN_VIEW_DIRECTION)) {
            clientPlatform.sendToServer(new ResizeStructureBlockPacket(ClientData.lastStructureBlockPos, -step));
        } else if (consumeSingleClick(KeyBindings.SHIFT_GRID_FORWARD)) {
            clientPlatform.sendToServer(new ShiftStructureBlockPacket(ClientData.lastStructureBlockPos, step));
        }
    }

    private static boolean consumeSingleClick(KeyMapping mapping) {
        if (!mapping.consumeClick()) {
            return false;
        }
        while (mapping.consumeClick()) {
            // Drain queued clicks so a single key press sends one packet
        }
        return true;
    }

    private static void drainClicks() {
        while (KeyBindings.OPEN_LAST_STRUCTURE_BLOCK.consumeClick()) {
        }
        while (KeyBindings.INCREASE_GRID_IN_VIEW_DIRECTION.consumeClick()) {
        }
        while (KeyBindings.DECREASE_GRID_IN_VIEW_DIRECTION.consumeClick()) {
        }
        while (KeyBindings.SHIFT_GRID_FORWARD.consumeClick()) {
        }
    }
}
