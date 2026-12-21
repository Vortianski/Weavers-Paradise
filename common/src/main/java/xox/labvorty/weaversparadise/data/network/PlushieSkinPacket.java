package xox.labvorty.weaversparadise.data.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import xox.labvorty.weaversparadise.gui.menu.PlushieSkinMenu;

public record PlushieSkinPacket(int menuId, String username) implements CustomPacketPayload {
    public static final Type<PlushieSkinPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath("weaversparadise", "plushie_skin"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PlushieSkinPacket> STREAM_CODEC = StreamCodec.of(
            (buffer, packet) -> {
                buffer.writeVarInt(packet.menuId());
                buffer.writeUtf(packet.username(), 16);
            },
            buffer -> new PlushieSkinPacket(buffer.readVarInt(), buffer.readUtf(16))
    );

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public void handle(ServerPlayer player) {
        if (player.containerMenu instanceof PlushieSkinMenu menu && menu.containerId == menuId)
            menu.submit(player, username);
    }
}
