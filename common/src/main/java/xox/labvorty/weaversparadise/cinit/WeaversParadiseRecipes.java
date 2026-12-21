package xox.labvorty.weaversparadise.cinit;

import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;

import java.util.function.Supplier;

public class WeaversParadiseRecipes {
    public static Supplier<RecipeSerializer<ClothcraftingRecipe>> CLOTHCRAFTING_RECIPE_SERIALIZER;
    public static Supplier<RecipeType<ClothcraftingRecipe>> CLOTHCRAFTING_RECIPE_TYPE;
    public static Supplier<RecipeSerializer<SpinningJennyRecipe>> SPINNING_JENNY_SERIALIZER;
    public static Supplier<RecipeType<SpinningJennyRecipe>> SPINNING_JENNY_TYPE;
}
