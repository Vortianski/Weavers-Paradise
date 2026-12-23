package xox.labvorty.weaversparadise.cinit;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;

import java.util.function.Supplier;

public class WeaversParadiseComponents {
    public static Supplier<DataComponentType<CosmeticPartsData>> COSMETIC_PARTS;
    public static Supplier<DataComponentType<ResourceLocation>> COSMETIC_SOURCE;
    public static Supplier<DataComponentType<Integer>> QUALITY;
    public static Supplier<DataComponentType<SingleSidedClothingData>> SINGLE_SIDED_CLOTHING_DATA;
    public static Supplier<DataComponentType<DoubleSidedClothingData>> DOUBLE_SIDED_CLOTHING_DATA;
    public static Supplier<DataComponentType<DyeItemData>> DYE_ITEM_DATA;
    public static Supplier<DataComponentType<Integer>> DYE_USES;
}
