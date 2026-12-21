package xox.labvorty.weaversparadise.data.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;

public record ClothingSideData(
        String stencil,
        String dyeTypeOne,
        String dyeTypeTwo,
        int colorPrimaryOne,
        int colorPrimaryTwo,
        int colorSecondaryOne,
        int colorSecondaryTwo,
        int lightValueOne,
        int lightValueTwo
) {
    public ClothingSideData {
        if ("redstone".equals(dyeTypeOne)) {
            lightValueOne = Mth.clamp(lightValueOne, 0, 15);
            colorPrimaryOne = DyeItemData.redstoneColor(lightValueOne);
        }

        if ("redstone".equals(dyeTypeTwo)) {
            lightValueTwo = Mth.clamp(lightValueTwo, 0, 15);
            colorPrimaryTwo = DyeItemData.redstoneColor(lightValueTwo);
        }
    }

    public static final Codec<ClothingSideData> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.STRING.optionalFieldOf("stencil", "default").forGetter(ClothingSideData::stencil),
                    Codec.STRING.optionalFieldOf("dyeTypeOne", "default").forGetter(ClothingSideData::dyeTypeOne),
                    Codec.STRING.optionalFieldOf("dyeTypeTwo", "default").forGetter(ClothingSideData::dyeTypeTwo),
                    Codec.INT.optionalFieldOf("colorPrimaryOne", 0xFFFFFFFF).forGetter(ClothingSideData::colorPrimaryOne),
                    Codec.INT.optionalFieldOf("colorPrimaryTwo", 0xFFFFFFFF).forGetter(ClothingSideData::colorPrimaryTwo),
                    Codec.INT.optionalFieldOf("colorSecondaryOne", 0xFFFFFFFF).forGetter(ClothingSideData::colorSecondaryOne),
                    Codec.INT.optionalFieldOf("colorSecondaryTwo", 0xFFFFFFFF).forGetter(ClothingSideData::colorSecondaryTwo),
                    Codec.INT.optionalFieldOf("lightValueOne", 15).forGetter(ClothingSideData::lightValueOne),
                    Codec.INT.optionalFieldOf("lightValueTwo", 15).forGetter(ClothingSideData::lightValueTwo)
            ).apply(instance, ClothingSideData::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ClothingSideData> STREAM_CODEC = StreamCodec.of(
            ClothingSideData::encode,
            ClothingSideData::decode
    );

    private static void encode(RegistryFriendlyByteBuf buffer, ClothingSideData data) {
        buffer.writeUtf(data.stencil());
        buffer.writeUtf(data.dyeTypeOne());
        buffer.writeUtf(data.dyeTypeTwo());

        buffer.writeInt(data.colorPrimaryOne());
        buffer.writeInt(data.colorPrimaryTwo());
        buffer.writeInt(data.colorSecondaryOne());
        buffer.writeInt(data.colorSecondaryTwo());

        buffer.writeVarInt(data.lightValueOne());
        buffer.writeVarInt(data.lightValueTwo());
    }

    private static ClothingSideData decode(RegistryFriendlyByteBuf buffer) {
        return new ClothingSideData(
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readInt(),
                buffer.readInt(),
                buffer.readInt(),
                buffer.readInt(),
                buffer.readVarInt(),
                buffer.readVarInt()
        );
    }
}