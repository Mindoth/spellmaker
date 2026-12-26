package net.mindoth.spellmaker.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.mindoth.spellmaker.registries.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.Objects;
import java.util.Optional;

public class DistillingRecipe implements Recipe<DistillingRecipeInput> {

    protected final RecipeType<?> type;
    protected final CookingBookCategory category;
    protected final String group;
    private final Ingredient ingredient0;
    private final int ingredient0Amount;
    private final Ingredient ingredient1;
    private final int ingredient1Amount;
    private final ItemStack result0;
    private final Optional<ItemStack> result1;
    private final Optional<ItemStack> result2;
    private final Optional<ItemStack> result3;
    protected final float experience;
    protected final int cookingTime;

    private DistillingRecipe(String group, CookingBookCategory category, Ingredients inputs, ItemStackTemplates results, float experience, int cookingTime) {
        this(ModRecipes.DISTILLING_TYPE, group, category, inputs.ingredient0(), inputs.ingredient0Amount(), inputs.ingredient1(), inputs.ingredient1Amount(), results.result0(), results.result1(), results.result2(), results.result3(), experience, cookingTime);
    }

    public DistillingRecipe(RecipeType<?> type, String group, CookingBookCategory category, Ingredient ingredient0, int ingredient0Amount, Ingredient ingredient1, int ingredient1Amount, ItemStack result0, Optional<ItemStack> result1, Optional<ItemStack> result2, Optional<ItemStack> result3, float experience, int cookingTime) {
        this.type = type;
        this.category = category;
        this.group = group;
        this.ingredient0 = Objects.requireNonNull(ingredient0, "ingredient0");
        this.ingredient0Amount = ingredient0Amount;
        this.ingredient1 = Objects.requireNonNull(ingredient1, "ingredient1");
        this.ingredient1Amount = ingredient1Amount;
        this.result0 = Objects.requireNonNull(result0, "result0");
        this.result1 = Objects.requireNonNull(result1, "result1");
        this.result2 = Objects.requireNonNull(result2, "result2");
        this.result3 = Objects.requireNonNull(result3, "result3");
        this.experience = experience;
        this.cookingTime = cookingTime;
    }

    @Override
    public boolean matches(DistillingRecipeInput input, Level level) {
        if ( level.isClientSide() ) return false;
        ItemStack input0 = input.getItem(0);
        ItemStack input1 = input.getItem(1);
        boolean leftRight = getInput0().test(input0) && getInput1().test(input1);
        boolean rightLeft = getInput0().test(input1) && getInput1().test(input0);
        boolean amountsMatch = false;
        if ( leftRight && input0.getCount() >= getInput0Amount() && input1.getCount() >= getInput1Amount() ) amountsMatch = true;
        else if ( rightLeft && input1.getCount() >= getInput0Amount() && input0.getCount() >= getInput1Amount() ) amountsMatch = true;
        boolean match = (leftRight || rightLeft) && amountsMatch;
        return match;
    }

    @Override
    public ItemStack assemble(DistillingRecipeInput distillingRecipeInput, HolderLookup.Provider provider) {
        return getResult0().copy();
    }

    //Ingredients Codec
    public record Ingredients(Ingredient ingredient0, int ingredient0Amount, Ingredient ingredient1, int ingredient1Amount) {

