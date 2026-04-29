package net.eeebsiekat.createballastsandbouyancy.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.core.BlockPos;

public class ModPackets {

       public static void register(RegisterPayloadHandlersEvent event) {
              event.registrar("1")
                      .playBidirectional(
                              BallastUpdatePacket.TYPE,
                              BallastUpdatePacket.STREAM_CODEC,
                              BallastUpdatePacket::handle
                      );
       }

       public static void sendBallastUpdate(BlockPos pos, int min, int max) {
              PacketDistributor.sendToServer(new BallastUpdatePacket(pos, min, max));
       }
}