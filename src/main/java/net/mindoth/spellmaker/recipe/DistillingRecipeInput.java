package net.mindoth.spellmaker.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

import java.util.List;

public record DistillingRecipeInput(List<ItemStack> items) implements RecipeInput {

    public DistillingRecipeInput(List<ItemStack> items) {
        this.items = items;
    }

    @Override
    public ItemStack getItem(int i) {
        if ( i > this.items.size() - 1 ) {
            throw new IllegalArgumentException("No item for index " + i);
        }
        else {
            return this.items.get(i);
        }
    }

    @Override
    public int size() {
        return 2;
    }
}
