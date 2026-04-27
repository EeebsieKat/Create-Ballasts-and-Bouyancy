package net.eeebsiekat.createballastsandbouyancy;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CreateBallastsandBouyancy.MODID)
public class CreateBallastsandBouyancy {

    public static final String MODID = "createballastsandbouyancy";

    public CreateBallastsandBouyancy(IEventBus modEventBus) {

        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);


    }
}

