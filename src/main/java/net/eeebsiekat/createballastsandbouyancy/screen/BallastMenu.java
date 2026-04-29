package net.eeebsiekat.createballastsandbouyancy.screen;

import net.eeebsiekat.createballastsandbouyancy.ModMenuTypes;
import net.eeebsiekat.createballastsandbouyancy.block.entity.BallastBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class BallastMenu extends AbstractContainerMenu {

       public final BallastBlockEntity blockEntity;
       private final ContainerData data;

       // Client-side constructor — called via network
       public BallastMenu(int containerId, Inventory inv, FriendlyByteBuf buf) {
              this(containerId, inv,
                      inv.player.level().getBlockEntity(buf.readBlockPos()),
                      new SimpleContainerData(3));
       }

       // Server-side constructor
       public BallastMenu(int containerId, Inventory inv, BlockEntity entity, ContainerData data) {
              super(ModMenuTypes.BALLAST_MENU.get(), containerId);
              this.blockEntity = (BallastBlockEntity) entity;
              this.data = data;
              data.set(0, blockEntity.getBallastLevel());
              data.set(1, blockEntity.getMinWeight());
              data.set(2, blockEntity.getMaxWeight());
              addDataSlots(data);
       }

       public int getBallastLevel() { return data.get(0); }
       public int getMinWeight()    { return data.get(1); }
       public int getMaxWeight()    { return data.get(2); }

       @Override
       public boolean stillValid(Player player) { return true; }

       @Override
       public ItemStack quickMoveStack(Player player, int index) { return ItemStack.EMPTY; }
}