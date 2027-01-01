package net.mindoth.spellmaker.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.mindoth.spellmaker.registries.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public class CalcinatingRecipe extends AbstractCookingRecipe {

    private final Ingredient input;
    private final ItemStack output;

    public CalcinatingRecipe(String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) {
        super(ModRecipes.CALCINATING_TYPE, group, category, ingredient, result, experience, cookingTime);
        this.input = ingredient;
        this.output = result;
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        if ( level.isClientSide ) return false;
        return this.input.test(input.getItem(0));
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> nonnulllist = NonNullList.create();
        nonnulllist.add(this.ingredient);
        return nonnulllist;
    }

    @Override
    public ItemStack assemble(SingleRecipeInput pInput, HolderLookup.Provider pRegistries) {
        return this.output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int pWidth, int pHeight) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider pRegistries) {
        return this.output.copy();
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(ModBlocks.CALCINATOR.get());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.CALCINATING_TYPE;
    }

    public static class Serializer implements RecipeSerializer<CalcinatingRecipe> {
        //Recipe Codec
        private static final MapCodec<CalcinatingRecipe> CODEC = RecordCodecBuilder.mapCodec(
                builder -> builder.group(
                    Codec.STRING.optionalFieldOf("group", "").forGetter(group -> group.group),
                    CookingBookCategory.CODEC.fieldOf("category").orElse(CookingBookCategory.MISC).forGetter(category -> category.category),
                    Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(ingredient -> ingredient.ingredient),
                    ItemStack.STRICT_SINGLE_ITEM_CODEC.fieldOf("result").forGetter(result -> result.result),
                    Codec.FLOAT.fieldOf("experience").orElse(0.0F).forGetter(experience -> experience.experience),
                    Codec.INT.fieldOf("cookingtime").orElse(200).forGetter(cookingTime -> cookingTime.cookingTime)
                ).apply(builder, CalcinatingRecipe::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, CalcinatingRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::toNetwork, Serializer::fromNetwork
        );

        public static CalcinatingRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
            String group = buf.readUtf();
            CookingBookCategory category = buf.readEnum(CookingBookCategory.class);
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
            ItemStack output = ItemStack.STREAM_CODEC.decode(buf);
            float exp = buf.readFloat();
            int time = buf.readVarInt();
            return new CalcinatingRecipe(group, category, ingredient, output, exp, time);
        }

        public static void toNetwork(RegistryFriendlyByteBuf buf, CalcinatingRecipe recipe) {
            buf.writeUtf(recipe.group);
            buf.writeEnum(recipe.category());
            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.ingredient);
            ItemStack.STREAM_CODEC.encode(buf, recipe.result);
            buf.writeFloat(recipe.experience);
            buf.writeVarInt(recipe.cookingTime);
        }

        public static final Serializer INSTANCE = new Serializer();

        @Override
        public MapCodec<CalcinatingRecipe> codec() {
            return this.CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CalcinatingRecipe> streamCodec() {
            return this.STREAM_CODEC;
        }
    }
}
