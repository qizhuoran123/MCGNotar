package com.exam.pocdap.gui.menu;

import com.exam.pocdap.Init.ModMenus;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;


public class NotaryMenu extends AbstractContainerMenu {
    private Container container = new SimpleContainer(1);

    public NotaryMenu(int containerID, Inventory playerInventory){
        super(ModMenus.NOTARY_MENU.get(), containerID);
        this.addSlot(new Slot(this.container, 0, 65, 46));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInventory, k, 8 + k * 18, 142));
        }
    }
    @Override
    public boolean clickMenuButton(@NotNull Player player, int buttonID){
        ItemStack target = this.container.getItem(0);
        if(buttonID == 0){
            if (target.isEmpty())
                return false;
            String notarier = player.getName().getString();
            List<Component> loreLines = new ArrayList<>();
            loreLines.add(Component.literal("")); // 加一个空行作为分隔
            loreLines.add(Component.literal("⚖ ========== 公证认证 ==========").withStyle(ChatFormatting.GOLD));
            loreLines.add(Component.literal("公证人: ").withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(notarier).withStyle(ChatFormatting.GREEN)));
            loreLines.add(Component.literal("此物件已在公证所登记造册，").withStyle(ChatFormatting.GRAY));
            loreLines.add(Component.literal("持有者须对其流向与关系负责。").withStyle(ChatFormatting.GRAY));
            loreLines.add(Component.literal("若非授权转移，此物可作失窃凭证。").withStyle(ChatFormatting.GRAY));
            loreLines.add(Component.literal("==============================").withStyle(ChatFormatting.GOLD));
            ItemLore existingLore = target.getOrDefault(DataComponents.LORE, ItemLore.EMPTY);
            List<Component> newLoreList = new ArrayList<>(existingLore.lines());
            newLoreList.addAll(loreLines);
            target.set(DataComponents.LORE, new ItemLore(newLoreList));
            MinecraftServer server = player.getServer();
            if (server != null) {
                Component broadcastMsg = Component.literal("【公证所广播】 ")
                        .withStyle(ChatFormatting.YELLOW, ChatFormatting.BOLD)
                        .append(Component.literal("玩家 ").withStyle(ChatFormatting.WHITE))
                        .append(Component.literal(notarier).withStyle(ChatFormatting.GREEN))
                        .append(Component.literal(" 刚刚成功公证了一件物品！").withStyle(ChatFormatting.WHITE));
                server.getPlayerList().broadcastSystemMessage(broadcastMsg, false);
            }
            this.container.setChanged();
            return true;
        } else if (buttonID == 1) {
            ItemLore existingLore = target.getOrDefault(DataComponents.LORE, ItemLore.EMPTY);
            if (existingLore.lines().isEmpty()) {
                return false;
            }
            List<Component> currentLines = new ArrayList<>(existingLore.lines());
            List<Component> keptLines = new ArrayList<>();
            boolean inNotaryBlock = false; // 标志位：当前是否正在遍历公证信息块
            boolean hasRemoved = false;    // 标志位：是否真的删除了东西（防止空跑）
            for (Component line : currentLines) {
                // .getString() 剥离掉颜色代码，只返回纯文本
                String rawText = line.getString();
                // 探测到开头
                if (rawText.contains("⚖ ========== 公证认证 ==========")) {
                    inNotaryBlock = true;
                    hasRemoved = true;
                    // 这个开头前面有一个空行
                    if (!keptLines.isEmpty() && keptLines.get(keptLines.size() - 1).getString().trim().isEmpty()) {
                        keptLines.remove(keptLines.size() - 1);
                    }
                    continue; // 跳过当前这行（不加入 keptLines）
                }
                if (inNotaryBlock) {
                    // 如果碰到了尾部，关闭“丢弃模式”，从下一行开始恢复保留
                    if (rawText.contains("==============================")) {
                        inNotaryBlock = false;
                    }
                    continue; // 中间的内容和尾部本身都跳过
                }
                keptLines.add(line);
            }
            if (hasRemoved) {
                if (keptLines.isEmpty()) {
                    // 细节优化：如果删完之后发现没别的 Lore 了，为了节省物品数据空间，直接把整个 LORE 组件移除
                    target.remove(DataComponents.LORE);
                } else {
                    // 如果还有别的 Lore，就把剩下的重新存回去
                    target.set(DataComponents.LORE, new ItemLore(keptLines));
                }
                this.container.setChanged();
                return true;
            }
        }
        return false;
    }
    @Override
    public void removed(Player player){
        super.removed(player);
        this.clearContainer(player, this.container);
    }
    @Override
    public boolean stillValid(Player player) {
        return true;
    }
    @Override
    public ItemStack quickMoveStack(Player player, int index){
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()){
            ItemStack shiftclicked = slot.getItem();
            itemStack = shiftclicked.copy();
            if(index==0){
                if(!this.moveItemStackTo(shiftclicked,1,37,true))
                    return ItemStack.EMPTY;
            }else if (this.slots.get(0).mayPlace(shiftclicked)) {
                if (!this.moveItemStackTo(shiftclicked, 0, 1, false))
                    return ItemStack.EMPTY;
            }
            if (shiftclicked.isEmpty())
                slot.setByPlayer(ItemStack.EMPTY);// 如果全移走了，把格子清空
            else slot.setChanged();                                         // 如果只移走了一部分，更新格子数据

            if (shiftclicked.getCount() == itemStack.getCount())
                return ItemStack.EMPTY;// 数量没变，说明根本没移过去，直接退出
            slot.onTake(player, itemStack);                                             // 触发“从格子中拿走物品”的特殊事件
        }
        return itemStack;
    }
}

