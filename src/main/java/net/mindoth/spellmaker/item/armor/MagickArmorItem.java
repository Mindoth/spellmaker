package net.mindoth.spellmaker.item.armor;

import net.mindoth.spellmaker.item.MagickItem;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class MagickArmorItem extends ModArmorItem implements MagickItem {

    public MagickArmorItem(Properties properties, ArmorMaterial material, ArmorType type, AttributeContainer... extraAttributes) {
        super(properties, material, type, extraAttributes);
    }
}
