package net.mindoth.spellmaker.item.sigil;

import net.mindoth.spellmaker.util.SpellColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.UUID;

public class SheepFormSigilItem extends PolymorphSigilItem {
    public SheepFormSigilItem(Properties pProperties, SpellColor color, int cost, int minMagnitude, int maxMagnitude, int magnitudeMultiplier, int minDuration, int maxDuration, int durationMultiplier, ResourceLocation uuid, EntityType entityType) {
        super(pProperties, color, cost, minMagnitude, maxMagnitude, magnitudeMultiplier, minDuration, maxDuration, durationMultiplier, uuid, entityType);
    }

    @Override
    protected AttributeModifier getSpeedModifier() {
        return new AttributeModifier(POLYMORPH_SPEED_MODIFIER_UUID, -0.05D, AttributeModifier.Operation.ADD_VALUE);
    }

    @Override
    protected AttributeModifier getHealthModifier(float currentMaxHealth) {
        return new AttributeModifier(getUUID(), 8.0D - currentMaxHealth, AttributeModifier.Operation.ADD_VALUE);
    }
}