        public static final Codec<Ingredients> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                        Ingredient.CODEC.fieldOf("ingredient0").forGetter(Ingredients::ingredient0),
                        Codec.INT.fieldOf("ingredient0Amount").forGetter(Ingredients::ingredient0Amount),
                        Ingredient.CODEC.fieldOf("ingredient1").forGetter(Ingredients::ingredient1),
                        Codec.INT.fieldOf("ingredient1Amount").forGetter(Ingredients::ingredient1Amount)
                ).apply(builder, Ingredients::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, Ingredients> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, Ingredients::ingredient0,
                ByteBufCodecs.INT, Ingredients::ingredient0Amount,
                Ingredient.CONTENTS_STREAM_CODEC, Ingredients::ingredient1,
                ByteBufCodecs.INT, Ingredients::ingredient1Amount,
                Ingredients::new
        );
    }

    public Ingredient getInput0() {
        return this.ingredient0;
    }

    public int getInput0Amount() {
        return this.ingredient0Amount;
    }

    public Ingredient getInput1() {
        return this.ingredient1;
    }

    public int getInput1Amount() {
        return this.ingredient1Amount;
    }

    public Ingredients getSerializedIngredients() {
        return new Ingredients(getInput0(), getInput0Amount(), getInput1(), getInput1Amount());
    }

    //Results Codec
    public record ItemStackTemplates(ItemStack result0, Optional<ItemStack> result1, Optional<ItemStack> result2, Optional<ItemStack> result3) {

        public static final Codec<ItemStackTemplates> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                    ItemStack.CODEC.fieldOf("result0").forGetter(ItemStackTemplates::result0),
                    ItemStack.CODEC.optionalFieldOf("result1").forGetter(ItemStackTemplates::result1),
                    ItemStack.CODEC.optionalFieldOf("result2").forGetter(ItemStackTemplates::result2),
                    ItemStack.CODEC.optionalFieldOf("result3").forGetter(ItemStackTemplates::result3)
                ).apply(builder, ItemStackTemplates::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, ItemStackTemplates> STREAM_CODEC = StreamCodec.composite(
                ItemStack.STREAM_CODEC, ItemStackTemplates::result0,
                OPTIONAL_ITEM_STACK_TEMPLATE_CODEC, ItemStackTemplates::result1,
                OPTIONAL_ITEM_STACK_TEMPLATE_CODEC, ItemStackTemplates::result2,
                OPTIONAL_ITEM_STACK_TEMPLATE_CODEC, ItemStackTemplates::result3,
                ItemStackTemplates::new
        );
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, Optional<ItemStack>> OPTIONAL_ITEM_STACK_TEMPLATE_CODEC = oISTSC(ByteBufCodecs.optional(ItemStack.STREAM_CODEC));

    //optionalItemStackTemplateStreamCodec
    public static StreamCodec<RegistryFriendlyByteBuf, Optional<ItemStack>> oISTSC(StreamCodec<RegistryFriendlyByteBuf, Optional<ItemStack>> template) {

        return new StreamCodec<>() {
            @Override
            public Optional<ItemStack> decode(RegistryFriendlyByteBuf buf) {
                if ( buf.readBoolean() ) {
                    ItemStack code = ItemStack.STREAM_CODEC.decode(buf);
                    return Optional.of(code);
                }
                else return Optional.empty();
            }

            @Override
            public void encode(RegistryFriendlyByteBuf buf, Optional<ItemStack> optional) {
                if ( optional.isPresent() ) {
                    buf.writeBoolean(true);
                    ItemStack.STREAM_CODEC.encode(buf, optional.get());
                }
                else buf.writeBoolean(false);
            }
        };
    }

    public ItemStack getResult0() {
        return this.result0;
    }

    public Optional<ItemStack> getResult1() {
        return this.result1;
    }

    public Optional<ItemStack> getResult2() {
        return this.result2;
    }

    public Optional<ItemStack> getResult3() {
        return this.result3;
    }

    public ItemStackTemplates getSerializedResults() {
        return new ItemStackTemplates(getResult0(), getResult1(), getResult2(), getResult3());
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return this.result0.copy();
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(ModBlocks.ALEMBIC.get());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.DISTILLING_TYPE;
    }

    public static class Serializer implements RecipeSerializer<DistillingRecipe> {
        //Recipe Codec
        public static final MapCodec<DistillingRecipe> CODEC = RecordCodecBuilder.mapCodec(
                builder -> builder.group(
                        Codec.STRING.optionalFieldOf("group", "").forGetter(group -> group.group),
                        CookingBookCategory.CODEC.fieldOf("category").orElse(CookingBookCategory.MISC).forGetter(category -> category.category),
                        Ingredients.CODEC.fieldOf("ingredients").forGetter(DistillingRecipe::getSerializedIngredients),
                        ItemStackTemplates.CODEC.fieldOf("results").forGetter(DistillingRecipe::getSerializedResults),
                        Codec.FLOAT.fieldOf("experience").orElse(0.0F).forGetter(experience -> experience.experience),
                        Codec.INT.fieldOf("cookingtime").orElse(200).forGetter(cookingTime -> cookingTime.cookingTime)
                ).apply(builder, DistillingRecipe::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, DistillingRecipe> STREAM_CODEC = StreamCodec.of(
                Serializer::toNetwork, Serializer::fromNetwork
        );

        public static DistillingRecipe fromNetwork(RegistryFriendlyByteBuf buf) {
            String group = buf.readUtf();
            CookingBookCategory category = buf.readEnum(CookingBookCategory.class);
            Ingredients ingredients = Ingredients.STREAM_CODEC.decode(buf);
            ItemStackTemplates results = ItemStackTemplates.STREAM_CODEC.decode(buf);
            float exp = buf.readFloat();
            int time = buf.readVarInt();
            return new DistillingRecipe(group, category, ingredients, results, exp, time);
        }

        public static void toNetwork(RegistryFriendlyByteBuf buf, DistillingRecipe recipe) {
            buf.writeUtf(recipe.group);
            buf.writeEnum(recipe.category);

            Ingredients.STREAM_CODEC.encode(buf, recipe.getSerializedIngredients());
            ItemStackTemplates.STREAM_CODEC.encode(buf, recipe.getSerializedResults());

            buf.writeFloat(recipe.experience);
            buf.writeVarInt(recipe.cookingTime);
        }

        public static final Serializer INSTANCE = new Serializer();

        @Override
        public MapCodec<DistillingRecipe> codec() {
            return this.CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, DistillingRecipe> streamCodec() {
            return this.STREAM_CODEC;
        }
    }
}
