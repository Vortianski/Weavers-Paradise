package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import xox.labvorty.vortylib.data.text.TextEffects;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.data.config.CosmeticSkinLayers;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.model.*;
import xox.labvorty.weaversparadise.data.registries.ModelCache;
import xox.labvorty.weaversparadise.data.tooltip_components.DoubleSidedTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.DyeTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.QualityTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.SingleSidedTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.DoubleSidedClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.DyeClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.QualityClientTooltipComponent;
import xox.labvorty.weaversparadise.data.tooltip_components.client.SingleSidedClientTooltipComponent;
import xox.labvorty.weaversparadise.gui.screen.*;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.items.dye.PigmentItem;
import xox.labvorty.weaversparadise.neoforge.data.config.ClientConfig;
import xox.labvorty.weaversparadise.neoforge.gui.screen.ClothcraftingScreen;
import xox.labvorty.weaversparadise.particles.providers.StarbloomParticleProvider;
import xox.labvorty.weaversparadise.renderers.ber.BlahajBER;
import xox.labvorty.weaversparadise.renderers.ber.PlushieBlockEntityRenderer;
import xox.labvorty.weaversparadise.renderers.bewlr.*;
import xox.labvorty.weaversparadise.renderers.curio.*;
import xox.labvorty.weaversparadise.renderers.entity.HangingFlagEntityRenderer;
import xox.labvorty.weaversparadise.renderers.layer.*;
import xox.labvorty.weaversparadise.renderers.utilities.CapeRendering;
import xox.labvorty.weaversparadise.renderers.utilities.CosmeticPartModels;
import xox.labvorty.weaversparadise.renderers.utilities.DyeItemColors;

@EventBusSubscriber(value = Dist.CLIENT)
public class WeaversParadiseClient {
    @SubscribeEvent
    public static void clientLogin(ClientPlayerNetworkEvent.LoggingIn event) {
        if (ClientConfig.GUIDED_WARNING.get() && !ModList.get().isLoaded("guided")) {
            event.getPlayer().sendSystemMessage(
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
    }

    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("weaversparadise")
                        .then(Commands.literal("disable_guided")
                                .executes(context -> {
                                    ClientConfig.GUIDED_WARNING.set(false);
                                    ClientConfig.SPEC.save();

                                    context.getSource().sendSuccess(
                                            () -> Component.translatable("weaversparadise.warning.guided.disabled").withStyle(ChatFormatting.GRAY),
                                            false
                                    );

                                    return 1;
                                })
                        )
        );
    }

