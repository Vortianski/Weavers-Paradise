package xox.labvorty.weaversparadise.neoforge.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.recipes.BottledDyeDisplay;

@JeiPlugin
public class JeiCompat implements IModPlugin {
    @Override
    public void registerCategories(IRecipeCategoryRegistration categoryRegistration) {
        categoryRegistration.addRecipeCategories(
                new BottledDyeJEICategory(categoryRegistration.getJeiHelpers().getGuiHelper())
        );
        categoryRegistration.addRecipeCategories(
                new ClothcraftingJEICategory(categoryRegistration.getJeiHelpers().getGuiHelper())
        );
        categoryRegistration.addRecipeCategories(
                new SpinningJennyJEICategory(categoryRegistration.getJeiHelpers().getGuiHelper())
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration recipeRegistration) {
        recipeRegistration.addRecipes(BottledDyeJEICategory.TYPE, BottledDyeDisplay.examples());

        recipeRegistration.addRecipes(
                ClothcraftingJEICategory.TYPE,
                ClothcraftingJEIRecipe.buildAll()
        );

        recipeRegistration.addRecipes(
                SpinningJennyJEICategory.TYPE,
                SpinningJennyJEIRecipe.generateRecipes()
        );
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration recipeCatalystRegistration) {
        recipeCatalystRegistration.addRecipeCatalyst(
                new ItemStack(WeaversParadiseItems.DYEMAKING.get()),
                BottledDyeJEICategory.TYPE
        );

        recipeCatalystRegistration.addRecipeCatalyst(
                new ItemStack(WeaversParadiseItems.CLOTHCRAFTING.get()),
                ClothcraftingJEICategory.TYPE
        );

        recipeCatalystRegistration.addRecipeCatalyst(
                new ItemStack(WeaversParadiseItems.SPINNING_JENNY.get()),
                SpinningJennyJEICategory.TYPE
        );
    }

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath("weaversparadise", "jei");
    }
}
