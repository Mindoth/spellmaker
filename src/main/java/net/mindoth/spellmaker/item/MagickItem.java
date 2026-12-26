package net.mindoth.spellmaker.item;

import net.mindoth.spellmaker.item.armor.AttributeContainer;
import net.mindoth.spellmaker.registries.ModAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public interface MagickItem {

    static AttributeContainer[] withMagickAttributes(int mana, int manaRegen, double discount, double selfPolymorphDuration) {
        return new AttributeContainer[] {
                new AttributeContainer(ModAttributes.MANA_MAX, mana, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(ModAttributes.MANA_REGENERATION, manaRegen, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(ModAttributes.MANA_COST_MULTIPLIER, discount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(ModAttributes.SELF_POLYMORPH_DURATION, selfPolymorphDuration, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
        };
    }
}
