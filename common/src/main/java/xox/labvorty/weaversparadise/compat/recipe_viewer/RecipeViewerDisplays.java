package xox.labvorty.weaversparadise.compat.recipe_viewer;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;
import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;
import xox.labvorty.weaversparadise.data.registries.StencilRegistry;
import xox.labvorty.weaversparadise.items.dye.StencilItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class RecipeViewerDisplays {
    private static final String MOD_ID = "weaversparadise";

    public enum Station {
        CLOTHCRAFTING("clothcrafting", 192, 132, "clothcrafting_recipe_support.png"),
        SPINNING_JENNY("spinning_jenny", 240, 159, "spinning_jenny.png"),
        DYEING_BARREL("dyeing_barrel", 158, 100, null);

        private final String path;
        private final int width;
        private final int height;
        private final String texture;

        Station(String path, int width, int height, String texture) {
            this.path = path;
            this.width = width;
            this.height = height;
            this.texture = texture;
        }

        public ResourceLocation id() { return ResourceLocation.fromNamespaceAndPath(MOD_ID, path); }
        public int width() { return width; }
        public int height() { return height; }
        public ResourceLocation texture() {
            return texture == null ? null : ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/recipes/" + texture);
        }

        public Item item() {
            return switch (this) {
                case CLOTHCRAFTING -> WeaversParadiseItems.CLOTHCRAFTING.get();
                case SPINNING_JENNY -> WeaversParadiseItems.SPINNING_JENNY.get();
                case DYEING_BARREL -> WeaversParadiseItems.DYEING_BARREL.get();
            };
        }
    }

    public enum Role { INPUT, CATALYST, OUTPUT }

    // Positions refer to the 16x16 item, not the surrounding 18x18 slot.
    public record Slot(Role role, int x, int y, List<ItemStack> stacks) {}
    public record Label(Component text, int x, int y, int color) {}
    public record Display(Station station, ResourceLocation id, List<Slot> slots, List<Label> labels) {}

    public static List<Display> recipes(RecipeManager manager, HolderLookup.Provider registries) {
        List<Display> displays = new ArrayList<>();

        for (RecipeHolder<ClothcraftingRecipe> holder : manager.getAllRecipesFor(
                WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE.get())) {
            ClothcraftingRecipe recipe = holder.value();
            for (int i = 0; i < recipe.getTiers().size(); i++) {
                ClothcraftingRecipe.OutputTier tier = recipe.getTiers().get(i);
                List<Slot> slots = new ArrayList<>();
                slots.add(ingredient(46, 1, recipe.getIngredient(), recipe.getSpoolCost()));
                addOutput(slots, 146, 101, tier.result(), tier.count());
                addOutput(slots, 120, 101, recipe.getSpoolReturn(), recipe.getSpoolReturnCount());
                if (slots.size() < 2) {
                    continue;
                }
                String range = tier.minScore() + " - " + tier.maxScore();
                displays.add(new Display(Station.CLOTHCRAFTING, generatedId("clothcrafting", holder.id(), "tier_" + i),
                        slots, List.of(
                        new Label(Component.translatable("weaversparadise.clothcrafting.score", range), 47, 54, 0x202020),
                        new Label(time(recipe.getGameDuration()), 4, 121, 0x404040))));
            }
        }

        for (RecipeHolder<SpinningJennyRecipe> holder : manager.getAllRecipesFor(
                WeaversParadiseRecipes.SPINNING_JENNY_TYPE.get())) {
            SpinningJennyRecipe recipe = holder.value();
            ItemStack output = recipe.getResultItem(registries);
            if (output.isEmpty()) {
                continue;
            }
            displays.add(new Display(Station.SPINNING_JENNY, holder.id(), List.of(
                    ingredient(191, 97, recipe.getInput(), recipe.getCountRequired()),
                    ingredient(44, 95, recipe.getCatalyst(), 1),
                    new Slot(Role.OUTPUT, 61, 95, List.of(output.copy()))
            ), List.of(new Label(time(recipe.getCraftTime()), 4, 148, 0x404040))));
        }

        displays.addAll(dyeingExamples());
        return displays;
    }

    private static Component time(int ticks) {
        return Component.translatableWithFallback("weaversparadise.recipe_viewer.time", "Time: %s s",
                String.format(Locale.ROOT, "%.1f", ticks / 20.0));
    }

    private static Slot ingredient(int x, int y, Ingredient ingredient, int count) {
        return new Slot(Role.INPUT, x, y, Arrays.stream(ingredient.getItems())
                .map(stack -> stack.copyWithCount(count)).toList());
    }

    private static void addOutput(List<Slot> slots, int x, int y, ItemStack stack, int count) {
        if (!stack.isEmpty() && count > 0) {
            slots.add(new Slot(Role.OUTPUT, x, y, List.of(stack.copyWithCount(count))));
        }
    }

    private static ResourceLocation generatedId(String category, ResourceLocation item, String suffix) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID,
                "/" + category + "/" + item.getNamespace() + "/" + item.getPath() + "/" + suffix);
    }

    private static List<Display> dyeingExamples() {
        List<Display> displays = new ArrayList<>();
        List<ItemStack> stencils = BuiltInRegistries.ITEM.stream()
                .filter(item -> item instanceof StencilItem)
                .map(Item::getDefaultInstance).toList();

        for (Item item : BuiltInRegistries.ITEM) {
            ItemStack clothing = item.getDefaultInstance();
            if (!clothing.has(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get())
                    && !clothing.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get())) continue;

            displays.add(dyeingExample(clothing, ItemStack.EMPTY, false));
            if (clothing.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get())) {
                displays.add(dyeingExample(clothing, ItemStack.EMPTY, true));
            }
            for (ItemStack stencil : stencils) {
                String pattern = ((StencilItem) stencil.getItem()).getStencil();
                if (!StencilRegistry.accepts(pattern, item)) {
                    continue;
                }
                displays.add(dyeingExample(clothing, stencil, false));
                if (clothing.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get())) {
                    displays.add(dyeingExample(clothing, stencil, true));
                }
            }
        }
        return displays;
    }

    private static Display dyeingExample(ItemStack clothing, ItemStack stencil, boolean right) {
        ItemStack result = clothing.copy();
        DoubleSidedClothingData doubleData = result.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        SingleSidedClothingData singleData = result.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        ClothingSideData previous = doubleData != null
                ? (right ? doubleData.right() : doubleData.left()) : singleData.side();
        String pattern = stencil.isEmpty() ? previous.stencil() : ((StencilItem) stencil.getItem()).getStencil();

        DyeItemData first = new DyeItemData("default", 0xFF4285D4, 0xFF4285D4, 15);
        DyeItemData second = "default".equals(pattern) ? null
                : new DyeItemData("default", 0xFFFFC45B, 0xFFFFC45B, 15);

        ClothingSideData changed = new ClothingSideData(pattern, first.dyeType(),
                second == null ? previous.dyeTypeTwo() : second.dyeType(),
                first.primaryColor(), second == null ? previous.colorPrimaryTwo() : second.primaryColor(),
                first.secondaryColor(), second == null ? previous.colorSecondaryTwo() : second.secondaryColor(),
                first.lightValue(), second == null ? previous.lightValueTwo() : second.lightValue());

        if (doubleData != null) {
            result.set(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                    new DoubleSidedClothingData(right ? doubleData.left() : changed,
                            right ? changed : doubleData.right(), doubleData.flag(), doubleData.additionalData()));
        } else {
            result.set(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                    new SingleSidedClothingData(changed, singleData.flag(), singleData.additionalData()));
        }

        List<Slot> slots = new ArrayList<>();
        slots.add(new Slot(Role.INPUT, 6, 32, List.of(clothing.copy())));
        if (!stencil.isEmpty()) slots.add(new Slot(Role.CATALYST, 35, 32, List.of(stencil.copy())));
        slots.add(new Slot(Role.INPUT, 63, 32, List.of(bottle(first))));
        if (second != null) slots.add(new Slot(Role.INPUT, 63, 53, List.of(bottle(second))));
        slots.add(new Slot(Role.OUTPUT, 133, 42, List.of(result)));

        String suffix = stencil.isEmpty() ? "plain" : "stencil_" + BuiltInRegistries.ITEM.getKey(stencil.getItem()).toString().replace(':', '/');
        return new Display(Station.DYEING_BARREL,
                generatedId("dyeing", BuiltInRegistries.ITEM.getKey(clothing.getItem()), suffix + (right ? "_right" : "_left")),
                slots, List.of(
                new Label(Component.translatableWithFallback("weaversparadise.recipe_viewer.dyeing_example", "Dyeing example"), 4, 2, 0x404040),
                new Label(doubleData == null ? Component.empty() : right
                        ? Component.translatableWithFallback("weaversparadise.recipe_viewer.right", "Right side")
                        : Component.translatableWithFallback("weaversparadise.recipe_viewer.left", "Left side"), 4, 15, 0x404040),
                new Label(Component.translatableWithFallback("weaversparadise.recipe_viewer.dye_uses", "Uses 1 charge per dye"), 4, 78, 0x404040),
                new Label(Component.translatableWithFallback("weaversparadise.recipe_viewer.stencil_return", "Stencil is retained"), 4, 89, 0x404040)));
    }

    private static ItemStack bottle(DyeItemData data) {
        ItemStack stack = WeaversParadiseItems.BOTTLED_DYE.get().getDefaultInstance();
        stack.set(WeaversParadiseComponents.DYE_ITEM_DATA.get(), data);
        return stack;
    }
}
