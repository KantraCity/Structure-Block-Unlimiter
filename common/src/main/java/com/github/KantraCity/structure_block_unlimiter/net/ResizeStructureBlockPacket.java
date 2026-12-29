package com.github.KantraCity.structure_block_unlimiter.net;

import com.github.KantraCity.structure_block_unlimiter.ModConfig;
import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.compat.DirectionCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.IdCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.PlayerCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;
import net.minecraft.world.phys.Vec3;

public record ResizeStructureBlockPacket(BlockPos pos, int amount) implements CustomPacketPayload {
    public static final Type<ResizeStructureBlockPacket> TYPE =
            new Type<>(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "resize_structure_block"));

    public static final StreamCodec<FriendlyByteBuf, ResizeStructureBlockPacket> STREAM_CODEC =
            StreamCodec.of(ResizeStructureBlockPacket::write, ResizeStructureBlockPacket::read);

    public static void write(FriendlyByteBuf buf, ResizeStructureBlockPacket packet) {
        buf.writeBlockPos(packet.pos);
        buf.writeInt(packet.amount);
    }

    public static ResizeStructureBlockPacket read(FriendlyByteBuf buf) {
        return new ResizeStructureBlockPacket(buf.readBlockPos(), buf.readInt());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(ResizeStructureBlockPacket msg, ServerPlayer player) {
        if (player == null || !player.canUseGameMasterBlocks()) {
            return;
        }

        ServerLevel level = PlayerCompat.serverLevel(player);
        BlockEntity be = level.getBlockEntity(msg.pos());
        if (!(be instanceof StructureBlockEntity sbe)) {
            return;
        }

        Vec3 lookVec = player.getLookAngle();
        Direction hitSide = DirectionCompat.getNearest(lookVec.x, lookVec.y, lookVec.z);

        int amount = msg.amount();
        int maxSize = ModConfig.getMaxStructureSize();
        BlockPos currentPos = sbe.getStructurePos();
        Vec3i currentSize = sbe.getStructureSize();

        BlockPos newPos = currentPos;
        Vec3i newSize = currentSize;

        switch (hitSide) {
            case EAST -> newSize = new Vec3i(currentSize.getX() + amount, currentSize.getY(), currentSize.getZ());
            case UP -> newSize = new Vec3i(currentSize.getX(), currentSize.getY() + amount, currentSize.getZ());
            case SOUTH -> newSize = new Vec3i(currentSize.getX(), currentSize.getY(), currentSize.getZ() + amount);
            case WEST -> {
                newPos = new BlockPos(currentPos.getX() - amount, currentPos.getY(), currentPos.getZ());
                newSize = new Vec3i(currentSize.getX() + amount, currentSize.getY(), currentSize.getZ());
            }
            case DOWN -> {
                newPos = new BlockPos(currentPos.getX(), currentPos.getY() - amount, currentPos.getZ());
                newSize = new Vec3i(currentSize.getX(), currentSize.getY() + amount, currentSize.getZ());
            }
            case NORTH -> {
                newPos = new BlockPos(currentPos.getX(), currentPos.getY(), currentPos.getZ() - amount);
                newSize = new Vec3i(currentSize.getX(), currentSize.getY(), currentSize.getZ() + amount);
            }
        }

        if (newSize.getX() < 1 || newSize.getY() < 1 || newSize.getZ() < 1) {
            return;
        }
        if (newSize.getX() > maxSize || newSize.getY() > maxSize || newSize.getZ() > maxSize) {
            return;
        }
        if (Math.abs(newPos.getX()) > maxSize || Math.abs(newPos.getY()) > maxSize || Math.abs(newPos.getZ()) > maxSize) {
            return;
        }

        sbe.setStructurePos(newPos);
        sbe.setStructureSize(newSize);
        sbe.setChanged();
        level.sendBlockUpdated(msg.pos(), sbe.getBlockState(), sbe.getBlockState(), 3);
    }
}
