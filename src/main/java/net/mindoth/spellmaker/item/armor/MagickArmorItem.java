package net.mindoth.spellmaker.item.armor;

import net.mindoth.spellmaker.item.MagickItem;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;

public class MagickArmorItem extends ModArmorItem implements MagickItem {

    public MagickArmorItem(Holder<ArmorMaterial> pMaterial, Type pType, Properties pProperties, AttributeContainer... attributes) {
        super(pMaterial, pType, pProperties, attributes);
    }
}
