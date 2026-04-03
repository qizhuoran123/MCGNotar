package com.exam.pocdap.Init;

import com.exam.pocdap.MCGNotar;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MCGNotar.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB =
            TABS.register("mcgnotar",()->CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup"+MCGNotar.MODID))
                    .icon(()->ModItem.NOTARY_TABLE.get().getDefaultInstance())
                    .displayItems(((itemDisplayParameters, output) ->
                    {
                        output.accept(ModItem.NOTARY_TABLE);
                    })).build());
    public static void register(IEventBus eventBus){
        TABS.register(eventBus);
    }
}

