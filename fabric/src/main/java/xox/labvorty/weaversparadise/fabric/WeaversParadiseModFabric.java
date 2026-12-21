package xox.labvorty.weaversparadise.fabric;

import dev.emi.trinkets.api.Trinket;
import dev.emi.trinkets.api.TrinketsApi;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.GenerationStep;
import xox.labvorty.vortylib.VortyLibNetworking;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.compat.weaversparadise.MigrationHelper;
import xox.labvorty.weaversparadise.data.network.OpenUpperWearPacket;
import xox.labvorty.weaversparadise.data.network.PlushieSkinPacket;
import xox.labvorty.weaversparadise.data.network.TrinketSoundPacket;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInClothcraftingModifiers;
import xox.labvorty.weaversparadise.data.registries.initializers.BuiltInStencils;
import xox.labvorty.weaversparadise.fabric.compat.punchy.PunchyClothingCompat;
import xox.labvorty.weaversparadise.fabric.data.config.CommonConfigFabric;
import xox.labvorty.weaversparadise.fabric.data.fabric_network.ClothcraftingNetworkPacket;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseAttachments;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseBlocks;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseCreativeModeTabs;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseDataComponents;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseEntities;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseItems;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseLoot;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadisePlantRegistration;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.fabric.init.WeaversParadiseTrades;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;
import xox.labvorty.weaversparadise.utilities.TrinketUtilities;

import java.util.Map;
import java.util.function.Predicate;

public final class WeaversParadiseModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        migrateItems();
        WeaversParadiseMod.init(new WeaversParadiseFabricPlatform());
        CommonConfigFabric.register();
        WeaversParadiseTrades.register();
        WeaversParadiseAttachments.register();
        WeaversParadiseDataComponents.register();
        WeaversParadiseEntities.register();
        WeaversParadisePlantRegistration.register();
        WeaversParadiseItems.register();
        TrinketsApi.registerTrinket(WeaversParadiseItems.CHOKER, (Trinket) WeaversParadiseItems.CHOKER);
        WeaversParadiseBlocks.register();

        EquipmentItems.setFinder((entity, slot) ->
                TrinketUtilities.getInventoryByCuriosId(entity, slot)
                        .filter(inventory -> inventory.getContainerSize() > 0)
                        .map(inventory -> inventory.getItem(0))
                        .orElse(ItemStack.EMPTY)
        );
        EquipmentItems.setAllFinder(entity ->
                TrinketUtilities.getAllEquipped(entity)
                        .stream()
                        .map(entry -> entry.getB())
                        .toList()
        );
        EquipmentItems.setSlotUpdater((entity, slot, updater) ->
                TrinketUtilities.getInventoryByCuriosId(entity, slot)
                        .ifPresent(inventory -> {
                            for (int i = 0; i < inventory.getContainerSize(); i++) {
                                ItemStack current = inventory.getItem(i);
                                ItemStack updated = updater.apply(current);
                                if (updated != current) {
                                    inventory.setItem(i, updated);
                                }
                            }
                        })
        );
        registerPlantFeatures();
        WeaversParadiseLoot.register();
        WeaversParadiseBlockEntities.register();
        WeaversParadiseRecipes.register();
        WeaversParadiseMenus.register();
        BuiltInClothcraftingModifiers.register(
                WeaversParadiseItems.COMBO_THREAD,
                WeaversParadiseItems.SPEED_THREAD,
                WeaversParadiseItems.PRECISION_NEEDLE
        );
        VortyLibNetworking.addNetworkMessage(
                ClothcraftingNetworkPacket.TYPE,
                ClothcraftingNetworkPacket.STREAM_CODEC,
                ClothcraftingNetworkPacket::handleServer
        );
        PayloadTypeRegistry.playC2S().register(
                PlushieSkinPacket.TYPE,
                PlushieSkinPacket.STREAM_CODEC
        );
        ServerPlayNetworking.registerGlobalReceiver(
                PlushieSkinPacket.TYPE,
                (packet, context) -> context.server().execute(
                        () -> packet.handle(context.player())
                )
        );
        PayloadTypeRegistry.playC2S().register(
                TrinketSoundPacket.TYPE,
                TrinketSoundPacket.STREAM_CODEC
        );
        ServerPlayNetworking.registerGlobalReceiver(
                TrinketSoundPacket.TYPE,
                (packet, context) -> context.server().execute(
                        () -> packet.handle(context.player())
                )
        );
        PayloadTypeRegistry.playC2S().register(
                OpenUpperWearPacket.TYPE,
                OpenUpperWearPacket.STREAM_CODEC
        );
        ServerPlayNetworking.registerGlobalReceiver(
                OpenUpperWearPacket.TYPE,
                (packet, context) -> context.server().execute(
                        () -> packet.handle(context.player())
                )
        );

        BuiltInStencils.register();
        WeaversParadiseCreativeModeTabs.register();
        WeaversParadiseSoundEvents.register();
        if (FabricLoader.getInstance().isModLoaded("punchy")) {
            PunchyClothingCompat.register();
        }
    }

    private static void registerPlantFeatures() {
        for (String name : new String[]{"wild_cotton", "chromatic_bloom", "chroma_flower", "witchroot", "starbloom"}) {
            Predicate<BiomeSelectionContext> selector = name.equals("witchroot")
                    ? BiomeSelectors.foundInTheNether()
                    : BiomeSelectors.foundInOverworld();
            GenerationStep.Decoration step = name.equals("chromatic_bloom")
                    ? GenerationStep.Decoration.UNDERGROUND_DECORATION
                    : GenerationStep.Decoration.VEGETAL_DECORATION;
            BiomeModifications.addFeature(
                    selector,
                    step,
                    ResourceKey.create(
                            Registries.PLACED_FEATURE,
                            ResourceLocation.fromNamespaceAndPath(
                                    WeaversParadiseMod.MOD_ID,
                                    name + "_feature"
                            )
                    )
            );
        }
    }

    private static void migrateItems() {
        for (Map.Entry<ResourceLocation, ResourceLocation> entry : MigrationHelper.getAlias().entrySet()) {
            BuiltInRegistries.ITEM.addAlias(entry.getKey(), entry.getValue());
        }
    }
}
