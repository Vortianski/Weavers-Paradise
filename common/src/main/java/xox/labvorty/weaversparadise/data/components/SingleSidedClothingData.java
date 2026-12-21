package xox.labvorty.weaversparadise.data.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.Optional;

public record SingleSidedClothingData(
        ClothingSideData side,
        boolean flag,
        CompoundTag additionalData
) {
    public static final Codec<SingleSidedClothingData> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    ClothingSideData.CODEC.fieldOf("side").forGetter(SingleSidedClothingData::side),
                    Codec.BOOL.optionalFieldOf("flag", false).forGetter(SingleSidedClothingData::flag),
                    CompoundTag.CODEC.optionalFieldOf("additionalData")
                            .forGetter(data -> Optional.of(data.additionalData()))
            ).apply(instance, (side, flag, additionalData) ->
                    new SingleSidedClothingData(
                            side,
                            flag,
                            additionalData.orElseGet(CompoundTag::new)
                    )
            )
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SingleSidedClothingData> STREAM_CODEC = StreamCodec.of(
            SingleSidedClothingData::encode,
            SingleSidedClothingData::decode
    );

    public SingleSidedClothingData {
        additionalData = additionalData == null ? new CompoundTag() : additionalData.copy();
    }

    @Override
    public CompoundTag additionalData() {
        return additionalData.copy();
    }

    private static void encode(RegistryFriendlyByteBuf buffer, SingleSidedClothingData data) {
        ClothingSideData.STREAM_CODEC.encode(buffer, data.side());
        buffer.writeBoolean(data.flag);
        buffer.writeNbt(data.additionalData());
    }

    private static SingleSidedClothingData decode(RegistryFriendlyByteBuf buffer) {
        ClothingSideData side = ClothingSideData.STREAM_CODEC.decode(buffer);
        boolean flag = buffer.readBoolean();
        CompoundTag additionalData = buffer.readNbt();

        return new SingleSidedClothingData(
                side,
                flag,
                additionalData == null ? new CompoundTag() : additionalData
        );
    }
}