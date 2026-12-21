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

public class SpinningJennyJEICategory implements IRecipeCategory<SpinningJennyJEIRecipe> {
    public static final RecipeType<SpinningJennyJEIRecipe> TYPE = RecipeType.create("weaversparadise", "spinning_jenny", SpinningJennyJEIRecipe.class);
    private final IDrawable icon;

    public SpinningJennyJEICategory(IGuiHelper guiHelper) {
        icon = guiHelper.createDrawableItemStack(new ItemStack(WeaversParadiseItems.SPINNING_JENNY.get()));
    }

    @Override
    public @NotNull RecipeType<SpinningJennyJEIRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatableWithFallback("jei.weaversparadise.spinning_jenny", "Spinning Jenny");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 240;
    }

    @Override
    public int getHeight() {
        return 155;
    }

    @Override
    public void draw(@NotNull SpinningJennyJEIRecipe recipe, @NotNull IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        guiGraphics.blit(
                ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/recipes/spinning_jenny.png"),
                0, 0, 240, 145, 0, 0, 240, 145, 240, 145
        );

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null) {
            int cycleticks = (int)(minecraft.level.getGameTime() % 100);
            guiGraphics.blit(ResourceLocation.parse("weaversparadise:textures/screens/arrow_full.png"),
                    152, 93, 0, 0, 31, 20, 31, 20);
            guiGraphics.blit(ResourceLocation.parse("weaversparadise:textures/screens/arrow_empty.png"),
                    152, 93, 0, 0, (int)(31 * (1 - cycleticks / 100.0)), 20, 31, 20);
        }
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SpinningJennyJEIRecipe recipe, @NotNull IFocusGroup focuses) {
        builder.addInputSlot(183 + 8, 82 + 15)
                .addItemStacks(Arrays.stream(recipe.getInput().getItems())
                        .map(stack -> stack.copyWithCount(recipe.getCountRequired())).toList());
        builder.addInputSlot(36 + 8, 80 + 15).addIngredients(recipe.getCatalyst()).setSlotName("ingredient_count_" + recipe.getCountRequired());
        builder.addOutputSlot(53 + 8, 80 + 15).addItemStack(recipe.getOutput());
    }
}
