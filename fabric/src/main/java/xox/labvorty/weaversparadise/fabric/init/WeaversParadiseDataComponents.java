package xox.labvorty.weaversparadise.fabric.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;

public class WeaversParadiseDataComponents {
    public static final DataComponentType<Integer> QUALITY = register(
            "quality",
            DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<SingleSidedClothingData> SINGLE_SIDED_CLOTHING_DATA = register(
            "single_sided_clothing_data",
            DataComponentType.<SingleSidedClothingData>builder()
                    .persistent(SingleSidedClothingData.CODEC)
                    .networkSynchronized(SingleSidedClothingData.STREAM_CODEC)
    );
    public static final DataComponentType<DoubleSidedClothingData> DOUBLE_SIDED_CLOTHING_DATA = register(
            "double_sided_clothing_data",
            DataComponentType.<DoubleSidedClothingData>builder()
                    .persistent(DoubleSidedClothingData.CODEC)
                    .networkSynchronized(DoubleSidedClothingData.STREAM_CODEC)
    );
    public static final DataComponentType<DyeItemData> DYE_ITEM_DATA = register(
            "dye_item_data",
            DataComponentType.<DyeItemData>builder()
                    .persistent(DyeItemData.CODEC)
                    .networkSynchronized(DyeItemData.STREAM_CODEC)
    );

    public static <T> DataComponentType<T> register(
            String name,
            DataComponentType.Builder<T> builder
    ) {
        return Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                builder.build()
        );
    }

    public static final DataComponentType<Integer> DYE_USES = register(
            "dye_uses", DataComponentType.<Integer>builder()
                    .persistent(Codec.intRange(0, 10))
                    .networkSynchronized(ByteBufCodecs.INT)
    );

    public static final DataComponentType<CosmeticPartsData> COSMETIC_PARTS = register(
            "cosmetic_parts", DataComponentType.<CosmeticPartsData>builder()
                    .persistent(CosmeticPartsData.CODEC)
                    .networkSynchronized(CosmeticPartsData.STREAM_CODEC)
    );
    public static final DataComponentType<ResourceLocation> COSMETIC_SOURCE = register(
            "cosmetic_source", DataComponentType.<ResourceLocation>builder()
                    .persistent(ResourceLocation.CODEC)
                    .networkSynchronized(ResourceLocation.STREAM_CODEC)
    );

    public static void register() {
        WeaversParadiseComponents.COSMETIC_PARTS = () -> COSMETIC_PARTS;
        WeaversParadiseComponents.COSMETIC_SOURCE = () -> COSMETIC_SOURCE;
        WeaversParadiseComponents.DYE_USES = () -> DYE_USES;

        WeaversParadiseComponents.QUALITY = () -> QUALITY;
        WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA = () -> SINGLE_SIDED_CLOTHING_DATA;
        WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA = () -> DOUBLE_SIDED_CLOTHING_DATA;
        WeaversParadiseComponents.DYE_ITEM_DATA = () -> DYE_ITEM_DATA;
    }
}
