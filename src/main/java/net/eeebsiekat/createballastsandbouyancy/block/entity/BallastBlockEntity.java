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
       private int minWeight = 0;
       private int maxWeight = 100;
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
                     be.ballastLevel = Math.round(be.minWeight + (signal / 15f) * (be.maxWeight - be.minWeight));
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
              tag.putInt("MinWeight", minWeight);
              tag.putInt("MaxWeight", maxWeight);
       }

       @Override
       protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
              super.loadAdditional(tag, registries);
              ballastLevel = tag.getInt("BallastLevel");
              redstoneSignal = tag.getInt("RedstoneSignal");
              minWeight = tag.getInt("MinWeight");
              maxWeight = tag.getInt("MaxWeight");
       }

       public int getMinWeight() { return minWeight; }
       public int getMaxWeight() { return maxWeight; }

       public void setMinWeight(int v) {
              this.minWeight = Math.max(0, Math.min(v, maxWeight));
              setChanged();
       }
       public void setMaxWeight(int v) {
              this.maxWeight = Math.max(minWeight, Math.min(v, 100));
              setChanged();
       }
}