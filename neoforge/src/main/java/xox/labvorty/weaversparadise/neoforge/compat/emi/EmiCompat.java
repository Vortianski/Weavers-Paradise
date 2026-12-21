package xox.labvorty.weaversparadise.neoforge.compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.Bounds;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.data.recipes.BottledDyeDisplay;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;
import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;
import xox.labvorty.weaversparadise.gui.screen.SpinningJennyScreen;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@EmiEntrypoint
public class EmiCompat implements EmiPlugin {
    public static final EmiStack CLOTHCRAFTING_WORKSTATION = EmiStack.of(WeaversParadiseItems.CLOTHCRAFTING.get());
    public static final EmiRecipeCategory CLOTHCRAFTING_RECIPE_CATEGORY = new EmiRecipeCategory(
            ResourceLocation.fromNamespaceAndPath("weaversparadise", "clothcrafting"),
            CLOTHCRAFTING_WORKSTATION
    ) {
        @Override
        public Component getName() {
            return Component.translatableWithFallback("emi.category.weaversparadise.clothcrafting", "Clothcrafting");
        }
    };

    public static final EmiStack SPINNINGJENNY_WORKSTATION = EmiStack.of(WeaversParadiseItems.SPINNING_JENNY.get());
    public static final EmiRecipeCategory SPINNINGJENNY_RECIPE_CATEGORY = new EmiRecipeCategory(
            ResourceLocation.fromNamespaceAndPath("weaversparadise", "spinning_jenny"),
            SPINNINGJENNY_WORKSTATION
    ) {
        @Override
        public Component getName() {
            return Component.translatableWithFallback("emi.category.weaversparadise.spinning_jenny", "Spinning Jenny");
        }
    };

    public static final EmiStack DYEMAKING_WORKSTATION = EmiStack.of(WeaversParadiseItems.DYEMAKING.get());
    public static final EmiRecipeCategory BOTTLED_DYE_RECIPE_CATEGORY = new EmiRecipeCategory(
            ResourceLocation.fromNamespaceAndPath("weaversparadise", "bottled_dye"),
            DYEMAKING_WORKSTATION
    ) {
        @Override
        public Component getName() {
            return Component.translatable("block.weaversparadise.dyemaking_block");
        }
    };

    @Override
    public void register(EmiRegistry registry) {
        registry.addCategory(BOTTLED_DYE_RECIPE_CATEGORY);
        registry.addWorkstation(BOTTLED_DYE_RECIPE_CATEGORY, DYEMAKING_WORKSTATION);
        for (BottledDyeDisplay display : BottledDyeDisplay.examples()) {
            registry.addRecipe(new BottledDyeEMIRecipe(display));
        }

        registry.addExclusionArea(SpinningJennyScreen.class, (screen, consumer) -> {
            int sx = (screen.width - 176) / 2 + 184 - 8;
            int sy = (screen.height - 200) / 2 + 39 - 16;

            consumer.accept(new Bounds(
                    sx,
                    sy,
                    56,
                    105
            ));
        });

        registry.addCategory(CLOTHCRAFTING_RECIPE_CATEGORY);
        registry.addCategory(SPINNINGJENNY_RECIPE_CATEGORY);

        registry.addWorkstation(CLOTHCRAFTING_RECIPE_CATEGORY, CLOTHCRAFTING_WORKSTATION);
        registry.addWorkstation(SPINNINGJENNY_RECIPE_CATEGORY, SPINNINGJENNY_WORKSTATION);

        registry.addDeferredRecipes(deferred -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.level == null) {
                return;
            }
            RecipeManager rm = minecraft.level.getRecipeManager();
            Collection<RecipeHolder<ClothcraftingRecipe>> holders = rm.getAllRecipesFor(WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE.get());

            for (RecipeHolder<ClothcraftingRecipe> holder : holders) {
                ClothcraftingRecipe recipe = holder.value();
                ResourceLocation recipeId = holder.id();

                EmiIngredient ingredient = EmiIngredient.of(recipe.getIngredient()).setAmount(recipe.getSpoolCost());

                List<ClothcraftingRecipe.OutputTier> tiers = recipe.getTiers();
                for (int i = 0; i < tiers.size(); i++) {
                    ClothcraftingRecipe.OutputTier tier = tiers.get(i);

                    ItemStack result = tier.result().copy();
                    result.setCount(tier.count());

                    List<EmiStack> outputs = new ArrayList<>();
                    outputs.add(EmiStack.of(result));

                    ItemStack returnSpool = recipe.getSpoolReturn().copy();
                    returnSpool.setCount(recipe.getSpoolReturnCount());
                    outputs.add(EmiStack.of(returnSpool));

                    ResourceLocation emiId = recipeId.withPrefix("/").withSuffix("_tier_" + i);

                    deferred.accept(new ClothcraftingEMIRecipe(
                            emiId,
                            List.of(ingredient),
                            outputs,
                            tier.minScore(),
                            tier.maxScore()
                    ));
                }
            }
        });

        registry.addDeferredRecipes(deferred -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.level == null) {
                return;
            }
            RecipeManager rm = minecraft.level.getRecipeManager();
            Collection<RecipeHolder<SpinningJennyRecipe>> holders =
                    rm.getAllRecipesFor(WeaversParadiseRecipes.SPINNING_JENNY_TYPE.get());

            for (RecipeHolder<SpinningJennyRecipe> holder : holders) {
                SpinningJennyRecipe recipe = holder.value();

                // Show the input ingredient with count
                EmiIngredient inputIngredient = EmiIngredient.of(recipe.getInput())
                        .setAmount(recipe.getCountRequired());

                // Show the catalyst ingredient
                EmiIngredient catalystIngredient = EmiIngredient.of(recipe.getCatalyst());

                ItemStack output = recipe.getResultItem(minecraft.level.registryAccess()).copy();

                deferred.accept(new SpinningJennyEMIRecipe(
                        holder.id(),
                        List.of(inputIngredient, catalystIngredient),
                        List.of(EmiStack.of(output)),
                        recipe.getCountRequired(),
                        recipe.getCraftTime()
                ));
            }
        });

    }
}
