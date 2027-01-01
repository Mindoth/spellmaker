package net.mindoth.spellmaker.client.gui.screen;

import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.capability.ClientMagickData;
import net.mindoth.spellmaker.config.ModClientConfig;
import net.mindoth.spellmaker.item.MagickItem;
import net.mindoth.spellmaker.item.armor.MagickArmorItem;
import net.mindoth.spellmaker.item.sigil.FishFormSigilItem;
import net.mindoth.spellmaker.item.weapon.StaffItem;
import net.mindoth.spellmaker.registries.ModAttributes;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class HudMana implements LayeredDraw.Layer {

    public static final HudMana OVERLAY = new HudMana();
    private static final Minecraft MINECRAFT = Minecraft.getInstance();

    private static final ResourceLocation MANA_EMPTY_BAR = ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "textures/gui/mana_empty_gem.png");
    private static final ResourceLocation MANA_FULL_BAR = ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "textures/gui/mana_full_gem.png");

    @Override
    public void render(GuiGraphics graphics, DeltaTracker pDeltaTracker) {
        Player player = MINECRAFT.player;
        if ( player == null ) return;
        if ( !shouldDisplayMana() ) return;
        double maxMana = player.getAttributeValue(ModAttributes.MANA_MAX);
        double currentMana = ClientMagickData.getCurrentMana();
        String mana = (int)currentMana + "/" + (int)maxMana;
        int posX = (MINECRAFT.getWindow().getGuiScaledWidth() / 2) + 10;
        int posY = MINECRAFT.getWindow().getGuiScaledHeight() - 49;
        if ( player.getVehicle() != null && player.getVehicle() instanceof LivingEntity mount
                && mount.getAttributes() != null && mount.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ) {
            double maxHealth = mount.getAttributeValue(Attributes.MAX_HEALTH);
            if ( maxHealth > 20.0D ) {
                int extraRows = Mth.ceil((maxHealth - 20.0D) / 20);
                posY -= 10 * extraRows;
            }
        }
        if ( player.getAirSupply() != player.getMaxAirSupply() || FishFormSigilItem.isFish(player) ) posY -= 10;
        double manaPercentage = currentMana / maxMana;
        int barPercentage = (int)(manaPercentage * 79.0D);
        int barWidth = Math.max(0, Math.min(barPercentage, 79));
        graphics.blit(MANA_EMPTY_BAR, posX, posY, 0, 0, 81, 9, 81, 9);
        graphics.blit(MANA_FULL_BAR, posX + 1, posY + 1, 0, 0, barWidth, 7, 79, 7);
        if ( ModClientConfig.SHOW_MANA_NUMBER_VALUE.get() ) graphics.drawString(MINECRAFT.font, mana, posX + 20, posY - 9, 8370139);
    }

    private static boolean shouldDisplayMana() {
        Player player = MINECRAFT.player;
        return !(player.isSpectator() || player.isCreative())
                && (ClientMagickData.getCurrentMana() < player.getAttributeValue(ModAttributes.MANA_MAX)
                || !StaffItem.getHeldCastingItem(player).isEmpty() || hasMagickEquipment(player));
    }

    public static boolean hasMagickEquipment(Player player) {
        for ( ItemStack slot : player.getArmorSlots() ) if ( slot.getItem() instanceof MagickItem ) return true;
        for ( ItemStack slot : player.getHandSlots() ) if ( slot.getItem() instanceof MagickItem ) return true;
        return false;
    }
}
