package com.github.KantraCity.structure_block_unlimiter.net;

import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.compat.IdCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record OpenStructureBlockGUIPacket(BlockPos pos) implements CustomPacketPayload {
    public static final Type<OpenStructureBlockGUIPacket> TYPE =
            new Type<>(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "open_structure_block_gui"));

    public static final StreamCodec<FriendlyByteBuf, OpenStructureBlockGUIPacket> STREAM_CODEC =
            StreamCodec.of(OpenStructureBlockGUIPacket::write, OpenStructureBlockGUIPacket::read);

    public static void write(FriendlyByteBuf buf, OpenStructureBlockGUIPacket packet) {
        buf.writeBlockPos(packet.pos);
    }

    public static OpenStructureBlockGUIPacket read(FriendlyByteBuf buf) {
        return new OpenStructureBlockGUIPacket(buf.readBlockPos());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
