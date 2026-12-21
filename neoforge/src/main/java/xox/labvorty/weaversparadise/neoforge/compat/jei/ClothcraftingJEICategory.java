package xox.labvorty.weaversparadise.neoforge.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;

import java.util.Arrays;

public class ClothcraftingJEICategory implements IRecipeCategory<ClothcraftingJEIRecipe> {
    public static final RecipeType<ClothcraftingJEIRecipe> TYPE =
            RecipeType.create("weaversparadise", "clothcrafting", ClothcraftingJEIRecipe.class);

    private final IDrawable icon;

    public ClothcraftingJEICategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(
                new ItemStack(WeaversParadiseItems.CLOTHCRAFTING.get()));
    }

    @Override
    public @NotNull RecipeType<ClothcraftingJEIRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatableWithFallback("jei.weaversparadise.clothcrafting", "Clothcrafting");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 192;
    }

    @Override
    public int getHeight() {
        return 118;
    }

    @Override
    public void draw(ClothcraftingJEIRecipe recipe, @NotNull IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        guiGraphics.blit(
                ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/recipes/clothcrafting_recipe_support.png"),
                0, 0, 0, 0, 192, 118, 192, 118
        );

        int max = recipe.getMaxScore();
        String range = recipe.getMinScore() + "-" + (max >= 999 ? "∞" : max);
        String scoreText = Component.translatable("weaversparadise.clothcrafting.score", range).getString();
        if (!scoreText.contains(range)) scoreText += " " + range;

        guiGraphics.drawString(Minecraft.getInstance().font, scoreText, 47, 54, 0x000000, false);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, ClothcraftingJEIRecipe recipe, @NotNull IFocusGroup focuses) {
        builder.addInputSlot(46, 0)
                .addItemStacks(Arrays.stream(recipe.getInput().getItems())
                        .map(stack -> stack.copyWithCount(recipe.getInputCount())).toList())
                .setSlotName("input");
        builder.addOutputSlot(146, 101).addItemStack(recipe.getOutput()).setSlotName("output");
        builder.addOutputSlot(120, 101).addItemStack(recipe.getSpoolReturn()).setSlotName("spool_return");
    }
}
