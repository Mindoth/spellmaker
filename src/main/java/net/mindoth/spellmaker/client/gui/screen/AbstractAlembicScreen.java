package net.mindoth.spellmaker.client.gui.screen;

import net.mindoth.spellmaker.client.gui.menu.AlembicMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public abstract class AbstractAlembicScreen<T extends AlembicMenu> extends AbstractContainerScreen<T> {

    private final ResourceLocation texture;
    private final ResourceLocation litProgressSprite;
    private final ResourceLocation burnProgressSprite;

    public AbstractAlembicScreen(T menu, Inventory playerInventory, Component title, ResourceLocation texture, ResourceLocation listProgressSprite, ResourceLocation burnProgressSprite) {
        super(menu, playerInventory, title);
        this.texture = texture;
        this.litProgressSprite = listProgressSprite;
        this.burnProgressSprite = burnProgressSprite;
    }

    @Override
    public void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        this.renderTooltip(pGuiGraphics, pMouseX, pMouseY);
    }

    @Override
    public void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int i = this.leftPos;
        int j = this.topPos;
        guiGraphics.blit(this.texture, i, j, 0, 0, this.imageWidth, this.imageHeight);

        int burnProgressWidth;
        if ( this.menu.isLit() ) {
            burnProgressWidth = Mth.ceil(this.menu.getLitProgress() * 13.0F) + 1;
            guiGraphics.blit(this.litProgressSprite, i + 56 , j + 36 + 14 - burnProgressWidth, 0, 14 - burnProgressWidth,
                    14, burnProgressWidth, 14, 14);
        }

        burnProgressWidth = Mth.ceil(this.menu.getBurnProgress() * 24.0F);
        guiGraphics.blit(this.burnProgressSprite, i + 79, j + 34, 0, 0,
                burnProgressWidth, 16, 24, 16);
    }
}
