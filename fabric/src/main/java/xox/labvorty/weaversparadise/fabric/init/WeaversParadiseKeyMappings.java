package xox.labvorty.weaversparadise.fabric.init;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;
import xox.labvorty.weaversparadise.fabric.utilities.NonConflictMapping;
import xox.labvorty.weaversparadise.data.network.OpenUpperWearPacket;
import xox.labvorty.weaversparadise.data.network.TrinketSoundPacket;

public class WeaversParadiseKeyMappings {
    public static NonConflictMapping MINIGAME_UP;
    public static NonConflictMapping MINIGAME_DOWN;
    public static NonConflictMapping MINIGAME_LEFT;
    public static NonConflictMapping MINIGAME_RIGHT;
    public static KeyMapping OPEN_UPPER_WEAR_BUTTON;
    public static KeyMapping TRINKET_SOUND;

    public static void register() {
        MINIGAME_UP = (NonConflictMapping)KeyBindingHelper.registerKeyBinding(
                new NonConflictMapping(
                        "weaversparadise.minigame.up",
                        GLFW.GLFW_KEY_UP,
                        "weaversparadise"
                )
        );
        MINIGAME_DOWN = (NonConflictMapping)KeyBindingHelper.registerKeyBinding(
                new NonConflictMapping(
                        "weaversparadise.minigame.down",
                        GLFW.GLFW_KEY_DOWN,
                        "weaversparadise"
                )
        );
        MINIGAME_LEFT = (NonConflictMapping)KeyBindingHelper.registerKeyBinding(
                new NonConflictMapping(
                        "weaversparadise.minigame.left",
                        GLFW.GLFW_KEY_LEFT,
                        "weaversparadise"
                )
        );
        MINIGAME_RIGHT = (NonConflictMapping)KeyBindingHelper.registerKeyBinding(
                new NonConflictMapping(
                        "weaversparadise.minigame.right",
                        GLFW.GLFW_KEY_RIGHT,
                        "weaversparadise"
                )
        );
        OPEN_UPPER_WEAR_BUTTON = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "weaversparadise.keybind.open_upper_wear",
                        GLFW.GLFW_KEY_LEFT_BRACKET,
                        "weaversparadise"
                )
        );

        TRINKET_SOUND = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "weaversparadise.keybind.trinket_sound",
                        GLFW.GLFW_KEY_X,
                        "weaversparadise"
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (TRINKET_SOUND.consumeClick()) {
                if (client.player != null && client.screen == null
                        && ClientPlayNetworking.canSend(TrinketSoundPacket.TYPE)) {
                    ClientPlayNetworking.send(new TrinketSoundPacket());
                }
            }

            while (OPEN_UPPER_WEAR_BUTTON.consumeClick()) {
                if (client.player != null && client.screen == null
                        && ClientPlayNetworking.canSend(OpenUpperWearPacket.TYPE)) {
                    ClientPlayNetworking.send(new OpenUpperWearPacket());
                }
            }
        });

        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_UP = () -> MINIGAME_UP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_DOWN = () -> MINIGAME_DOWN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_LEFT = () -> MINIGAME_LEFT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings.MINIGAME_RIGHT = () -> MINIGAME_RIGHT;
    }
}
