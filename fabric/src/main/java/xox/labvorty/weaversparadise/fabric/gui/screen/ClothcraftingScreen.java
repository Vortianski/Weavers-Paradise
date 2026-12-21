package xox.labvorty.weaversparadise.fabric.gui.screen;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import xox.labvorty.weaversparadise.fabric.data.fabric_network.ClothcraftingNetworkPacket;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;

public class ClothcraftingScreen extends xox.labvorty.weaversparadise.gui.screen.ClothcraftingScreen {
    public ClothcraftingScreen(ClothcraftingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void send(Action action) {
        ClientPlayNetworking.send(ClothcraftingNetworkPacket.command(
                ClothcraftingNetworkPacket.Action.valueOf(action.name()), menu.containerId
        ));
    }

    public void applyServerState(ClothcraftingNetworkPacket packet) {
        if (packet.action() != ClothcraftingNetworkPacket.Action.SYNC || packet.menuId() != menu.containerId) {
            return;
        }
        applyServerState(packet.running(), packet.time(), packet.score(), packet.streak(), packet.modifier(), packet.rewards());
    }
}
