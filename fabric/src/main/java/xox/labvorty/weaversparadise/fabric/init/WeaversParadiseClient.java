package xox.labvorty.weaversparadise.fabric.init;

import dev.emi.trinkets.api.client.TrinketRendererRegistry;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.data.model.AstolfoModel;
import xox.labvorty.weaversparadise.data.model.BasicPlateModel;
import xox.labvorty.weaversparadise.data.model.BasicRingModel;
import xox.labvorty.weaversparadise.data.model.BellModel;
import xox.labvorty.weaversparadise.data.model.BlahajModel;
import xox.labvorty.weaversparadise.data.model.BridgetModel;
import xox.labvorty.weaversparadise.data.model.CapModel;
import xox.labvorty.weaversparadise.data.model.CatRingModel;
import xox.labvorty.weaversparadise.data.model.ChokerModel;
import xox.labvorty.weaversparadise.data.model.CottonSkirtModel;
import xox.labvorty.weaversparadise.data.model.ExpieModel;
import xox.labvorty.weaversparadise.data.model.FelixModel;
import xox.labvorty.weaversparadise.data.model.FishModel;
import xox.labvorty.weaversparadise.data.model.GabrielModel;
import xox.labvorty.weaversparadise.data.model.GasterModel;
import xox.labvorty.weaversparadise.data.model.GiselleModel;
import xox.labvorty.weaversparadise.data.model.GriffithModel;
import xox.labvorty.weaversparadise.data.model.HandWarmersModel;
import xox.labvorty.weaversparadise.data.model.HeartModel;
import xox.labvorty.weaversparadise.data.model.JayaUtomoModel;
import xox.labvorty.weaversparadise.data.model.MikkelaModel;
import xox.labvorty.weaversparadise.data.model.MinosPrimeModel;
import xox.labvorty.weaversparadise.data.model.NikoModel;
import xox.labvorty.weaversparadise.data.model.PantsModel;
import xox.labvorty.weaversparadise.data.model.PomponHatModel;
import xox.labvorty.weaversparadise.data.model.RalseiModel;
import xox.labvorty.weaversparadise.data.model.SkirtModel;
import xox.labvorty.weaversparadise.data.model.SlimPlushieModel;
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.data.model.UshankaModel;
import xox.labvorty.weaversparadise.data.model.WidePlushieModel;
import xox.labvorty.weaversparadise.fabric.gui.screen.ClothcraftingScreen;
import xox.labvorty.weaversparadise.gui.screen.DyeingBarrelScreen;
import xox.labvorty.weaversparadise.gui.screen.DyemakingScreen;
import xox.labvorty.weaversparadise.gui.screen.PlushieSkinScreen;
import xox.labvorty.weaversparadise.gui.screen.SpinningJennyScreen;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.items.dye.PigmentItem;
import xox.labvorty.weaversparadise.particles.providers.StarbloomParticleProvider;
import xox.labvorty.weaversparadise.renderers.ber.BlahajBER;
import xox.labvorty.weaversparadise.renderers.ber.PlushieBlockEntityRenderer;
import xox.labvorty.weaversparadise.renderers.bewlr.BlahajBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.CapBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.CapeBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.ChokerAccessoryBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.ChokerBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.HandWarmersBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.PantsBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.PlushieItemRenderer;
import xox.labvorty.weaversparadise.renderers.bewlr.PomponHatBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.SkirtBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.ThighHighsBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.UpperwearBEWLR;
import xox.labvorty.weaversparadise.renderers.bewlr.UshankaBEWLR;
import xox.labvorty.weaversparadise.renderers.entity.HangingFlagEntityRenderer;
import xox.labvorty.weaversparadise.renderers.layer.HandWarmersRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.HatRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.PantsRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.SkirtRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.ThighHighsRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.UpperwearRenderLayer;
import xox.labvorty.weaversparadise.renderers.trinkets.ClothingTrinketRenderer;
import xox.labvorty.weaversparadise.renderers.trinkets.UpperwearTrinketRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.CapeRendering;
import xox.labvorty.weaversparadise.renderers.utilities.DyeItemColors;
import xox.labvorty.weaversparadise.utilities.TrinketUtilities;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class WeaversParadiseClient {
    private static final Map<String, BlockEntityWithoutLevelRenderer> cache = new HashMap<>();

    public static void register() {
        CapeRendering.setCapeFinder(entity -> TrinketUtilities
                .findFirstCurioStack(entity, stack -> stack.getItem() instanceof Cape)
                .orElse(ItemStack.EMPTY));
        registerModels();
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) ->
                registerClothingLayers(renderer, helper));
        ParticleFactoryRegistry.getInstance().register(WeaversParadisePlantRegistration.STARBLOOM, StarbloomParticleProvider::new);
        BlockRenderLayerMap.INSTANCE.putBlocks(
                RenderType.cutout(),
                WeaversParadiseBlocks.CLOTHCRAFTING,
                WeaversParadiseBlocks.COTTON_BUSH,
                WeaversParadiseBlocks.WILD_COTTON,
                WeaversParadiseBlocks.CHROMATIC_BLOOM,
                WeaversParadiseBlocks.CHROMA_FLOWER,
                WeaversParadiseBlocks.WITCHROOT,
                WeaversParadiseBlocks.STARBLOOM
        );
        MenuScreens.register(WeaversParadiseMenus.CLOTHCRAFTING, ClothcraftingScreen::new);
        MenuScreens.register(WeaversParadiseMenus.SPINNING_JENNY, SpinningJennyScreen::new);
        PlushieSkinScreen.setSender(ClientPlayNetworking::send);
        MenuScreens.register(WeaversParadiseMenus.PLUSHIE_SKIN, PlushieSkinScreen::new);
        MenuScreens.register(WeaversParadiseMenus.DYEMAKING, DyemakingScreen::new);
        MenuScreens.register(WeaversParadiseMenus.DYEING_BARREL, DyeingBarrelScreen::new);
        ColorProviderRegistry.ITEM.register(DyeItemColors::bottledDye, WeaversParadiseItems.BOTTLED_DYE);
        ColorProviderRegistry.ITEM.register(DyeItemColors::chromaticFruit, WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT);
        ColorProviderRegistry.ITEM.register(DyeItemColors::chromaticDust, WeaversParadiseItems.CHROMATIC_DUST);
        ColorProviderRegistry.ITEM.register((stack, layer) -> layer == 0 ? PigmentItem.getColor(stack) : -1, WeaversParadiseItems.PURE_DYE);
        registerTrinketRenderers();
        registerER();
        registerBER();
        registerBEWLR();
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void registerClothingLayers(LivingEntityRenderer<?, ?> renderer,
                                                LivingEntityFeatureRendererRegistrationCallback.RegistrationHelper helper) {
        if (!(renderer.getModel() instanceof HumanoidModel<?>)) {
            return;
        }

        helper.register(new ThighHighsRenderLayer(renderer));
        helper.register(new UpperwearRenderLayer(renderer));
        helper.register(new PantsRenderLayer(renderer));
        helper.register(new HandWarmersRenderLayer(renderer));
        helper.register(new SkirtRenderLayer(renderer));
        helper.register(new HatRenderLayer(renderer));
    }

    public static void registerModels() {
        EntityModelLayerRegistry.registerModelLayer(ThighHighsModel.LAYER_LOCATION, ThighHighsModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(AstolfoModel.LAYER_LOCATION, AstolfoModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BridgetModel.LAYER_LOCATION, BridgetModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FelixModel.LAYER_LOCATION, FelixModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(GriffithModel.LAYER_LOCATION, GriffithModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(NikoModel.LAYER_LOCATION, NikoModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(GiselleModel.LAYER_LOCATION, GiselleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(GabrielModel.LAYER_LOCATION, GabrielModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(MikkelaModel.LAYER_LOCATION, MikkelaModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ExpieModel.LAYER_LOCATION, ExpieModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(GasterModel.LAYER_LOCATION, GasterModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(RalseiModel.LAYER_LOCATION, RalseiModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(MinosPrimeModel.LAYER_LOCATION, MinosPrimeModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(JayaUtomoModel.LAYER_LOCATION, JayaUtomoModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(HandWarmersModel.LAYER_LOCATION, HandWarmersModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(UpperWearModel.LAYER_LOCATION, UpperWearModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(SlimPlushieModel.LAYER_LOCATION, SlimPlushieModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(WidePlushieModel.LAYER_LOCATION, WidePlushieModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ChokerModel.LAYER_LOCATION, ChokerModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BellModel.LAYER_LOCATION, BellModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PantsModel.LAYER_LOCATION, PantsModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BasicRingModel.LAYER_LOCATION, BasicRingModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CatRingModel.LAYER_LOCATION, CatRingModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(HeartModel.LAYER_LOCATION, HeartModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BasicPlateModel.LAYER_LOCATION, BasicPlateModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FishModel.LAYER_LOCATION, FishModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CottonSkirtModel.LAYER_LOCATION, CottonSkirtModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(SkirtModel.LAYER_LOCATION, SkirtModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(UshankaModel.LAYER_LOCATION, UshankaModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CapModel.LAYER_LOCATION, CapModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PomponHatModel.LAYER_LOCATION, PomponHatModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BlahajModel.LAYER_LOCATION, BlahajModel::createBodyLayer);
    }

    public static void registerTrinketRenderers() {
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.POMPON_HAT, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.USHANKA, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.CAP, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.CHOKER, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.BELL, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.PLATE, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.RING, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.CAT_RING, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.HEART, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.FISH, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.LEATHER_GLOVES, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_COLD_SHOULDER_TOP, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_HAND_WARMERS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_HAND_WARMERS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_HAND_WARMERS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_PANTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_PANTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_PANTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.DENIM_PANTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_SHORTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_SHORTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_SHORTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.DENIM_SHORTS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.OVERALLS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_SKIRT, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_THIGH_HIGHS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_THIGH_HIGHS, new ClothingTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_THIGH_HIGHS, new ClothingTrinketRenderer());

        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_SHIRT, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_SHIRT, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_T_SHIRT, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_T_SHIRT, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_LONG_SLEEVE, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SWEATER, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.PONCHO, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.COTTON_HOODIE, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_HOODIE, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.TANK_TOP, new UpperwearTrinketRenderer());
        TrinketRendererRegistry.registerRenderer(WeaversParadiseItems.WOOL_VEST, new UpperwearTrinketRenderer());
    }

    public static void registerER() {
        EntityRendererRegistry.register(WeaversParadiseEntities.FLAG_ENTITY, HangingFlagEntityRenderer::new);
    }

    @SuppressWarnings("deprecation")
    public static void registerBER() {
        BlockEntityRendererRegistry.register(WeaversParadiseBlockEntities.PLUSHIE, PlushieBlockEntityRenderer::new);
        BlockEntityRendererRegistry.register(WeaversParadiseBlockEntities.BLAHAJ, BlahajBER::new);
    }

    public static void registerBEWLR() {
        bewlr(WeaversParadiseItems.PLAYER_PLUSHIE, "player_plushie", () -> new PlushieItemRenderer(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels()));
        Supplier<BlockEntityWithoutLevelRenderer> accessory = () -> new ChokerAccessoryBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.BELL, "choker_accessories", accessory);
        bewlr(WeaversParadiseItems.RING, "choker_accessories", accessory);
        bewlr(WeaversParadiseItems.CAT_RING, "choker_accessories", accessory);
        bewlr(WeaversParadiseItems.HEART, "choker_accessories", accessory);
        bewlr(WeaversParadiseItems.PLATE, "choker_accessories", accessory);
        bewlr(WeaversParadiseItems.FISH, "choker_accessories", accessory);

        Supplier<BlockEntityWithoutLevelRenderer> skirt = () -> new SkirtBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_SKIRT, "skirt", skirt);

        Supplier<BlockEntityWithoutLevelRenderer> pomponHat = () -> new PomponHatBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.POMPON_HAT, "pompon_hat", pomponHat);

        Supplier<BlockEntityWithoutLevelRenderer> ushanka = () -> new UshankaBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.USHANKA, "ushanka", ushanka);

        Supplier<BlockEntityWithoutLevelRenderer> cap = () -> new CapBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.CAP, "cap", cap);

        Supplier<BlockEntityWithoutLevelRenderer> choker = () -> new ChokerBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.CHOKER, "choker", choker);

        Supplier<BlockEntityWithoutLevelRenderer> upperwear = () -> new UpperwearBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_SHIRT, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.SILK_SHIRT, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_T_SHIRT, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_T_SHIRT, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_LONG_SLEEVE, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.SWEATER, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.SILK_COLD_SHOULDER_TOP, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.PONCHO, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.COTTON_HOODIE, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_HOODIE, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.TANK_TOP, "upperwear", upperwear);
        bewlr(WeaversParadiseItems.WOOL_VEST, "upperwear", upperwear);

        Supplier<BlockEntityWithoutLevelRenderer> handWarmers = () -> new HandWarmersBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_HAND_WARMERS, "hand_warmers", handWarmers);
        bewlr(WeaversParadiseItems.SILK_HAND_WARMERS, "hand_warmers", handWarmers);
        bewlr(WeaversParadiseItems.WOOL_HAND_WARMERS, "hand_warmers", handWarmers);

        Supplier<BlockEntityWithoutLevelRenderer> cape = () -> new CapeBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_CAPE, "cape", cape);
        bewlr(WeaversParadiseItems.SILK_CAPE, "cape", cape);
        bewlr(WeaversParadiseItems.WOOL_CAPE, "cape", cape);
        bewlr(WeaversParadiseItems.DENIM_CAPE, "cape", cape);

        Supplier<BlockEntityWithoutLevelRenderer> pants = () -> new PantsBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_PANTS, "pants", pants);
        bewlr(WeaversParadiseItems.SILK_PANTS, "pants", pants);
        bewlr(WeaversParadiseItems.WOOL_PANTS, "pants", pants);
        bewlr(WeaversParadiseItems.DENIM_PANTS, "pants", pants);
        bewlr(WeaversParadiseItems.COTTON_SHORTS, "pants", pants);
        bewlr(WeaversParadiseItems.SILK_SHORTS, "pants", pants);
        bewlr(WeaversParadiseItems.WOOL_SHORTS, "pants", pants);
        bewlr(WeaversParadiseItems.DENIM_SHORTS, "pants", pants);
        bewlr(WeaversParadiseItems.OVERALLS, "pants", pants);

        Supplier<BlockEntityWithoutLevelRenderer> thighHighs = () -> new ThighHighsBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.COTTON_THIGH_HIGHS, "thigh_highs", thighHighs);
        bewlr(WeaversParadiseItems.SILK_THIGH_HIGHS, "thigh_highs", thighHighs);
        bewlr(WeaversParadiseItems.WOOL_THIGH_HIGHS, "thigh_highs", thighHighs);

        Supplier<BlockEntityWithoutLevelRenderer> blahaj = () -> new BlahajBEWLR(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels()
        );
        bewlr(WeaversParadiseItems.BLAHAJ, "blahaj", blahaj);
    }

    private static void bewlr(
            Item item,
            String id,
            Supplier<BlockEntityWithoutLevelRenderer> bewlrSupplier
    ) {
        BuiltinItemRendererRegistry.INSTANCE.register(
                item,
                (itemStack, itemDisplayContext, poseStack, multiBufferSource, packedLight, packedOverlay) -> {
                    BlockEntityWithoutLevelRenderer renderer = cache.computeIfAbsent(
                            id,
                            key -> bewlrSupplier.get()
                    );

                    renderer.renderByItem(
                            itemStack,
                            itemDisplayContext,
                            poseStack,
                            multiBufferSource,
                            packedLight,
                            packedOverlay
                    );
                }
        );
    }
}
