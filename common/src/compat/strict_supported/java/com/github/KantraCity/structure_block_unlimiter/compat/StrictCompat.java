package com.github.KantraCity.structure_block_unlimiter.compat;

import net.minecraft.network.protocol.game.ServerboundSetStructureBlockPacket;
import net.minecraft.world.level.block.entity.StructureBlockEntity;

public final class StrictCompat {
    private StrictCompat() {
    }

    public static boolean isStrict(ServerboundSetStructureBlockPacket packet) {
        return packet.isStrict();
    }

    public static void setStrict(StructureBlockEntity sbe, boolean strict) {
        sbe.setStrict(strict);
    }
}
