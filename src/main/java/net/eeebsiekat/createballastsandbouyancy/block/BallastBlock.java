package net.eeebsiekat.createballastsandbouyancy.block;

import com.mojang.serialization.MapCodec;
import net.eeebsiekat.createballastsandbouyancy.ModBlockEntities;
import net.eeebsiekat.createballastsandbouyancy.block.entity.BallastBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.Nullable;

public class BallastBlock extends BaseEntityBlock {

       public static final IntegerProperty LEVEL =
               IntegerProperty.create("level", 0, 15);

       public static final MapCodec<BallastBlock> CODEC =
               simpleCodec(BallastBlock::new);

       @Override
       public MapCodec<BallastBlock> codec() {
              return CODEC;
       }

       public BallastBlock(Properties properties) {
              super(properties);

              // default state MUST be set or everything breaks silently
              this.registerDefaultState(
                      this.stateDefinition.any().setValue(LEVEL, 0)
              );
       }

       @Override
       protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
              builder.add(LEVEL);
       }

       @Override
       public RenderShape getRenderShape(BlockState state) {
              return RenderShape.MODEL;
       }

       @Nullable
       @Override
       public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
              return new BallastBlockEntity(pos, state);
       }

       @Nullable
       @Override
       public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
               Level level, BlockState state, BlockEntityType<T> type) {

              return createTickerHelper(
                      type,
                      ModBlockEntities.BALLAST_BE.get(),
                      BallastBlockEntity::tick
              );
       }

       @Override
       public void neighborChanged(BlockState state, Level level, BlockPos pos,
                                   net.minecraft.world.level.block.Block block,
                                   BlockPos fromPos, boolean isMoving) {

              super.neighborChanged(state, level, pos, block, fromPos, isMoving);

              if (!level.isClientSide && level.getBlockEntity(pos) instanceof BallastBlockEntity be) {
                     BallastBlockEntity.tick(level, pos, level.getBlockState(pos), be);
              }
       }

       @Override
       public net.minecraft.world.InteractionResult useWithoutItem(
               BlockState state, Level level, BlockPos pos,
               net.minecraft.world.entity.player.Player player,
               net.minecraft.world.phys.BlockHitResult hit) {

              if (!level.isClientSide) {
                     if (level.getBlockEntity(pos) instanceof BallastBlockEntity be) {
                            player.openMenu(new net.minecraft.world.SimpleMenuProvider(
                                    (id, inv, p) -> new net.eeebsiekat.createballastsandbouyancy.screen.BallastMenu(
                                            id, inv, be, new net.minecraft.world.inventory.SimpleContainerData(3)),
                                    net.minecraft.network.chat.Component.translatable(
                                            "block.createballastsandbouyancy.ballast_block")
                            ), buf -> buf.writeBlockPos(pos));
                     }
              }
              return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
       }
}