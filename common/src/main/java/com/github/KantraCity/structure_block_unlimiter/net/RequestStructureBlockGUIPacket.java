package com.github.KantraCity.structure_block_unlimiter.net;

import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.compat.IdCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.PlayerCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;

public record RequestStructureBlockGUIPacket(BlockPos pos) implements CustomPacketPayload {
    public static final Type<RequestStructureBlockGUIPacket> TYPE =
            new Type<>(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "req_structure_block_gui"));

    public static final StreamCodec<FriendlyByteBuf, RequestStructureBlockGUIPacket> STREAM_CODEC =
            StreamCodec.of(RequestStructureBlockGUIPacket::write, RequestStructureBlockGUIPacket::read);

    public static void write(FriendlyByteBuf buf, RequestStructureBlockGUIPacket packet) {
        buf.writeBlockPos(packet.pos);
    }

    public static RequestStructureBlockGUIPacket read(FriendlyByteBuf buf) {
        return new RequestStructureBlockGUIPacket(buf.readBlockPos());
    }

    public static void handle(RequestStructureBlockGUIPacket packet, ServerPlayer player) {
        if (player == null || !player.canUseGameMasterBlocks()) {
            return;
        }
        BlockPos pos = packet.pos();
        BlockEntity be = PlayerCompat.serverLevel(player).getBlockEntity(pos);
        if (be instanceof StructureBlockEntity) {
            StructureBlockUnlimiter.platform().sendToPlayer(player, new OpenStructureBlockGUIPacket(pos));
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
