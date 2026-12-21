package xox.labvorty.weaversparadise.neoforge.init;

import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;
import xox.labvorty.weaversparadise.neoforge.data.recipe.QualityResultRecipe;
import xox.labvorty.weaversparadise.neoforge.data.recipe.QualityResultShapelessRecipe;

public class WeaversParadiseRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<QualityResultRecipe>> QUALITY_RESULT_SERIALIZER = RECIPE_SERIALIZERS.register(
            "quality_crafting",
            () -> QualityResultRecipe.Serializer.INSTANCE
    );
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<QualityResultShapelessRecipe>> QUALITY_SHAPELESS_RESULT_SERIALIZER = RECIPE_SERIALIZERS.register(
            "quality_shapeless_crafting",
            () -> QualityResultShapelessRecipe.Serializer.INSTANCE
    );
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ClothcraftingRecipe>> CLOTHCRAFTING_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register(
            "clothcrafting",
            () -> ClothcraftingRecipe.Serializer.INSTANCE
    );

    private static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ClothcraftingRecipe>> CLOTHCRAFTING_RECIPE_TYPE = RECIPE_TYPES.register(
            "clothcrafting",
            () -> new RecipeType<ClothcraftingRecipe>() {}
    );

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SpinningJennyRecipe>> SPINNING_JENNY_SERIALIZER =
            RECIPE_SERIALIZERS.register("spinning_jenny", () -> SpinningJennyRecipe.Serializer.INSTANCE);
    public static final DeferredHolder<RecipeType<?>, RecipeType<SpinningJennyRecipe>> SPINNING_JENNY_TYPE =
            RECIPE_TYPES.register("spinning_jenny", () -> new RecipeType<SpinningJennyRecipe>() {});

    public static void register(IEventBus modEventBus) {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.SPINNING_JENNY_SERIALIZER = SPINNING_JENNY_SERIALIZER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.SPINNING_JENNY_TYPE = SPINNING_JENNY_TYPE;

        RECIPE_SERIALIZERS.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_SERIALIZER = CLOTHCRAFTING_RECIPE_SERIALIZER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE = CLOTHCRAFTING_RECIPE_TYPE;
    }
}
