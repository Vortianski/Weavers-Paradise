package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.gui.menu.*;

public class WeaversParadiseMenus {
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<ClothcraftingMenu>> CLOTHCRAFTING = MENUS.register(
            "clothcrafting",
            () -> IMenuTypeExtension.create(ClothcraftingMenu::new)
    );

    public static final DeferredHolder<MenuType<?>, MenuType<PlushieSkinMenu>> PLUSHIE_SKIN = MENUS.register("plushie_skin", () -> new MenuType<>(PlushieSkinMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final DeferredHolder<MenuType<?>, MenuType<SpinningJennyMenu>> SPINNING_JENNY = MENUS.register("spinning_jenny", () -> new MenuType<>(SpinningJennyMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final DeferredHolder<MenuType<?>, MenuType<DyemakingMenu>> DYEMAKING = MENUS.register("dyemaking", () -> new MenuType<>(DyemakingMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final DeferredHolder<MenuType<?>, MenuType<DyeingBarrelMenu>> DYEING_BARREL = MENUS.register("dyeing", () -> new MenuType<>(DyeingBarrelMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static final DeferredHolder<MenuType<?>, MenuType<CosmeticStitchingMenu>> COSMETIC_STITCHING = MENUS.register(
            "cosmetic_stitching",
            () -> new MenuType<>(CosmeticStitchingMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    public static void register(IEventBus modEventBus) {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.PLUSHIE_SKIN = PLUSHIE_SKIN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.SPINNING_JENNY = SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.DYEMAKING = DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.COSMETIC_STITCHING = COSMETIC_STITCHING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.DYEING_BARREL = DYEING_BARREL;

        MENUS.register(modEventBus);
        xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus.CLOTHCRAFTING = CLOTHCRAFTING;
    }
}
