package com.exam.pocdap.block;


import com.exam.pocdap.gui.menu.NotaryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class NotaryTable extends Block {


    public NotaryTable(Properties properties) {
        super(properties);
    }
    @Override
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos){
        return new SimpleMenuProvider((containerID,playerInventory,player)->
                new NotaryMenu(containerID,playerInventory), Component.translatable("gui.mcgnotar.notary_table"));
    }
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult){
        if(!level.isClientSide()) {
            MenuProvider menu = this.getMenuProvider(state, level, pos);
            if (menu != null) {
                player.openMenu(menu);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
