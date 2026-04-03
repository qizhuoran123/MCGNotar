package com.exam.pocdap.Init;

import com.exam.pocdap.MCGNotar;
import com.exam.pocdap.block.NotaryTable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlock {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MCGNotar.MODID);
    public static final DeferredBlock<Block> NOTARY_TABLE =
            BLOCKS.register("notary_table",()-> new NotaryTable(BlockBehaviour.Properties.of()
                    .strength(2.5f).sound(SoundType.WOOD).mapColor(MapColor.COLOR_BROWN)));
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
