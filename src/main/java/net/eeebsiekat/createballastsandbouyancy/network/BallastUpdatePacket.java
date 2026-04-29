package net.eeebsiekat.createballastsandbouyancy.network;

import net.eeebsiekat.createballastsandbouyancy.block.entity.BallastBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record BallastUpdatePacket(BlockPos pos, int min, int max)
        implements CustomPacketPayload {

       public static final ResourceLocation ID =
               ResourceLocation.fromNamespaceAndPath("createballastsandbouyancy", "ballast_update");

       public static final CustomPacketPayload.Type<BallastUpdatePacket> TYPE =
               new CustomPacketPayload.Type<>(ID);

       public static final StreamCodec<FriendlyByteBuf, BallastUpdatePacket> STREAM_CODEC =
               StreamCodec.composite(
                       BlockPos.STREAM_CODEC,    BallastUpdatePacket::pos,
                       ByteBufCodecs.INT,        BallastUpdatePacket::min,
                       ByteBufCodecs.INT,        BallastUpdatePacket::max,
                       BallastUpdatePacket::new
               );

       @Override
       public Type<? extends CustomPacketPayload> type() {
              return TYPE;
       }

       // Called on the server when packet arrives
       public static void handle(BallastUpdatePacket packet, IPayloadContext ctx) {
              ctx.enqueueWork(() -> {
                     ServerPlayer player = (ServerPlayer) ctx.player();
                     if (player.level().getBlockEntity(packet.pos()) instanceof BallastBlockEntity be) {
                            be.setMinWeight(packet.min());
                            be.setMaxWeight(packet.max());
                     }
              });
       }
}