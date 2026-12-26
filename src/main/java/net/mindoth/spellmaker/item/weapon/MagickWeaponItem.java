package net.mindoth.spellmaker.item.weapon;

import com.google.common.collect.Lists;
import net.mindoth.spellmaker.capability.ModCapabilities;
import net.mindoth.spellmaker.item.MagickItem;
import net.mindoth.spellmaker.item.armor.AttributeContainer;
import net.mindoth.spellmaker.item.armor.MagickArmorItem;
import net.mindoth.spellmaker.registries.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;

import java.util.List;

public class MagickWeaponItem extends Item implements MagickItem {

    public MagickWeaponItem(Properties properties, float damage, float speed, AttributeContainer... extraAttributes) {
        super(properties.attributes(magickWeapon(damage, speed, extraAttributes)));
    }

    public static ItemAttributeModifiers magickWeapon(float damage, float speed, AttributeContainer... extraAttributes) {
        ItemAttributeModifiers.Builder builder;
        if ( damage != 0 || speed != 0 ) {
            builder = ItemAttributeModifiers.builder()
                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, speed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
        }
        else builder = ItemAttributeModifiers.builder();
        for ( AttributeContainer holder : extraAttributes ) {
            builder.add(holder.attribute(), holder.createModifier(EquipmentSlot.MAINHAND.getName()), EquipmentSlotGroup.MAINHAND);
        }

        return builder.build();
    }

    @Override
    public void inventoryTick(ItemStack stack, Level lvl, Entity entity, int slotId, boolean isSelected) {
        if ( entity.tickCount % 20 != 0 || !(entity instanceof Player player) || !(lvl instanceof ServerLevel level) ) return;
        EquipmentSlot slot = player.getSlot(slotId).get().getEquipmentSlot();
        if ( slot == null ) return;
        if ( !player.getAttributes().hasAttribute(ModAttributes.MANA_MAX) || !player.getAttributes().hasAttribute(ModAttributes.MANA_REGENERATION) ) return;
        if ( player.getData(ModCapabilities.MAGICK_DATA) < player.getAttribute(ModAttributes.MANA_MAX).getValue() ) return;
        List<EquipmentSlot> list = getSlotList(player);
        if ( list.isEmpty() ) return;
        int index = player.getRandom().nextInt(0, list.size());
        if ( list.get(index) != slot ) return;
        if ( !(stack.getItem() instanceof StaffItem) ) return;
        stack.hurtAndBreak(-(int)player.getAttribute(ModAttributes.MANA_REGENERATION).getValue(), level, player,
                (holder) -> player.onEquippedItemBroken(stack.getItem(), slot));
    }

    private List<EquipmentSlot> getSlotList(Player player) {
        List<EquipmentSlot> list = Lists.newArrayList();
        if ( player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.HEAD).isDamaged() ) list.add(EquipmentSlot.HEAD);
        if ( player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.CHEST).isDamaged() ) list.add(EquipmentSlot.CHEST);
        if ( player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.LEGS).isDamaged() ) list.add(EquipmentSlot.LEGS);
        if ( player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof MagickArmorItem && player.getItemBySlot(EquipmentSlot.FEET).isDamaged() ) list.add(EquipmentSlot.FEET);
        if ( player.getItemBySlot(EquipmentSlot.MAINHAND).getItem() instanceof StaffItem && player.getItemBySlot(EquipmentSlot.MAINHAND).isDamaged() ) list.add(EquipmentSlot.MAINHAND);
        if ( player.getItemBySlot(EquipmentSlot.OFFHAND).getItem() instanceof StaffItem && player.getItemBySlot(EquipmentSlot.OFFHAND).isDamaged() ) list.add(EquipmentSlot.OFFHAND);
        return list;
    }
}
