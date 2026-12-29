package com.github.KantraCity.structure_block_unlimiter.net;

import com.github.KantraCity.structure_block_unlimiter.ModConfig;
import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.compat.DirectionCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.IdCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.PlayerCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;
import net.minecraft.world.phys.Vec3;

public record ShiftStructureBlockPacket(BlockPos pos, int amount) implements CustomPacketPayload {
    public static final Type<ShiftStructureBlockPacket> TYPE =
            new Type<>(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "shift_structure_block"));

    public static final StreamCodec<FriendlyByteBuf, ShiftStructureBlockPacket> STREAM_CODEC =
            StreamCodec.of(ShiftStructureBlockPacket::write, ShiftStructureBlockPacket::read);

    public static void write(FriendlyByteBuf buf, ShiftStructureBlockPacket packet) {
        buf.writeBlockPos(packet.pos);
        buf.writeInt(packet.amount);
    }

    public static ShiftStructureBlockPacket read(FriendlyByteBuf buf) {
        return new ShiftStructureBlockPacket(buf.readBlockPos(), buf.readInt());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(ShiftStructureBlockPacket msg, ServerPlayer player) {
        if (player == null || !player.canUseGameMasterBlocks()) {
            return;
        }

        ServerLevel level = PlayerCompat.serverLevel(player);
        BlockEntity be = level.getBlockEntity(msg.pos());
        if (!(be instanceof StructureBlockEntity sbe)) {
            return;
        }

        Vec3 lookVec = player.getLookAngle();
        Direction direction = DirectionCompat.getNearest(lookVec.x, lookVec.y, lookVec.z);

        int maxSize = ModConfig.getMaxStructureSize();
        BlockPos newPos = sbe.getStructurePos().relative(direction, msg.amount());
        if (Math.abs(newPos.getX()) > maxSize || Math.abs(newPos.getY()) > maxSize || Math.abs(newPos.getZ()) > maxSize) {
            return;
        }

        sbe.setStructurePos(newPos);
        sbe.setChanged();
        level.sendBlockUpdated(msg.pos(), sbe.getBlockState(), sbe.getBlockState(), 3);
    }
}
