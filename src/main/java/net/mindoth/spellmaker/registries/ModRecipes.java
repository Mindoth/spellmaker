package net.mindoth.spellmaker.registries;

import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.recipe.CalcinatingRecipe;
import net.mindoth.spellmaker.recipe.DistillingRecipe;
import net.mindoth.spellmaker.recipe.SpellBookAddRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, SpellMaker.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, SpellMaker.MOD_ID);

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
        RECIPE_TYPES.register(eventBus);
    }

    //Serializers
    static {
        register("spell_book_add_crafting", SpellBookAddRecipe.INSTANCE);
        register("calcinating", CalcinatingRecipe.Serializer.INSTANCE);
        register("distilling", DistillingRecipe.Serializer.INSTANCE);
    }

    private static void register(String id, RecipeSerializer<?> serializer) {
        RECIPE_SERIALIZERS.register(id, () -> serializer);
    }

    //Types
    public static final RecipeType<CalcinatingRecipe> CALCINATING_TYPE = register("calcinating");
    public static final RecipeType<DistillingRecipe> DISTILLING_TYPE = register("distilling");

    private static <T extends Recipe<?>> RecipeType<T> register(String id) {
        RecipeType<T> type = RecipeType.simple(ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, id));
        RECIPE_TYPES.register(id, () -> type);
        return type;
    }
}
