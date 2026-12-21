package xox.labvorty.weaversparadise.neoforge.data.network;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import xox.labvorty.vortylib.utilities.VortyLibUtilities;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;
import xox.labvorty.weaversparadise.neoforge.gui.screen.ClothcraftingScreen;

import java.util.ArrayList;
import java.util.List;

public record ClothcraftingNetworkPacket(Action action, BlockPos pos,
                                         int time, int score, int streak, boolean running, ItemStack modifier,
                                         List<ItemStack> rewards) implements CustomPacketPayload {
    public enum Action { REQUEST, START, SCORE, MISTAKE, CLAIM, FINISH, SYNC }
    public static final Type<ClothcraftingNetworkPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "clothcrafting_network_packet"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ClothcraftingNetworkPacket> STREAM_CODEC =
            StreamCodec.of((buf, packet) -> {
                buf.writeEnum(packet.action);
                buf.writeBlockPos(packet.pos);
                buf.writeVarInt(packet.time);
                buf.writeVarInt(packet.score);
                buf.writeVarInt(packet.streak);
                ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, packet.modifier);
                buf.writeBoolean(packet.running);
                buf.writeVarInt(packet.rewards.size());
                for (ItemStack stack : packet.rewards) ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, stack);
            }, buf -> {
                Action action = buf.readEnum(Action.class);
                BlockPos pos = buf.readBlockPos();
                int time = buf.readVarInt();
                int score = buf.readVarInt();
                int streak = buf.readVarInt();
                ItemStack modifier = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
                boolean running = buf.readBoolean();
                int size = buf.readVarInt();
                if (size < 0 || size > 256) throw new IllegalArgumentException("Invalid reward count");
                ArrayList<ItemStack> rewards = new ArrayList<>(size);
                for (int i = 0; i < size; i++) rewards.add(ItemStack.OPTIONAL_STREAM_CODEC.decode(buf));
                return new ClothcraftingNetworkPacket(action, pos, time, score, streak, running, modifier, rewards);
            });

    public static ClothcraftingNetworkPacket command(Action action, BlockPos pos) {
        return new ClothcraftingNetworkPacket(action, pos, 0, 0, 0, false, ItemStack.EMPTY, List.of());
    }
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    private static ClothcraftingNetworkPacket snapshot(ClothcraftingBlockEntity entity) {
        return new ClothcraftingNetworkPacket(Action.SYNC, entity.getBlockPos(),
                entity.getGameTime(), entity.getGameScore(), entity.getStreak(), entity.getGameOn(), entity.getActiveModifier(), entity.getItemsList());
    }

    private static void server(ClothcraftingNetworkPacket packet, ServerPlayer player) {
        if (!(player.containerMenu instanceof ClothcraftingMenu menu)) {
            return;
        }
        ClothcraftingBlockEntity entity = menu.getBlockEntity();
        if (entity == null) {
            return;
        }
        if (player.distanceToSqr(entity.getBlockPos().getX() + .5, entity.getBlockPos().getY() + .5,
                entity.getBlockPos().getZ() + .5) > 64) return;
        switch (packet.action) {
            case START -> entity.startGame();
            case FINISH -> entity.finishGame();
            case SCORE -> entity.incrementScore();
            case MISTAKE -> entity.resetStreak();
            case CLAIM -> {
                for (ItemStack stack : entity.claimRewards()) {
                    ItemStack remainder = stack.copy();
                    VortyLibUtilities.tryInsertOrDrop(player, remainder);
                }
            }
            case REQUEST -> {}
            case SYNC -> { return; }
        }
        PacketDistributor.sendToPlayer(player, snapshot(entity));
    }

    private static void client(ClothcraftingNetworkPacket packet) {
        if (packet.action != Action.SYNC) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof ClothcraftingScreen screen) {
            screen.applyServerState(packet);
        }
    }
    public static void handle(ClothcraftingNetworkPacket packet,
            IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.flow() == PacketFlow.SERVERBOUND) {
                if (context.player() instanceof ServerPlayer player) server(packet, player);
            } else client(packet);
        });
    }
}