    @SubscribeEvent
    public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> ModelCache.clear());
    }

    @SubscribeEvent
    public static void registerTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(DyeTooltipComponent.class, data -> new DyeClientTooltipComponent(data.dyeItemData(), data.isCore()));
        event.register(QualityTooltipComponent.class, data -> new QualityClientTooltipComponent(data.quality()));
        event.register(SingleSidedTooltipComponent.class, data -> new SingleSidedClientTooltipComponent(data.singleSidedClothingData(), data.quality()));
        event.register(DoubleSidedTooltipComponent.class, data -> new DoubleSidedClientTooltipComponent(data.doubleSidedClothingData(), data.quality()));
    }

    @SubscribeEvent
    public static void registerExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new PlushieItemRenderer(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                        Minecraft.getInstance().getEntityModels());
            }
        }, WeaversParadiseItems.PLAYER_PLUSHIE);
        event.registerItem(
                new IClientItemExtensions() {
                    private BlockEntityWithoutLevelRenderer renderer;

                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        if (renderer == null) {
                            renderer = new ChokerAccessoryBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                        }
                        return renderer;
                    }
                },
                WeaversParadiseItems.BELL,
                WeaversParadiseItems.RING,
                WeaversParadiseItems.CAT_RING,
                WeaversParadiseItems.HEART,
                WeaversParadiseItems.PLATE,
                WeaversParadiseItems.FISH
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new PomponHatBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.POMPON_HAT
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new UshankaBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.USHANKA
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new CapBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.CAP
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new ChokerBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.CHOKER
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new UpperwearBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_SHIRT,
                WeaversParadiseItems.SILK_SHIRT,
                WeaversParadiseItems.COTTON_T_SHIRT,
                WeaversParadiseItems.WOOL_T_SHIRT,
                WeaversParadiseItems.COTTON_LONG_SLEEVE,
                WeaversParadiseItems.SWEATER,
                WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED,
                WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED,
                WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED,
                WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED,
                WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED,
                WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED,
                WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP,
                WeaversParadiseItems.SILK_COLD_SHOULDER_TOP,
                WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP,
                WeaversParadiseItems.PONCHO,
                WeaversParadiseItems.COTTON_HOODIE,
                WeaversParadiseItems.WOOL_HOODIE,
                WeaversParadiseItems.TANK_TOP,
                WeaversParadiseItems.WOOL_VEST
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new CapeBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_CAPE,
                WeaversParadiseItems.SILK_CAPE,
                WeaversParadiseItems.WOOL_CAPE,
                WeaversParadiseItems.DENIM_CAPE
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new PantsBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_PANTS,
                WeaversParadiseItems.SILK_PANTS,
                WeaversParadiseItems.WOOL_PANTS,
                WeaversParadiseItems.DENIM_PANTS,
                WeaversParadiseItems.COTTON_SHORTS,
                WeaversParadiseItems.SILK_SHORTS,
                WeaversParadiseItems.WOOL_SHORTS,
                WeaversParadiseItems.DENIM_SHORTS,
                WeaversParadiseItems.OVERALLS
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new SkirtBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_SKIRT
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new ThighHighsBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_THIGH_HIGHS,
                WeaversParadiseItems.SILK_THIGH_HIGHS,
                WeaversParadiseItems.WOOL_THIGH_HIGHS
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new HandWarmersBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.COTTON_HAND_WARMERS,
                WeaversParadiseItems.SILK_HAND_WARMERS,
                WeaversParadiseItems.WOOL_HAND_WARMERS
        );

        event.registerItem(
                new IClientItemExtensions() {
                    @Override
                    public @NotNull BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        return new BlahajBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
                    }
                },
                WeaversParadiseItems.BLAHAJ
        );
    }

    @SubscribeEvent
    public static void registerPlantParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(WeaversParadisePlantRegistration.STARBLOOM.get(),
                StarbloomParticleProvider::new);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(WeaversParadiseEntities.FLAG_ENTITY.get(), HangingFlagEntityRenderer::new);

        event.registerBlockEntityRenderer(WeaversParadiseBlockEntities.PLUSHIE.get(), PlushieBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(WeaversParadiseBlockEntities.BLAHAJ.get(), BlahajBER::new);
    }

    @SubscribeEvent
    public static void attachScreens(RegisterMenuScreensEvent event) {
        event.register(WeaversParadiseMenus.CLOTHCRAFTING.get(), ClothcraftingScreen::new);
        event.register(WeaversParadiseMenus.SPINNING_JENNY.get(), SpinningJennyScreen::new);
        PlushieSkinScreen.setSender(PacketDistributor::sendToServer);
        event.register(WeaversParadiseMenus.PLUSHIE_SKIN.get(), PlushieSkinScreen::new);
        event.register(WeaversParadiseMenus.DYEMAKING.get(), DyemakingScreen::new);
        event.register(WeaversParadiseMenus.DYEING_BARREL.get(), DyeingBarrelScreen::new);
        event.register(WeaversParadiseMenus.COSMETIC_STITCHING.get(), CosmeticStitchingScreen::new);

    }

    @SubscribeEvent
    public static void registerCurioRenderers(final FMLClientSetupEvent event) {
        ClientConfig.register();
        event.enqueueWork(WeaversParadiseConfigScreen::register);
        event.enqueueWork(CosmeticPartModels::register);
        event.enqueueWork(() -> {
            CapeRendering.setCapeFinder(entity -> {
                var match = VortyLibCurioUtilities.findFirstCurioOfType(entity, Cape.class, "cape");
                return match != null && match.enabled() ? match.stack() : ItemStack.EMPTY;
            });
            CuriosRendererRegistry.register(WeaversParadiseItems.POMPON_HAT.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.USHANKA.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.CAP.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.CHOKER.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.BELL.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.PLATE.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.RING.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.CAT_RING.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.HEART.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.FISH.get(), ClothingCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.LEATHER_GLOVES.get(), ClothingCurioRenderer::new);

            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_SHIRT.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_SHIRT.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_T_SHIRT.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_T_SHIRT.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_LONG_SLEEVE.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SWEATER.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_COLD_SHOULDER_TOP.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.PONCHO.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_HOODIE.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_HOODIE.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.TANK_TOP.get(), UpperwearCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_VEST.get(), UpperwearCurioRenderer::new);

            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_HAND_WARMERS.get(), HandWarmersCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_HAND_WARMERS.get(), HandWarmersCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_HAND_WARMERS.get(), HandWarmersCurioRenderer::new);

            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_PANTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_PANTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_PANTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.DENIM_PANTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_SHORTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_SHORTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_SHORTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.DENIM_SHORTS.get(), PantsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.OVERALLS.get(), PantsCurioRenderer::new);

            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_SKIRT.get(), SkirtCurioRenderer::new);

            CuriosRendererRegistry.register(WeaversParadiseItems.COTTON_THIGH_HIGHS.get(), ThighHighsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.SILK_THIGH_HIGHS.get(), ThighHighsCurioRenderer::new);
            CuriosRendererRegistry.register(WeaversParadiseItems.WOOL_THIGH_HIGHS.get(), ThighHighsCurioRenderer::new);

            CosmeticSkinLayers.setCosmeticsSlotChecker((entity, slot) -> {
                VortyLibCurioUtilities.CurioMatch<ModelReplacer> match = VortyLibCurioUtilities.findFirstCurioOfType(entity, ModelReplacer.class);

                return match != null && match.enabled() && CosmeticRegistry.replaces(match.stack(), slot);
            });
        });
    }

    @SubscribeEvent
    public static void registerModels(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ThighHighsModel.LAYER_LOCATION, ThighHighsModel::createBodyLayer);
        event.registerLayerDefinition(AstolfoModel.LAYER_LOCATION, AstolfoModel::createBodyLayer);
        event.registerLayerDefinition(BridgetModel.LAYER_LOCATION, BridgetModel::createBodyLayer);
        event.registerLayerDefinition(FelixModel.LAYER_LOCATION, FelixModel::createBodyLayer);
        event.registerLayerDefinition(GriffithModel.LAYER_LOCATION, GriffithModel::createBodyLayer);
        event.registerLayerDefinition(NikoModel.LAYER_LOCATION, NikoModel::createBodyLayer);
        event.registerLayerDefinition(GiselleModel.LAYER_LOCATION, GiselleModel::createBodyLayer);
        event.registerLayerDefinition(GabrielModel.LAYER_LOCATION, GabrielModel::createBodyLayer);
        event.registerLayerDefinition(MikkelaModel.LAYER_LOCATION, MikkelaModel::createBodyLayer);
        event.registerLayerDefinition(ExpieModel.LAYER_LOCATION, ExpieModel::createBodyLayer);
        event.registerLayerDefinition(GasterModel.LAYER_LOCATION, GasterModel::createBodyLayer);
        event.registerLayerDefinition(RalseiModel.LAYER_LOCATION, RalseiModel::createBodyLayer);
        event.registerLayerDefinition(MinosPrimeModel.LAYER_LOCATION, MinosPrimeModel::createBodyLayer);
        event.registerLayerDefinition(JayaUtomoModel.LAYER_LOCATION, JayaUtomoModel::createBodyLayer);
        event.registerLayerDefinition(HandWarmersModel.LAYER_LOCATION, HandWarmersModel::createBodyLayer);
        event.registerLayerDefinition(UpperWearModel.LAYER_LOCATION, UpperWearModel::createBodyLayer);
        event.registerLayerDefinition(SlimPlushieModel.LAYER_LOCATION, SlimPlushieModel::createBodyLayer);
        event.registerLayerDefinition(WidePlushieModel.LAYER_LOCATION, WidePlushieModel::createBodyLayer);
        event.registerLayerDefinition(ChokerModel.LAYER_LOCATION, ChokerModel::createBodyLayer);
        event.registerLayerDefinition(BellModel.LAYER_LOCATION, BellModel::createBodyLayer);
        event.registerLayerDefinition(PantsModel.LAYER_LOCATION, PantsModel::createBodyLayer);
        event.registerLayerDefinition(BasicRingModel.LAYER_LOCATION, BasicRingModel::createBodyLayer);
        event.registerLayerDefinition(CatRingModel.LAYER_LOCATION, CatRingModel::createBodyLayer);
        event.registerLayerDefinition(HeartModel.LAYER_LOCATION, HeartModel::createBodyLayer);
        event.registerLayerDefinition(BasicPlateModel.LAYER_LOCATION, BasicPlateModel::createBodyLayer);
        event.registerLayerDefinition(FishModel.LAYER_LOCATION, FishModel::createBodyLayer);
        event.registerLayerDefinition(CottonSkirtModel.LAYER_LOCATION, CottonSkirtModel::createBodyLayer);
        event.registerLayerDefinition(SkirtModel.LAYER_LOCATION, SkirtModel::createBodyLayer);
        event.registerLayerDefinition(UshankaModel.LAYER_LOCATION, UshankaModel::createBodyLayer);
        event.registerLayerDefinition(CapModel.LAYER_LOCATION, CapModel::createBodyLayer);
        event.registerLayerDefinition(PomponHatModel.LAYER_LOCATION, PomponHatModel::createBodyLayer);
        event.registerLayerDefinition(BlahajModel.LAYER_LOCATION, BlahajModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (EntityType<?> type : event.getEntityTypes()) {
            if (event.getRenderer(type) instanceof LivingEntityRenderer<?, ?> renderer) {
                addClothingLayers(renderer);
            }
        }

        for (PlayerSkin.Model skin : event.getSkins()) {
            if (event.getSkin(skin) instanceof LivingEntityRenderer<?, ?> renderer) {
                addClothingLayers(renderer);
            }
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void addClothingLayers(LivingEntityRenderer<?, ?> renderer) {
        if (!(renderer.getModel() instanceof HumanoidModel<?>)) {
            return;
        }

        renderer.addLayer(new ThighHighsRenderLayer(renderer));
        renderer.addLayer(new UpperwearRenderLayer(renderer));
        renderer.addLayer(new PantsRenderLayer(renderer));
        renderer.addLayer(new HandWarmersRenderLayer(renderer));
        renderer.addLayer(new SkirtRenderLayer(renderer));
        renderer.addLayer(new HatRenderLayer(renderer));
    }

    @SubscribeEvent
    public static void registerDyeColors(RegisterColorHandlersEvent.Item event) {
        event.register(DyeItemColors::bottledDye, WeaversParadiseItems.BOTTLED_DYE.get());
        event.register(DyeItemColors::chromaticFruit, WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT.get());
        event.register(DyeItemColors::chromaticDust, WeaversParadiseItems.CHROMATIC_DUST.get());
        event.register((stack, layer) -> layer == 0 ? PigmentItem.getColor(stack) : -1, WeaversParadiseItems.PURE_DYE.get());
        event.register(
                (stack, tintIndex) -> tintIndex == 0
                        ? DyedItemColor.getOrDefault(stack, 0xFFFFFFFF)
                        : -1,
                WeaversParadiseItems.LEATHER_GLOVES.get()
        );
    }
}
