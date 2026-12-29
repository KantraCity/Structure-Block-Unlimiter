package com.github.KantraCity.structure_block_unlimiter.net;

import com.github.KantraCity.structure_block_unlimiter.ModConfig;
import com.github.KantraCity.structure_block_unlimiter.StructureBlockUnlimiter;
import com.github.KantraCity.structure_block_unlimiter.compat.IdCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.MessageCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.PlayerCompat;
import com.github.KantraCity.structure_block_unlimiter.compat.StrictCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;
import net.minecraft.world.level.block.state.properties.StructureMode;

public record CustomSetStructureBlockPacket(
        BlockPos pos,
        StructureBlockEntity.UpdateType updateType,
        StructureMode mode,
        String name,
        BlockPos offset,
        Vec3i size,
        Mirror mirror,
        Rotation rotation,
        String data,
        boolean ignoreEntities,
        boolean strict,
        boolean showAir,
        boolean showBoundingBox,
        float integrity,
        long seed
) implements CustomPacketPayload {

    public static final Type<CustomSetStructureBlockPacket> TYPE =
            new Type<>(IdCompat.of(StructureBlockUnlimiter.MOD_ID, "set_structure_block"));

    public static final StreamCodec<FriendlyByteBuf, CustomSetStructureBlockPacket> STREAM_CODEC =
            StreamCodec.of(CustomSetStructureBlockPacket::write, CustomSetStructureBlockPacket::read);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private static void write(FriendlyByteBuf buf, CustomSetStructureBlockPacket packet) {
        buf.writeBlockPos(packet.pos());
        buf.writeEnum(packet.updateType());
        buf.writeEnum(packet.mode());
        buf.writeUtf(packet.name());
        buf.writeInt(packet.offset().getX());
        buf.writeInt(packet.offset().getY());
        buf.writeInt(packet.offset().getZ());
        buf.writeInt(packet.size().getX());
        buf.writeInt(packet.size().getY());
        buf.writeInt(packet.size().getZ());
        buf.writeEnum(packet.mirror());
        buf.writeEnum(packet.rotation());
        buf.writeUtf(packet.data());
        buf.writeBoolean(packet.ignoreEntities());
        buf.writeBoolean(packet.strict());
        buf.writeBoolean(packet.showAir());
        buf.writeBoolean(packet.showBoundingBox());
        buf.writeFloat(packet.integrity());
        buf.writeVarLong(packet.seed());
    }

    private static CustomSetStructureBlockPacket read(FriendlyByteBuf buf) {
        return new CustomSetStructureBlockPacket(
                buf.readBlockPos(),
                buf.readEnum(StructureBlockEntity.UpdateType.class),
                buf.readEnum(StructureMode.class),
                buf.readUtf(),
                new BlockPos(buf.readInt(), buf.readInt(), buf.readInt()),
                new Vec3i(buf.readInt(), buf.readInt(), buf.readInt()),
                buf.readEnum(Mirror.class),
                buf.readEnum(Rotation.class),
                buf.readUtf(128),
                buf.readBoolean(),
                buf.readBoolean(),
                buf.readBoolean(),
                buf.readBoolean(),
                buf.readFloat(),
                buf.readVarLong()
        );
    }

    public static void handle(CustomSetStructureBlockPacket packet, ServerPlayer player) {
        if (player == null || !player.canUseGameMasterBlocks()) {
            return;
        }

        ServerLevel level = PlayerCompat.serverLevel(player);
        BlockPos pos = packet.pos();
        BlockEntity be = level.getBlockEntity(pos);

        if (!(be instanceof StructureBlockEntity sbe)) {
            return;
        }

        int maxSize = ModConfig.getMaxStructureSize();
        BlockPos clampedOffset = new BlockPos(
                Mth.clamp(packet.offset().getX(), -maxSize, maxSize),
                Mth.clamp(packet.offset().getY(), -maxSize, maxSize),
                Mth.clamp(packet.offset().getZ(), -maxSize, maxSize)
        );
        Vec3i clampedSize = new Vec3i(
                Mth.clamp(packet.size().getX(), 0, maxSize),
                Mth.clamp(packet.size().getY(), 0, maxSize),
                Mth.clamp(packet.size().getZ(), 0, maxSize)
        );

        sbe.setMode(packet.mode());
        sbe.setStructureName(packet.name());
        sbe.setStructurePos(clampedOffset);
        sbe.setStructureSize(clampedSize);
        sbe.setMirror(packet.mirror());
        sbe.setRotation(packet.rotation());
        sbe.setMetaData(packet.data());
        sbe.setIgnoreEntities(packet.ignoreEntities());
        StrictCompat.setStrict(sbe, packet.strict());
        sbe.setShowAir(packet.showAir());
        sbe.setShowBoundingBox(packet.showBoundingBox());
        sbe.setIntegrity(Mth.clamp(packet.integrity(), 0.0F, 1.0F));
        sbe.setSeed(packet.seed());

        if (sbe.hasStructureName()) {
            String structureName = sbe.getStructureName();
            switch (packet.updateType()) {
                case SAVE_AREA -> {
                    if (sbe.saveStructure()) {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.save_success", structureName));
                    } else {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.save_failure", structureName));
                    }
                }
                case LOAD_AREA -> {
                    if (!sbe.isStructureLoadable()) {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.load_not_found", structureName));
                    } else if (sbe.placeStructureIfSameSize(level)) {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.load_success", structureName));
                    } else {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.load_prepare", structureName));
                    }
                }
                case SCAN_AREA -> {
                    if (sbe.detectSize()) {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.size_success", structureName));
                    } else {
                        MessageCompat.sendSystem(player, Component.translatable("structure_block.size_failure"));
                    }
                }
                case UPDATE_DATA -> {
                }
            }
        } else {
            MessageCompat.sendSystem(player, Component.translatable("structure_block.invalid_structure_name", packet.name()));
        }

        sbe.setChanged();
        level.sendBlockUpdated(pos, sbe.getBlockState(), sbe.getBlockState(), 3);
    }
}
