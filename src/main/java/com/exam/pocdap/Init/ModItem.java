package com.exam.pocdap.Init;

import com.exam.pocdap.MCGNotar;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItem {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MCGNotar.MODID);
    public static final DeferredItem<BlockItem> NOTARY_TABLE =
            ITEMS.register("notary_table",()-> new BlockItem(ModBlock.NOTARY_TABLE.get(), new Item.Properties()
                    .attributes(ItemAttributeModifiers.builder().build())));
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
