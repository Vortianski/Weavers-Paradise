package xox.labvorty.weaversparadise.cinit;

import xox.labvorty.weaversparadise.gui.menu.DyeingBarrelMenu;

import xox.labvorty.weaversparadise.gui.menu.DyemakingMenu;

import xox.labvorty.weaversparadise.gui.menu.SpinningJennyMenu;

import net.minecraft.world.inventory.MenuType;
import xox.labvorty.weaversparadise.gui.menu.PlushieSkinMenu;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;

import java.util.function.Supplier;

public class WeaversParadiseMenus {
    public static Supplier<MenuType<ClothcraftingMenu>> CLOTHCRAFTING;
    public static Supplier<MenuType<PlushieSkinMenu>> PLUSHIE_SKIN;
    public static Supplier<MenuType<SpinningJennyMenu>> SPINNING_JENNY;
    public static Supplier<MenuType<DyemakingMenu>> DYEMAKING;
    public static Supplier<MenuType<DyeingBarrelMenu>> DYEING_BARREL;
}
