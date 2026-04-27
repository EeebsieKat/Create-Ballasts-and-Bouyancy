package net.eeebsiekat.createballastsandbouyancy.events;

import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = "createballastsandbouyancy")
public class ContraptionBouyancyHandler {

       @SubscribeEvent
       public static void onEntityTick(EntityTickEvent.Post event) {

              if (!(event.getEntity() instanceof AbstractContraptionEntity ce)) return;

              Contraption contraption = ce.getContraption();
              if (contraption == null) return;

              int totalBallast = 0;
              int ballastCount = 0;

              for (var blockInfo : contraption.getBlocks().values()) {

                     var tag = blockInfo.nbt();
                     if (tag == null) continue;

                     // Detect your ballast blocks
                     if (tag.contains("BallastLevel")) {
                            totalBallast += tag.getInt("BallastLevel");
                            ballastCount++;
                     }
              }

              if (ballastCount == 0) return;

              float averageBallast = totalBallast / (float) ballastCount;

              float buoyancyForce = 0.05f - (averageBallast / 100f) * 0.10f;

              if (ce.isInWater() || ce.isUnderWater()) {
                     var vel = ce.getDeltaMovement();
                     ce.setDeltaMovement(vel.x, vel.y + buoyancyForce, vel.z);
              }
       }
}