package net.eeebsiekat.createballastsandbouyancy;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.eeebsiekat.createballastsandbouyancy.block.BallastBlock;

import java.util.function.Supplier;

public class ModBlocks {

       public static final DeferredRegister<Block> BLOCKS =
               DeferredRegister.create(Registries.BLOCK, "createballastsandbouyancy");

       public static final DeferredRegister<Item> ITEMS =
               DeferredRegister.create(Registries.ITEM, "createballastsandbouyancy");

       public static final Supplier<BallastBlock> BALLAST_BLOCK =
               BLOCKS.register("ballast_block",
                       () -> new BallastBlock(BlockBehaviour.Properties.of()));

       public static final Supplier<Item> BALLAST_BLOCK_ITEM =
               ITEMS.register("ballast_block",
                       () -> new BlockItem(BALLAST_BLOCK.get(), new Item.Properties()));

       public static void register(IEventBus bus) {
              BLOCKS.register(bus);
              ITEMS.register(bus);
       }
}