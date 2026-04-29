package net.eeebsiekat.createballastsandbouyancy;

import net.eeebsiekat.createballastsandbouyancy.screen.BallastMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {

       public static final DeferredRegister<MenuType<?>> MENUS =
               DeferredRegister.create(Registries.MENU, "createballastsandbouyancy");

       public static final DeferredHolder<MenuType<?>, MenuType<BallastMenu>> BALLAST_MENU =
               MENUS.register("ballast_menu",
                       () -> IMenuTypeExtension.create(BallastMenu::new));

       public static void register(IEventBus bus) {
              MENUS.register(bus);
       }
}