package xox.labvorty.weaversparadise.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import xox.labvorty.vortylib.VortyLibClientNetworking;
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
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseKeyMappings;

public final class WeaversParadiseModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientConfigFabric.register();
        WeaversParadiseConfigScreen.register();
        WeaversParadiseClient.register();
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
    }
}
