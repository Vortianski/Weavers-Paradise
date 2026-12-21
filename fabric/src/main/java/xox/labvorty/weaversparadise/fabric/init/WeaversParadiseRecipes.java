package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.fabric.data.recipe.QualityResultRecipe;
import xox.labvorty.weaversparadise.fabric.data.recipe.QualityResultShapelessRecipe;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;
import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;

public class WeaversParadiseRecipes {
    public static RecipeSerializer<QualityResultRecipe> QUALITY_RECIPE = register(
            "quality_crafting",
            QualityResultRecipe.Serializer.INSTANCE
    );
    public static RecipeSerializer<QualityResultShapelessRecipe> QUALITY_SHAPELESS_RECIPE = register(
            "quality_shapeless_crafting",
            QualityResultShapelessRecipe.Serializer.INSTANCE
    );

    private static <T extends Recipe<?>> RecipeSerializer<T> register(String name, RecipeSerializer<T> serializer) {
        return Registry.register(
                BuiltInRegistries.RECIPE_SERIALIZER,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                serializer
        );
    }

    public static final RecipeSerializer<ClothcraftingRecipe> CLOTHCRAFTING_RECIPE_SERIALIZER = register(
            "clothcrafting", ClothcraftingRecipe.Serializer.INSTANCE
    );
    public static final RecipeType<ClothcraftingRecipe> CLOTHCRAFTING_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "clothcrafting"),
            new RecipeType<ClothcraftingRecipe>() {}
    );

    public static final RecipeSerializer<SpinningJennyRecipe> SPINNING_JENNY_SERIALIZER = register("spinning_jenny", SpinningJennyRecipe.Serializer.INSTANCE);
    public static final RecipeType<SpinningJennyRecipe> SPINNING_JENNY_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "spinning_jenny"),
            new RecipeType<SpinningJennyRecipe>() {}
    );

    public static void register() {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_SERIALIZER = () -> CLOTHCRAFTING_RECIPE_SERIALIZER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE = () -> CLOTHCRAFTING_RECIPE_TYPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.SPINNING_JENNY_SERIALIZER = () -> SPINNING_JENNY_SERIALIZER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.SPINNING_JENNY_TYPE = () -> SPINNING_JENNY_TYPE;
    }
}
