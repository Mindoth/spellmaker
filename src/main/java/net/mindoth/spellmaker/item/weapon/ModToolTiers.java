package net.mindoth.spellmaker.item.weapon;

import net.mindoth.spellmaker.registries.ModItems;
import net.mindoth.spellmaker.registries.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier ARCANUM = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ARCANUM_TOOL,
            1561, 6.0F, 2.0F, 22, () -> Ingredient.of(ModItems.ARCANE_INGOT));
}
