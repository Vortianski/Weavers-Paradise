package xox.labvorty.weaversparadise.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.component.DyedItemColor;
import xox.labvorty.vortylib.VortyLibClientNetworking;
import xox.labvorty.vortylib.data.text.TextEffects;
import xox.labvorty.weaversparadise.data.config.CosmeticSkinLayers;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.registries.ModelCache;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInDyeTypes;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInModels;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInStencils;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInTextures;
import xox.labvorty.weaversparadise.data.tooltip_components.DoubleSidedTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.DyeTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.QualityTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.SingleSidedTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.DoubleSidedClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.DyeClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.QualityClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.SingleSidedClientTooltipComponent;
import xox.labvorty.weaversparadise.fabric.data.config.ClientConfigFabric;
import xox.labvorty.weaversparadise.fabric.data.fabric_network.ClothcraftingNetworkPacket;
import xox.labvorty.weaversparadise.fabric.gui.screen.ClothcraftingScreen;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseClient;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseConfigScreen;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseItems;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseKeyMappings;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.renderers.utilities.CosmeticPartModels;
import xox.labvorty.weaversparadise.utilities.TrinketUtilities;

public final class WeaversParadiseModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientConfigFabric.register();
        WeaversParadiseConfigScreen.register();
        WeaversParadiseClient.register();
        CosmeticPartModels.register();
        VortyLibClientNetworking.addNetworkMessage(ClothcraftingNetworkPacket.TYPE, (packet, context) ->
                context.client().execute(() -> {
                    if (context.client().screen instanceof ClothcraftingScreen screen) {
                        screen.applyServerState(packet);
                    }
                })
        );
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(
                new SimpleSynchronousResourceReloadListener() {
                    @Override
                    public void onResourceManagerReload(ResourceManager resourceManager) {
                        ModelCache.clear();
                    }

                    @Override
                    public ResourceLocation getFabricId() {
                        return ResourceLocation.fromNamespaceAndPath(
                                "weaversparadise",
                                "model_cache"
                        );
                    }
                }
        );
        TooltipComponentCallback.EVENT.register(data -> {
            if (data instanceof DyeTooltipComponent dye) {
                return new DyeClientTooltipComponent(dye.dyeItemData(), dye.isCore());
            }

            if (data instanceof QualityTooltipComponent quality) {
                return new QualityClientTooltipComponent(quality.quality());
            }
            if (data instanceof SingleSidedTooltipComponent single) {
                return new SingleSidedClientTooltipComponent(single.singleSidedClothingData(), single.quality());
            }

            if (data instanceof DoubleSidedTooltipComponent doubleSided) {
                return new DoubleSidedClientTooltipComponent(doubleSided.doubleSidedClothingData(), doubleSided.quality());
            }

            return null;
        });
        WeaversParadiseKeyMappings.register();
        BuiltInDyeTypes.register();
        BuiltInModels.register();
        BuiltInTextures.register();
        BuiltInStencils.register();

        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> tintIndex == 0
                        ? DyedItemColor.getOrDefault(stack, 0xFFFFFFFF)
                        : -1,
                WeaversParadiseItems.LEATHER_GLOVES
        );
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(
                    ClientCommandManager.literal("weaversparadise")
                            .then(ClientCommandManager.literal("disable_guided")
                                    .executes(context -> {
                                        ClientConfigFabric.GUIDED_WARNING.set(false);
                                        ClientConfigFabric.SPEC.save();

                                        context.getSource().sendFeedback(
                                                Component.translatable("weaversparadise.warning.guided.disabled")
                                                        .withStyle(ChatFormatting.GRAY)
                                        );

                                        return 1;
                                    })
                            )
            );
        });
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            if (client.player != null && ClientConfigFabric.GUIDED_WARNING.get() && !FabricLoader.getInstance().isModLoaded("guided")) {
                client.player.sendSystemMessage(
                        Component.translatable("weaversparadise.warning.guided")
                                .withStyle(ChatFormatting.GOLD)
                                .append(
                                        TextEffects.apply(
                                                Component.translatable("weaversparadise.warning.curseforge")
                                                        .withStyle(
                                                                style -> {
                                                                    return style.withClickEvent(
                                                                            new ClickEvent(
                                                                                    ClickEvent.Action.OPEN_URL,
                                                                                    "https://www.curseforge.com/minecraft/mc-mods/guided-api"
                                                                            )
                                                                    );
                                                                }
                                                        ),
                                                "weaversparadise:curseforge"
                                        )
                                )
                                .append(
                                        TextEffects.apply(
                                                Component.translatable("weaversparadise.warning.modrinth")
                                                        .withStyle(
                                                                style -> {
                                                                    return style.withClickEvent(
                                                                            new ClickEvent(
                                                                                    ClickEvent.Action.OPEN_URL,
                                                                                    "https://modrinth.com/mod/guided-vortianski"
                                                                            )
                                                                    );
                                                                }
                                                        ),
                                                "weaversparadise:modrinth"
                                        )
                                )
                                .append(
                                        TextEffects.apply(
                                                Component.translatable("weaversparadise.warning.guided.disable")
                                                        .withStyle(
                                                                style -> {
                                                                    return style.withClickEvent(
                                                                            new ClickEvent(
                                                                                    ClickEvent.Action.RUN_COMMAND,
                                                                                    "/weaversparadise disable_guided"
                                                                            )
                                                                    );
                                                                }
                                                        ),
                                                "weaversparadise:disable"
                                        )
                                )
                );
            }
        });
        CosmeticSkinLayers.setCosmeticsSlotChecker((entity, slot) -> {
            var match = TrinketUtilities.findFirstCurioMatch(entity, ModelReplacer.class);
            return match != null && CosmeticRegistry.replaces(match.stack(), slot);
        });
    }
}
