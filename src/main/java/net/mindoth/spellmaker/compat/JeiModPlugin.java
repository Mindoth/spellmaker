package net.mindoth.spellmaker.compat;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.mindoth.spellmaker.SpellMaker;
import net.mindoth.spellmaker.client.gui.screen.AlembicScreen;
import net.mindoth.spellmaker.client.gui.screen.CalcinatorScreen;
import net.mindoth.spellmaker.recipe.CalcinatingRecipe;
import net.mindoth.spellmaker.recipe.DistillingRecipe;
import net.mindoth.spellmaker.registries.ModBlocks;
import net.mindoth.spellmaker.registries.ModRecipes;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class JeiModPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(SpellMaker.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new CalcinatingRecipeCategory(helper));
        registration.addRecipeCategories(new DistillingRecipeCategory(helper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<CalcinatingRecipe> calcinatingRecipes = recipeManager
                .getAllRecipesFor(ModRecipes.CALCINATING_TYPE).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(CalcinatingRecipeCategory.CALCINATING_RECIPE_TYPE, calcinatingRecipes);

        List<DistillingRecipe> distillingRecipes = recipeManager
                .getAllRecipesFor(ModRecipes.DISTILLING_TYPE).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(DistillingRecipeCategory.DISTILLING_RECIPE_TYPE, distillingRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(CalcinatorScreen.class, 74, 30, 22, 20, CalcinatingRecipeCategory.CALCINATING_RECIPE_TYPE);
        registration.addRecipeClickArea(AlembicScreen.class, 74, 30, 22, 20, DistillingRecipeCategory.DISTILLING_RECIPE_TYPE);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CALCINATOR.get().asItem()), CalcinatingRecipeCategory.CALCINATING_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ALEMBIC.get().asItem()), DistillingRecipeCategory.DISTILLING_RECIPE_TYPE);
    }
}
