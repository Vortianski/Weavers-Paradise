package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.vortylib.data.config.ConfigHolder;
import xox.labvorty.vortylib.data.config.ModEntry;
import xox.labvorty.vortylib.data.config.ModRegistry;
import xox.labvorty.vortylib.data.config.SocialType;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.fabric.data.config.ClientConfigFabric;
import xox.labvorty.weaversparadise.fabric.data.config.CommonConfigFabric;

import java.util.List;

public final class WeaversParadiseConfigScreen {
    public static void register() {
        ModRegistry.register(ModEntry.builder("weaversparadise", Component.literal("Weaver's Paradise"))
                .clientConfig(
                        ConfigHolder.builder(ClientConfigFabric.SPEC)
                                .addBoolean(Component.literal("Version warning"), ClientConfigFabric.VERSION_WARNING, true)
                                .addBoolean(Component.literal("Guided warning"), ClientConfigFabric.GUIDED_WARNING, true)
                                .addBoolean(Component.literal("Full armor"), ClientConfigFabric.FULL_ARMOR, false)
                                .addBoolean(Component.literal("3D Skin Layers compatibility"), ClientConfigFabric.SKIN_LAYERS_COMPATIBILITY, true)
                                .addItemList(Component.literal("Thigh highs restrictors"), ClientConfigFabric.THIGH_HIGHS_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .addItemList(Component.literal("Hand warmers restrictors"), ClientConfigFabric.HAND_WARMERS_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .addItemList(Component.literal("Pants restrictors"), ClientConfigFabric.PANTS_RESTRICTOR, List.of())
                                .addItemList(Component.literal("Upperwear restrictors"), ClientConfigFabric.SHIRT_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .addItemList(Component.literal("Choker restrictors"), ClientConfigFabric.CHOKER_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .addItemList(Component.literal("Hats restrictors"), ClientConfigFabric.HAT_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .addItemList(Component.literal("Skirts restrictors"), ClientConfigFabric.SKIRT_RESTRICTOR, WeaversConfig.COSPLAY_IDS)
                                .build()
                )
                .commonConfig(
                        ConfigHolder.builder(CommonConfigFabric.SPEC)
                                .addBoolean(Component.literal("Item special abilities"), CommonConfigFabric.ITEM_SPECIAL_ABILITIES, true)
                                .addDouble(Component.literal("Armor lootbox chance"), CommonConfigFabric.ARMOR_LOOTBOX_CHANCE, 0.05, 0.0, 1.0, 2)
                                .addDouble(Component.literal("Plushie chance"), CommonConfigFabric.PLUSHIE_CHANCE, 0.05, 0.0, 1.0, 2)
                                .addBoolean(Component.literal("Give guidebook on first join"), CommonConfigFabric.GIVE_GUIDEBOOK_ON_FIRST_JOIN, true)
                                .build()
                )
                .banner(ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/gui/weaversparadise.png"), 115, 64)
                .addSocial(SocialType.modrinth("https://modrinth.com/mod/weavers-paradise"))
                .addSocial(SocialType.curseforge("https://www.curseforge.com/minecraft/mc-mods/weavers-paradise"))
                .addSocial(SocialType.github("https://github.com/Vortianski/Weavers-Paradise/tree/master"))
                .addSocial(SocialType.discord("https://discord.gg/ZesGqhGnAN"))
                .addSocial(SocialType.kofi("https://ko-fi.com/vortianski"))
                .build());
    }
}
