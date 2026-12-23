package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import xox.labvorty.vortylib.VortyLib;
import xox.labvorty.weaversparadise.compat.guided.GuidedCompat;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.data.network.OpenUpperWearPacket;
import xox.labvorty.weaversparadise.data.network.PlushieSkinPacket;
import xox.labvorty.weaversparadise.data.network.TrinketSoundPacket;
import xox.labvorty.weaversparadise.data.registries.initializers.*;
import xox.labvorty.weaversparadise.neoforge.data.network.ClothcraftingNetworkPacket;

@EventBusSubscriber
public class WeaversParadiseInitialization {
    public static void registerPlushiePacket(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                TrinketSoundPacket.TYPE,
                TrinketSoundPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        packet.handle(player);
                    }
                })
        );

        event.registrar("1").playToServer(
                OpenUpperWearPacket.TYPE,
                OpenUpperWearPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) {
                        packet.handle(player);
                    }
                })
        );

        event.registrar("1").playToServer(
                PlushieSkinPacket.TYPE,
                PlushieSkinPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) packet.handle(player);
                }));
    }

    @SubscribeEvent
    public static void common(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            VortyLib.addNetworkMessage(
                    ClothcraftingNetworkPacket.TYPE,
                    ClothcraftingNetworkPacket.STREAM_CODEC,
                    ClothcraftingNetworkPacket::handle
            );

            BuiltInStencils.register();
            BuiltInClothcraftingModifiers.register(
                    WeaversParadiseItems.COMBO_THREAD.get(),
                    WeaversParadiseItems.SPEED_THREAD.get(),
                    WeaversParadiseItems.PRECISION_NEEDLE.get()
            );
        });
    }

    @SubscribeEvent
    public static void client(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            BuiltInDyeTypes.register();
            BuiltInModels.register();
            BuiltInTextures.register();
            BuiltInStencils.register();
        });
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!player.getData(WeaversParadiseAttachments.FIRST_JOIN.get())) {
            return;
        }

        if (WeaversConfig.giveGuidebookOnFirstJoin.getAsBoolean() && ModList.get().isLoaded("guided")) {
            GuidedCompat.giveGuidebook(player);
        }

        player.setData(WeaversParadiseAttachments.FIRST_JOIN.get(), false);
    }
}
