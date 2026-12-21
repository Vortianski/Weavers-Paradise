package xox.labvorty.weaversparadise.neoforge.gui.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;
import xox.labvorty.weaversparadise.neoforge.data.network.ClothcraftingNetworkPacket;

public class ClothcraftingScreen extends xox.labvorty.weaversparadise.gui.screen.ClothcraftingScreen {
    public ClothcraftingScreen(ClothcraftingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void send(Action action) {
        PacketDistributor.sendToServer(ClothcraftingNetworkPacket.command(
                ClothcraftingNetworkPacket.Action.valueOf(action.name()), menu.getBlockPos()
        ));
    }

    public void applyServerState(ClothcraftingNetworkPacket packet) {
        applyServerState(packet.running(), packet.time(), packet.score(), packet.streak(), packet.modifier(), packet.rewards());
    }
}
