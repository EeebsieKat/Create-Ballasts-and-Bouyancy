package net.eeebsiekat.createballastsandbouyancy;

import net.eeebsiekat.createballastsandbouyancy.block.entity.BallastBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

       public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
               DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "createballastsandbouyancy");

       public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BallastBlockEntity>> BALLAST_BE =
               BLOCK_ENTITIES.register("ballast_be", () ->
                       BlockEntityType.Builder.of(BallastBlockEntity::new,
                                       ModBlocks.BALLAST_BLOCK.get())
                               .build(null)
               );

       public static void register(IEventBus bus) {
              BLOCK_ENTITIES.register(bus);
       }
}