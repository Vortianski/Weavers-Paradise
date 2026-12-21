package xox.labvorty.weaversparadise.fabric.data.fabric_network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.vortylib.utilities.VortyLibUtilities;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;

import java.util.ArrayList;
import java.util.List;

public record ClothcraftingNetworkPacket(
        Action action, int menuId, int time, int score, int streak,
        boolean running, ItemStack modifier, List<ItemStack> rewards
) implements CustomPacketPayload {
    public enum Action { REQUEST, START, SCORE, MISTAKE, CLAIM, FINISH, SYNC }

    public static final Type<ClothcraftingNetworkPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "clothcrafting_network_packet"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ClothcraftingNetworkPacket> STREAM_CODEC = StreamCodec.of(
            (buffer, packet) -> {
                buffer.writeEnum(packet.action());
                buffer.writeVarInt(packet.menuId());
                buffer.writeVarInt(packet.time());
                buffer.writeVarInt(packet.score());
                buffer.writeVarInt(packet.streak());
                buffer.writeBoolean(packet.running());
                ItemStack.OPTIONAL_STREAM_CODEC.encode(buffer, packet.modifier());
                buffer.writeVarInt(packet.rewards().size());
                for (ItemStack stack : packet.rewards()) {
                    ItemStack.OPTIONAL_STREAM_CODEC.encode(buffer, stack);
                }
            },
            buffer -> {
                Action action = buffer.readEnum(Action.class);
                int menuId = buffer.readVarInt();
                int time = buffer.readVarInt();
                int score = buffer.readVarInt();
                int streak = buffer.readVarInt();
                boolean running = buffer.readBoolean();
                ItemStack modifier = ItemStack.OPTIONAL_STREAM_CODEC.decode(buffer);
                int size = buffer.readVarInt();
                if (size < 0 || size > 256) throw new IllegalArgumentException("Invalid reward count");
                List<ItemStack> rewards = new ArrayList<>(size);
                for (int i = 0; i < size; i++) rewards.add(ItemStack.OPTIONAL_STREAM_CODEC.decode(buffer));
                return new ClothcraftingNetworkPacket(action, menuId, time, score, streak, running, modifier, rewards);
            }
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static ClothcraftingNetworkPacket command(Action action, int menuId) {
        return new ClothcraftingNetworkPacket(action, menuId, 0, 0, 0, false, ItemStack.EMPTY, List.of());
    }

    public static void handleServer(ClothcraftingNetworkPacket packet, ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            ServerPlayer player = context.player();
            if (!(player.containerMenu instanceof ClothcraftingMenu menu)
                    || menu.containerId != packet.menuId() || !menu.stillValid(player)) return;

            ClothcraftingBlockEntity entity = menu.getBlockEntity();
            if (entity == null) return;

            switch (packet.action()) {
                case REQUEST -> {}
                case START -> entity.startGame();
                case SCORE -> entity.incrementScore();
                case MISTAKE -> entity.resetStreak();
                case FINISH -> entity.finishGame();
                case CLAIM -> {
                    for (ItemStack stack : entity.claimRewards()) {
                        VortyLibUtilities.tryInsertOrDrop(player, stack.copy());
                    }
                }
                case SYNC -> { return; }
            }

            ServerPlayNetworking.send(player, new ClothcraftingNetworkPacket(
                    Action.SYNC, menu.containerId, entity.getGameTime(), entity.getGameScore(), entity.getStreak(),
                    entity.getGameOn(), entity.getActiveModifier(), entity.getItemsList()
            ));
        });
    }
}
