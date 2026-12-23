package xox.labvorty.weaversparadise.neoforge.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;

public class WeaversParadiseDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> QUALITY = DATA_COMPONENTS.register(
            "quality",
            () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.INT)
                    .build()
    );
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<SingleSidedClothingData>> SINGLE_SIDED_CLOTHING_DATA = DATA_COMPONENTS.register(
            "single_sided_clothing_data",
            () -> DataComponentType.<SingleSidedClothingData>builder()
                    .persistent(SingleSidedClothingData.CODEC)
                    .networkSynchronized(SingleSidedClothingData.STREAM_CODEC)
                    .build()
    );
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<DoubleSidedClothingData>> DOUBLE_SIDED_CLOTHING_DATA = DATA_COMPONENTS.register(
            "double_sided_clothing_data",
            () -> DataComponentType.<DoubleSidedClothingData>builder()
                    .persistent(DoubleSidedClothingData.CODEC)
                    .networkSynchronized(DoubleSidedClothingData.STREAM_CODEC)
                    .build()
    );
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<DyeItemData>> DYE_ITEM_DATA = DATA_COMPONENTS.register(
            "dye_item_data",
            () -> DataComponentType.<DyeItemData>builder()
                    .persistent(DyeItemData.CODEC)
                    .networkSynchronized(DyeItemData.STREAM_CODEC)
                    .build()
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> DYE_USES = DATA_COMPONENTS.register(
            "dye_uses", () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.intRange(0, 10))
                    .networkSynchronized(ByteBufCodecs.INT)
                    .build()
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CosmeticPartsData>> COSMETIC_PARTS = DATA_COMPONENTS.register(
            "cosmetic_parts", () -> DataComponentType.<CosmeticPartsData>builder()
                    .persistent(CosmeticPartsData.CODEC)
                    .networkSynchronized(CosmeticPartsData.STREAM_CODEC)
                    .build()
    );
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> COSMETIC_SOURCE = DATA_COMPONENTS.register(
            "cosmetic_source", () -> DataComponentType.<ResourceLocation>builder()
                    .persistent(ResourceLocation.CODEC)
                    .networkSynchronized(ResourceLocation.STREAM_CODEC)
                    .build()
    );

    public static void register(IEventBus modEventBus) {
        WeaversParadiseComponents.COSMETIC_PARTS = COSMETIC_PARTS;
        WeaversParadiseComponents.COSMETIC_SOURCE = COSMETIC_SOURCE;
        WeaversParadiseComponents.DYE_USES = DYE_USES;

        DATA_COMPONENTS.register(modEventBus);
        WeaversParadiseComponents.QUALITY = QUALITY;
        WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA = SINGLE_SIDED_CLOTHING_DATA;
        WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA = DOUBLE_SIDED_CLOTHING_DATA;
        WeaversParadiseComponents.DYE_ITEM_DATA = DYE_ITEM_DATA;
    }
}
