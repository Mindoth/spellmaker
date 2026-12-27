package net.mindoth.spellmaker.item;

import com.google.common.collect.Lists;
import net.mindoth.spellmaker.item.armor.AttributeContainer;
import net.mindoth.spellmaker.item.armor.MagickArmorItem;
import net.mindoth.spellmaker.item.weapon.MagickWeaponItem;
import net.mindoth.spellmaker.registries.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface MagickItem {

    static AttributeContainer[] withMagickAttributes(int mana, int manaRegen, double discount, double selfPolymorphDuration) {
        return new AttributeContainer[] {
                new AttributeContainer(ModAttributes.MANA_MAX, mana, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(ModAttributes.MANA_REGENERATION, manaRegen, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(ModAttributes.MANA_COST_MULTIPLIER, discount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(ModAttributes.SELF_POLYMORPH_DURATION, selfPolymorphDuration, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
        };
    }

    static void repairEquipment(ServerLevel level, ServerPlayer player) {
        List<EquipmentSlot> list = getSlotList(player);
        if ( list.isEmpty() ) return;
        int index = player.getRandom().nextInt(0, list.size());
        EquipmentSlot slot = list.get(index);
        ItemStack stack = player.getItemBySlot(slot);
        stack.hurtAndBreak(-(int)player.getAttribute(ModAttributes.MANA_REGENERATION).getValue(), level, player,
                (holder) -> player.onEquippedItemBroken(stack.getItem(), slot));
    }

    static List<EquipmentSlot> getSlotList(Player player) {
        List<EquipmentSlot> list = Lists.newArrayList();
        if ( player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.HEAD).isDamaged() ) list.add(EquipmentSlot.HEAD);
        if ( player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.CHEST).isDamaged() ) list.add(EquipmentSlot.CHEST);
        if ( player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.LEGS).isDamaged() ) list.add(EquipmentSlot.LEGS);
        if ( player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.FEET).isDamaged() ) list.add(EquipmentSlot.FEET);
        if ( player.getItemBySlot(EquipmentSlot.MAINHAND).getItem() instanceof MagickWeaponItem && player.getItemBySlot(EquipmentSlot.MAINHAND).isDamaged() ) list.add(EquipmentSlot.MAINHAND);
        if ( player.getItemBySlot(EquipmentSlot.OFFHAND).getItem() instanceof MagickWeaponItem && player.getItemBySlot(EquipmentSlot.OFFHAND).isDamaged() ) list.add(EquipmentSlot.OFFHAND);
        return list;
    }
}
