package com.github.KantraCity.structure_block_unlimiter.client;

import com.github.KantraCity.structure_block_unlimiter.compat.ScreenCompat;
import com.github.KantraCity.structure_block_unlimiter.net.OpenStructureBlockGUIPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.StructureBlockEditScreen;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;

public final class ClientPacketHandler {
    private ClientPacketHandler() {
    }

    public static void handleOpenStructureBlockGui(OpenStructureBlockGUIPacket packet) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }
        BlockEntity be = mc.level.getBlockEntity(packet.pos());
        if (be instanceof StructureBlockEntity sbe) {
            ScreenCompat.set(mc, new StructureBlockEditScreen(sbe));
        }
    }
}
