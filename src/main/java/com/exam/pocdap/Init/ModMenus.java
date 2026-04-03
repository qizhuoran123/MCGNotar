package com.exam.pocdap.Init;

import com.exam.pocdap.MCGNotar;
import com.exam.pocdap.gui.menu.NotaryMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
    public static  final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, MCGNotar.MODID);
    public static final DeferredHolder<MenuType<?>,MenuType<NotaryMenu>> NOTARY_MENU =
            MENUS.register("notary", ()-> new MenuType<NotaryMenu>(NotaryMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static void register(IEventBus eventBus){
        MENUS.register(eventBus);
    }
}
