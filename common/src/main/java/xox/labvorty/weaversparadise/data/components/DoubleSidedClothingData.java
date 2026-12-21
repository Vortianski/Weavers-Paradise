package xox.labvorty.weaversparadise.data.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.Optional;

public record DoubleSidedClothingData(
        ClothingSideData left,
        ClothingSideData right,
        boolean flag,
        CompoundTag additionalData
) {
    public static final Codec<DoubleSidedClothingData> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    ClothingSideData.CODEC.fieldOf("left").forGetter(DoubleSidedClothingData::left),
                    ClothingSideData.CODEC.fieldOf("right").forGetter(DoubleSidedClothingData::right),
                    Codec.BOOL.optionalFieldOf("flag", false).forGetter(DoubleSidedClothingData::flag),
                    CompoundTag.CODEC.optionalFieldOf("additionalData")
                            .forGetter(data -> Optional.of(data.additionalData()))
            ).apply(instance, (left, right, flag, additionalData) ->
                    new DoubleSidedClothingData(
                            left,
                            right,
                            flag,
                            additionalData.orElseGet(CompoundTag::new)
                    )
            )
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, DoubleSidedClothingData> STREAM_CODEC = StreamCodec.of(
            DoubleSidedClothingData::encode,
            DoubleSidedClothingData::decode
    );

    public DoubleSidedClothingData {
        additionalData = additionalData == null ? new CompoundTag() : additionalData.copy();
    }

    @Override
    public CompoundTag additionalData() {
        return additionalData.copy();
    }

    private static void encode(RegistryFriendlyByteBuf buffer, DoubleSidedClothingData data) {
        ClothingSideData.STREAM_CODEC.encode(buffer, data.left());
        ClothingSideData.STREAM_CODEC.encode(buffer, data.right());
        buffer.writeBoolean(data.flag);
        buffer.writeNbt(data.additionalData());
    }

    private static DoubleSidedClothingData decode(RegistryFriendlyByteBuf buffer) {
        ClothingSideData left = ClothingSideData.STREAM_CODEC.decode(buffer);
        ClothingSideData right = ClothingSideData.STREAM_CODEC.decode(buffer);
        boolean flag = buffer.readBoolean();
        CompoundTag additionalData = buffer.readNbt();

        return new DoubleSidedClothingData(
                left,
                right,
                flag,
                additionalData == null ? new CompoundTag() : additionalData
        );
    }
}