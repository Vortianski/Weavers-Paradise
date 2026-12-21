package xox.labvorty.weaversparadise.neoforge.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.recipes.BottledDyeDisplay;

public class BottledDyeJEICategory implements IRecipeCategory<BottledDyeDisplay> {
    public static final RecipeType<BottledDyeDisplay> TYPE =
            RecipeType.create("weaversparadise", "bottled_dye", BottledDyeDisplay.class);

    private final IDrawable icon;
    private final IDrawable slot;

    public BottledDyeJEICategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(WeaversParadiseItems.DYEMAKING.get()));
        slot = guiHelper.getSlotDrawable();
    }

    @Override
    public RecipeType<BottledDyeDisplay> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.weaversparadise.dyemaking_block");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 121;
    }

    @Override
    public int getHeight() {
        return 24;
    }

    @Override
    public void draw(BottledDyeDisplay recipe, IRecipeSlotsView slots, GuiGraphics graphics, double mouseX, double mouseY) {
        slot.draw(graphics, recipe.withCore() ? 2 : 12, 3);
        if (recipe.withCore()) slot.draw(graphics, 22, 3);
        slot.draw(graphics, recipe.withCore() ? 42 : 32, 3);
        graphics.blit(ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/screens/arrow_full.png"),
                65, 2, 0, 0, 31, 20, 31, 20);
        slot.draw(graphics, 101, 3);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, BottledDyeDisplay recipe, IFocusGroup focuses) {
        builder.addInputSlot(recipe.withCore() ? 3 : 13, 4).addItemStack(recipe.water());
        if (recipe.withCore()) builder.addInputSlot(23, 4).addItemStack(recipe.core());
        builder.addInputSlot(recipe.withCore() ? 43 : 33, 4).addItemStack(recipe.dye());
        builder.addOutputSlot(102, 4).addItemStack(recipe.output());
    }
}
