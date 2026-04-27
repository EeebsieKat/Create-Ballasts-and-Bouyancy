package net.eeebsiekat.createballastsandbouyancy;

import net.eeebsiekat.createballastsandbouyancy.block.BallastBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(
        modid = "createballastsandbouyancy",
        value = net.neoforged.api.distmarker.Dist.CLIENT
)
public class ClientEvents {

       @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {

           event.register((state, level, pos, tintIndex) -> {

                  // ONLY tint the glow layer
                  if (tintIndex != 0) {
                         return -1; // <- THIS is the fix (means "no tint at all")
                  }

                  int levelVal = state.getValue(BallastBlock.LEVEL);
                  float t = levelVal / 15f;

                  int r = (int)(255 * t);
                  int g = (int)(50 * (1 - t));
                  int b = (int)(50 * (1 - t));

                  return (r << 16) | (g << 8) | b;

           }, ModBlocks.BALLAST_BLOCK.get());
    }
}
