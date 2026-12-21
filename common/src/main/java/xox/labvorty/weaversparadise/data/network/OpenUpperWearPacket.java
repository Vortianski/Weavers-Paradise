package xox.labvorty.weaversparadise.data.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingDataMigration;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

public record OpenUpperWearPacket() implements CustomPacketPayload {
    public static final Type<OpenUpperWearPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "open_upper_wear")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, OpenUpperWearPacket> STREAM_CODEC = StreamCodec.of(
            (buffer, packet) -> {},
            buffer -> new OpenUpperWearPacket()
    );

    @Override
    public Type<OpenUpperWearPacket> type() {
        return TYPE;
    }

    public void handle(ServerPlayer player) {
        if (player.isSpectator() || !player.isAlive()) {
            return;
        }

        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack changed = toggle(chest);
        if (changed != chest) {
            player.setItemSlot(EquipmentSlot.CHEST, changed);
        }

        EquipmentItems.updateSlot(player, "upperwear", OpenUpperWearPacket::toggle);
    }

    private static ItemStack toggle(ItemStack stack) {
        if (!(stack.getItem() instanceof Upperwear upperwear)) {
            return stack;
        }

        switch (upperwear.getType()) {
            case SHIRT, HOODIE, CROP_TOP_LONG_SLEEVED -> {}
            default -> {
                return stack;
            }
        }

        ItemStack updated = stack.copy();
        ClothingDataMigration.migrateSingle(updated);
        SingleSidedClothingData data = updated.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());

        if (data == null) {
            return stack;
        }

        updated.set(
                WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                new SingleSidedClothingData(data.side(), !data.flag(), data.additionalData())
        );

        return updated;
    }
}
