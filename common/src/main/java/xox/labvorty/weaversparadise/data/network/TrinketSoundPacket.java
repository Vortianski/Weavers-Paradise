package xox.labvorty.weaversparadise.data.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.List;

public record TrinketSoundPacket() implements CustomPacketPayload {
    public static final Type<TrinketSoundPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath("weaversparadise", "trinket_sound")
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, TrinketSoundPacket> STREAM_CODEC = StreamCodec.of(
            (buffer, packet) -> {},
            buffer -> new TrinketSoundPacket()
    );

    @Override
    public Type<TrinketSoundPacket> type() {
        return TYPE;
    }

    public void handle(ServerPlayer player) {
        if (!player.isAlive() || player.isSpectator()) {
            return;
        }

        ItemStack stack = EquipmentItems.find(player, "choker_trinket");
        List<SoundEvent> sounds = stack.is(WeaversParadiseItems.BELL.get())
                ? List.of(WeaversParadiseSoundEvents.BELL)
                : ChokerAccessoryItem.getSounds(stack);

        if (sounds.isEmpty()) {
            return;
        }
        player.level().playSound(
                null,
                player.getX(), player.getY(), player.getZ(),
                sounds.get(player.getRandom().nextInt(sounds.size())),
                SoundSource.NEUTRAL,
                1.0F,
                0.9F + player.getRandom().nextFloat() * 0.2F
        );
    }
}
