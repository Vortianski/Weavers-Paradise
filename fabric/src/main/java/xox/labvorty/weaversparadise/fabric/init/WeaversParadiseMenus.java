package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.gui.menu.*;

public class WeaversParadiseMenus {
    public static final MenuType<ClothcraftingMenu> CLOTHCRAFTING = Registry.register(
            BuiltInRegistries.MENU,
            ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "clothcrafting"),
            new MenuType<>(ClothcraftingMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    public static final MenuType<PlushieSkinMenu> PLUSHIE_SKIN = Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "plushie_skin"), new MenuType<>(PlushieSkinMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final MenuType<SpinningJennyMenu> SPINNING_JENNY = Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "spinning_jenny"), new MenuType<>(SpinningJennyMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final MenuType<DyemakingMenu> DYEMAKING = Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "dyemaking"), new MenuType<>(DyemakingMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final MenuType<DyeingBarrelMenu> DYEING_BARREL = Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "dyeing"), new MenuType<>(DyeingBarrelMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static final MenuType<CosmeticStitchingMenu> COSMETIC_STITCHING = Registry.register(
            BuiltInRegistries.MENU,
            ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "cosmetic_stitching"),
            new MenuType<>(CosmeticStitchingMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    public static void register() {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.CLOTHCRAFTING = () -> CLOTHCRAFTING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.PLUSHIE_SKIN = () -> PLUSHIE_SKIN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.SPINNING_JENNY = () -> SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.DYEMAKING = () -> DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.COSMETIC_STITCHING = () -> COSMETIC_STITCHING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.DYEING_BARREL = () -> DYEING_BARREL;
    }
}
