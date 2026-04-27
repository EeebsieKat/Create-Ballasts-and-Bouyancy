package net.eeebsiekat.createballastsandbouyancy.client;

import net.eeebsiekat.createballastsandbouyancy.block.BallastBlock;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.world.level.block.state.BlockState;

public class ModBlockColors {

       public static final BlockColor BALLAST_COLOR = (state, level, pos, tintIndex) -> {

              if (tintIndex != 0) return -1;

              int levelVal = state.getValue(BallastBlock.LEVEL); // 0–15

              float intensity = levelVal / 15f;

              int red = (int)(255 * intensity);
              int green = (int)(40 * (1 - intensity));
              int blue = (int)(40 * (1 - intensity));

              return (red << 16) | (green << 8) | blue;
       };
}