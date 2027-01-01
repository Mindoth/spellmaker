package net.mindoth.spellmaker.compat;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.recipe.DistillingRecipe;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class DistillingRecipeCategory implements IRecipeCategory<DistillingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "distilling");
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "textures/gui/jei/jei_alembic_screen.png");

    public static final RecipeType<DistillingRecipe> DISTILLING_RECIPE_TYPE = new RecipeType<>(UID, DistillingRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;

    public DistillingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, 176, 83);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.ALEMBIC));
    }

    @Override
    public RecipeType<DistillingRecipe> getRecipeType() {
        return DISTILLING_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.spellmaker.alembic");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @SuppressWarnings("removal")
    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, DistillingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 56 - 9, 17).addItemStack(new ItemStack(recipe.getInput0().getItems()[0].getItem(), recipe.getInput0Amount()));
        builder.addSlot(RecipeIngredientRole.INPUT, 56 + 9, 17).addItemStack(new ItemStack(recipe.getInput1().getItems()[0].getItem(), recipe.getInput1Amount()));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 116 - 10, 35 - 9).addItemStack(recipe.getResult0());
        if ( recipe.getResult1().isPresent() ) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 116 + 8, 35 - 9).addItemStack(recipe.getResult1().get());
        }
        if ( recipe.getResult2().isPresent() ) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 116 - 10, 35 + 9).addItemStack(recipe.getResult2().get());
        }
        if ( recipe.getResult3().isPresent() ) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 116 + 8, 35 + 9).addItemStack(recipe.getResult3().get());
        }
    }
}
