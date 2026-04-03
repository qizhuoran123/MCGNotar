package com.exam.pocdap.gui.screen;

import com.exam.pocdap.MCGNotar;
import com.exam.pocdap.gui.menu.NotaryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;




public class NotaryScreen extends AbstractContainerScreen<NotaryMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(MCGNotar.MODID,"textures/gui/notary.png");

    public NotaryScreen(NotaryMenu menu, Inventory inventory, Component title){
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }
    @Override
    protected void init(){
        super.init();
        int buttonX = this.leftPos + 110;
        int buttonY = this.topPos + 36;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.mcgnotar.notary_button_notarize"),
                button -> {
                    if(this.minecraft != null && this.minecraft.gameMode != null){
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId,0);
                    }
                }).bounds(buttonX,buttonY,50,20).build());
        buttonX = this.leftPos + 110;
        buttonY = this.topPos + 57;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.mcgnotar.notary_button_denotarize"),
                button -> {
                    if(this.minecraft != null && this.minecraft.gameMode != null){
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId,1);
                    }
                }).bounds(buttonX,buttonY,50,20).build());
    }
    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY){
        guiGraphics.blit(TEXTURE,this.leftPos,this.topPos,0,0,this.imageWidth,this.imageHeight);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick){
        this.renderBackground(guiGraphics,mouseX,mouseY,partialTick);
        super.render(guiGraphics,mouseX,mouseY,partialTick);
        this.renderTooltip(guiGraphics,mouseX,mouseY);
    }

}
