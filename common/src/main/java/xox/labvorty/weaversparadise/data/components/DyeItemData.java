package xox.labvorty.weaversparadise.data.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;

public record DyeItemData(
        String dyeType,
        int primaryColor,
        int secondaryColor,
        int lightValue
) {
    public static int redstoneColor(int lightValue) {
        int red = Mth.lerpInt(Mth.clamp(lightValue, 0, 15) / 15.0F, 100, 255);
        return 0xFF000000 | red << 16;
    }

    public DyeItemData {
        if ("redstone".equals(dyeType)) {
            lightValue = Mth.clamp(lightValue, 0, 15);
            primaryColor = redstoneColor(lightValue);
        }
    }

    public static final Codec<DyeItemData> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.STRING.optionalFieldOf("dyeType", "default").forGetter(DyeItemData::dyeType),
                    Codec.INT.optionalFieldOf("primaryColor", 0xFFFFFFFF).forGetter(DyeItemData::primaryColor),
                    Codec.INT.optionalFieldOf("secondaryColor", 0xFFFFFFFF).forGetter(DyeItemData::secondaryColor),
                    Codec.INT.optionalFieldOf("lightValue", 15).forGetter(DyeItemData::lightValue)
            ).apply(instance, DyeItemData::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, DyeItemData> STREAM_CODEC = StreamCodec.of(
            DyeItemData::encode,
            DyeItemData::decode
    );

    private static void encode(RegistryFriendlyByteBuf buffer, DyeItemData data) {
        buffer.writeUtf(data.dyeType);
        buffer.writeInt(data.primaryColor);
        buffer.writeInt(data.secondaryColor);
        buffer.writeInt(data.lightValue);
    }

    private static DyeItemData decode(RegistryFriendlyByteBuf buffer) {
        return new DyeItemData(
                buffer.readUtf(),
                buffer.readInt(),
                buffer.readInt(),
                buffer.readInt()
        );
    }
}