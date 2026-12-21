package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;
import xox.labvorty.weaversparadise.data.network.OpenUpperWearPacket;
import xox.labvorty.weaversparadise.data.network.TrinketSoundPacket;
import xox.labvorty.weaversparadise.neoforge.utilities.NonConflictMapping;

@EventBusSubscriber(value = Dist.CLIENT)
public class WeaversParadiseKeyMappings {
    public static final NonConflictMapping MINIGAME_UP = new NonConflictMapping(
            "weaversparadise.minigame.up",
            GLFW.GLFW_KEY_W,
            "weaversparadise"
    );
    public static final NonConflictMapping MINIGAME_DOWN = new NonConflictMapping(
            "weaversparadise.minigame.down",
            GLFW.GLFW_KEY_S,
            "weaversparadise"
    );
    public static final NonConflictMapping MINIGAME_LEFT = new NonConflictMapping(
            "weaversparadise.minigame.left",
            GLFW.GLFW_KEY_A,
            "weaversparadise"
    );
    public static final NonConflictMapping MINIGAME_RIGHT = new NonConflictMapping(
            "weaversparadise.minigame.right",
            GLFW.GLFW_KEY_D,
            "weaversparadise"
    );

    public static final KeyMapping OPEN_UPPER_WEAR_BUTTON = new KeyMapping(
            "weaversparadise.keybind.open_upper_wear",
            GLFW.GLFW_KEY_LEFT_BRACKET,
            "weaversparadise"
    );

    public static final KeyMapping TRINKET_SOUND = new KeyMapping(
            "weaversparadise.keybind.trinket_sound",
            GLFW.GLFW_KEY_X,
            "weaversparadise"
    );

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(MINIGAME_UP);
        event.register(MINIGAME_DOWN);
        event.register(MINIGAME_LEFT);
        event.register(MINIGAME_RIGHT);
        event.register(OPEN_UPPER_WEAR_BUTTON);
        event.register(TRINKET_SOUND);
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_UP = () -> MINIGAME_UP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_DOWN = () -> MINIGAME_DOWN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_LEFT = () -> MINIGAME_LEFT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_RIGHT = () -> MINIGAME_RIGHT;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        while (TRINKET_SOUND.consumeClick()) {
            if (minecraft.player != null && minecraft.getConnection() != null && minecraft.screen == null) {
                PacketDistributor.sendToServer(new TrinketSoundPacket());
            }
        }

        while (OPEN_UPPER_WEAR_BUTTON.consumeClick()) {
            if (minecraft.player != null && minecraft.getConnection() != null && minecraft.screen == null) {
                PacketDistributor.sendToServer(new OpenUpperWearPacket());
            }
        }
    }
}
