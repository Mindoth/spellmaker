package net.mindoth.spellmaker.item.weapon;

import net.mindoth.spellmaker.item.ModDyeableItem;
import net.mindoth.spellmaker.item.armor.AttributeContainer;

public class ColorableStaffItem extends StaffItem implements ModDyeableItem {

    private final int defaultColor;

    @Override
    public int getDefaultColor() {
        return this.defaultColor;
    }

    public ColorableStaffItem(Properties pProperties, float damage, float speed, int defaultColor, AttributeContainer... extraAttributes) {
        super(pProperties, damage, speed, extraAttributes);
        this.defaultColor = defaultColor;
    }
}
