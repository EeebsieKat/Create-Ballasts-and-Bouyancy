package net.eeebsiekat.createballastsandbouyancy.block.entity;

import net.eeebsiekat.createballastsandbouyancy.block.BallastBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.eeebsiekat.createballastsandbouyancy.ModBlockEntities;

public class BallastBlockEntity extends BlockEntity {

       private int ballastLevel = 0;      // 0 = fully buoyant, 100 = fully sunk
       private int redstoneSignal = 0;    // 0–15

       public BallastBlockEntity(BlockPos pos, BlockState state) {
              super(ModBlockEntities.BALLAST_BE.get(), pos, state);
       }

       // Called every tick - put in your Block class via Level.tick
       public static void tick(Level level, BlockPos pos, BlockState state, BallastBlockEntity be) {
              if (level.isClientSide) return;

              int signal = level.getBestNeighborSignal(pos);

              int newLevel = signal; // 0–15 directly

              if (state.getValue(BallastBlock.LEVEL) != newLevel) {

                     level.setBlock(
                             pos,
                             state.setValue(BallastBlock.LEVEL, newLevel),
                             3
                     );
              }

              if (signal != be.redstoneSignal) {
                     be.redstoneSignal = signal;
                     be.ballastLevel = Math.round((signal / 15f) * 100f);
                     be.setChanged();
              }
       }

       public int getBallastLevel() { return ballastLevel; }
       public int getRedstoneSignal() { return redstoneSignal; }

       // --- NBT Save/Load ---
       @Override
       protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
              super.saveAdditional(tag, registries);
              tag.putInt("BallastLevel", ballastLevel);
              tag.putInt("RedstoneSignal", redstoneSignal);
       }

       @Override
       protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
              super.loadAdditional(tag, registries);
              ballastLevel = tag.getInt("BallastLevel");
              redstoneSignal = tag.getInt("RedstoneSignal");
       }
}