package xox.labvorty.weaversparadise.data.registries.initializers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.vortylib.init.VortyLibRenderTypes;
import xox.labvorty.weaversparadise.data.model.AstolfoModel;
import xox.labvorty.weaversparadise.data.model.BridgetModel;
import xox.labvorty.weaversparadise.data.model.ExpieModel;
import xox.labvorty.weaversparadise.data.model.FelixModel;
import xox.labvorty.weaversparadise.data.model.GabrielModel;
import xox.labvorty.weaversparadise.data.model.GasterModel;
import xox.labvorty.weaversparadise.data.model.GiselleModel;
import xox.labvorty.weaversparadise.data.model.GriffithModel;
import xox.labvorty.weaversparadise.data.model.JayaUtomoModel;
import xox.labvorty.weaversparadise.data.model.MikkelaModel;
import xox.labvorty.weaversparadise.data.model.MinosPrimeModel;
import xox.labvorty.weaversparadise.data.model.NikoModel;
import xox.labvorty.weaversparadise.data.model.RalseiModel;
import xox.labvorty.weaversparadise.data.registries.ModelRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ModelData;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderProvider;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public final class BuiltInModels {
    private static final String MOD_ID = "weaversparadise";

    public static void register() {
        registerAstolfo();
        registerBridget();
        registerExpie();
        registerFelix();
        registerGaster();
        registerGiselle();
        registerGriffith();
        registerJayaUtomo();
        registerMinosPrime();
        registerNiko();
        registerRalsei();
        registerGabriel();
        registerMikkela();
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(
                MOD_ID,
                "textures/clothing/armor/" + name + ".png"
        );
    }

    private static ModelPart emptyPart() {
        return new ModelPart(
                Collections.emptyList(),
                Collections.emptyMap()
        );
    }

    private static HumanoidModel<?> createArmorModel(
            ModelData modelData,
            Map<String, ModelPart> parts
    ) {
        Map<String, ModelPart> children = new HashMap<>();

        children.put("head", emptyPart());
        children.put("hat", emptyPart());
        children.put("body", emptyPart());
        children.put("right_arm", emptyPart());
        children.put("left_arm", emptyPart());
        children.put("right_leg", emptyPart());
        children.put("left_leg", emptyPart());

        children.putAll(parts);

        HumanoidModel<?> armorModel = new HumanoidModel<>(
                new ModelPart(Collections.emptyList(), children)
        );

        armorModel.crouching = modelData.livingEntity().isShiftKeyDown();
        armorModel.riding = modelData.parentModel().riding;
        armorModel.young = modelData.livingEntity().isBaby();

        return armorModel;
    }

    private static Function<ModelData, HumanoidModel<?>> model(
            Supplier<ModelPart> head,
            Supplier<ModelPart> body,
            Supplier<ModelPart> leftArm,
            Supplier<ModelPart> rightArm,
            Supplier<ModelPart> leftLeg,
            Supplier<ModelPart> rightLeg
    ) {
        return data -> {
            Map<String, ModelPart> parts = new HashMap<>();

            if (head != null) parts.put("head", head.get());
            if (body != null) parts.put("body", body.get());
            if (leftArm != null) parts.put("left_arm", leftArm.get());
            if (rightArm != null) parts.put("right_arm", rightArm.get());
            if (leftLeg != null) parts.put("left_leg", leftLeg.get());
            if (rightLeg != null) parts.put("right_leg", rightLeg.get());

            return createArmorModel(data, parts);
        };
    }

    private static ModelReplacer.RenderingData normalRendering(RenderProvider provider) {
        return new ModelReplacer.RenderingData(
                -1,
                provider.packedLight(),
                provider.packedOverlay()
        );
    }

    private static ModelReplacer.RenderingData emissiveRendering(RenderProvider provider) {
        return new ModelReplacer.RenderingData(
                -1,
                LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY
        );
    }

    private static void register(
            String name,
            Function<ModelData, HumanoidModel<?>> head,
            Function<ModelData, HumanoidModel<?>> body,
            Function<ModelData, HumanoidModel<?>> legs,
            Function<ModelData, HumanoidModel<?>> boots
    ) {
        ResourceLocation registryId = id(name);
        ResourceLocation texture = texture(name);

        ModelRegistry.registerHead(
                registryId, head, () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerBody(
                registryId, body, () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerLegs(
                registryId, legs, () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerBoots(
                registryId, boots, () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );
    }

    private static void registerAstolfo() {
        register(
                "astolfo",
                model(() -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).Body,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).LeftArm,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).LeftLeg,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).RightLeg),
                model(null, null, null, null,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).LeftBoot,
                        () -> new AstolfoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(AstolfoModel.LAYER_LOCATION)).RightBoot)
        );
    }

    private static void registerBridget() {
        register(
                "bridget",
                model(() -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).Body,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).LeftArm,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).LeftLegPants,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).RightLegPants),
                model(null, null, null, null,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).LeftLeg,
                        () -> new BridgetModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(BridgetModel.LAYER_LOCATION)).RightLeg)
        );
    }

    private static void registerExpie() {
        register(
                "expie",
                model(() -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).Body,
                        () -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).LeftArm,
                        () -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).LeftLeg,
                        () -> new ExpieModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ExpieModel.LAYER_LOCATION)).RightLeg),
                model(null, null, null, null, null, null)
        );
    }

    private static void registerFelix() {
        register(
                "felix",
                model(() -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Body,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Left_Arm,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Right_Arm, null, null),
                model(null, null, null, null,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Left_Leg,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Right_Leg),
                model(null, null, null, null,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Left_Leg2,
                        () -> new FelixModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(FelixModel.LAYER_LOCATION)).Right_Leg2)
        );
    }

    private static void registerGaster() {
        register(
                "gaster",
                model(() -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Body,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Left_Arm,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Right_Arm, null, null),
                model(null, null, null, null,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Left_Leg,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Right_Leg),
                model(null, null, null, null,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Left_boot,
                        () -> new GasterModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GasterModel.LAYER_LOCATION)).Right_boot)
        );
    }

    private static void registerGiselle() {
        register(
                "giselle",
                model(() -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).Body,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).LeftArm,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).LeftLeg,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).RightLeg),
                model(null, null, null, null,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).LeftBoot,
                        () -> new GiselleModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GiselleModel.LAYER_LOCATION)).RightBoot)
        );
    }

    private static void registerGriffith() {
        register(
                "griffith",
                model(() -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).Body,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).LeftArm,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).LeftLeg,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).RightLeg),
                model(null, null, null, null,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).LeftBoot,
                        () -> new GriffithModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(GriffithModel.LAYER_LOCATION)).RightBoot)
        );
    }

    private static void registerJayaUtomo() {
        register(
                "jaya_utomo",
                model(() -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Body,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Left_Arm,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Right_Arm, null, null),
                model(null, null, null, null,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Left_Leg,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Right_Leg),
                model(null, null, null, null,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Left_boot,
                        () -> new JayaUtomoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(JayaUtomoModel.LAYER_LOCATION)).Right_boot)
        );
    }

    private static void registerMinosPrime() {
        register(
                "minos_prime",
                model(() -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Body,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Left_Arm,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Right_Arm, null, null),
                model(null, null, null, null,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Left_Leg,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Right_Leg),
                model(null, null, null, null,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Left_boot,
                        () -> new MinosPrimeModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(MinosPrimeModel.LAYER_LOCATION)).Right_boot)
        );
    }

    private static void registerNiko() {
        register(
                "niko",
                model(() -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).Body,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).LeftArm,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).RightArm, null, null),
                model(null, null, null, null,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).LeftLeg,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).RightLeg),
                model(null, null, null, null,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).LeftBoot,
                        () -> new NikoModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NikoModel.LAYER_LOCATION)).RightBoot)
        );
    }

    private static void registerRalsei() {
        register(
                "ralsei",
                model(() -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Head, null, null, null, null, null),
                model(null, () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Body,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Left_Arm,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Right_Arm, null, null),
                model(null, null, null, null,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Left_Leg,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Right_Leg),
                model(null, null, null, null,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Left_Boot,
                        () -> new RalseiModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(RalseiModel.LAYER_LOCATION)).Right_Boot)
        );
    }

    private static void registerGabriel() {
        ResourceLocation registryId = id("gabriel");
        ResourceLocation texture = texture("gabriel");

        Supplier<GabrielModel<?>> source = () -> new GabrielModel<>(
                Minecraft.getInstance().getEntityModels().bakeLayer(GabrielModel.LAYER_LOCATION)
        );

        ModelRegistry.registerHead(
                registryId,
                model(() -> source.get().Head, null, null, null, null, null),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent,
                true,
                model(() -> source.get().HeadGlow, null, null, null, null, null),
                () -> texture,
                BuiltInModels::emissiveRendering,
                VortyLibRenderTypes::getEntityTranslucentEmissiveCull
        );

        ModelRegistry.registerBody(
                registryId,
                model(null, () -> source.get().Body,
                        () -> source.get().LeftArm,
                        () -> source.get().RightArm, null, null),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent,
                true,
                model(null, () -> source.get().BodyGlow, null, null, null, null),
                () -> texture,
                BuiltInModels::emissiveRendering,
                VortyLibRenderTypes::getEntityTranslucentEmissiveCull
        );

        ModelRegistry.registerLegs(
                registryId,
                model(null, null, null, null,
                        () -> source.get().LeftLeg,
                        () -> source.get().RightLeg),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerBoots(
                registryId,
                model(null, null, null, null,
                        () -> source.get().LeftBoot,
                        () -> source.get().RightBoot),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );
    }

    private static void registerMikkela() {
        ResourceLocation registryId = id("mikkela");
        ResourceLocation texture = texture("mikkela");

        Supplier<MikkelaModel<?>> source = () -> new MikkelaModel<>(
                Minecraft.getInstance().getEntityModels().bakeLayer(MikkelaModel.LAYER_LOCATION)
        );

        ModelRegistry.registerHead(
                registryId,
                model(() -> source.get().Head, null, null, null, null, null),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerBody(
                registryId,
                model(null, () -> source.get().Body,
                        () -> source.get().LeftArm,
                        () -> source.get().RightArm, null, null),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent,
                true,
                model(null, () -> source.get().BodyGlow, null, null, null, null),
                () -> texture,
                BuiltInModels::emissiveRendering,
                VortyLibRenderTypes::getEntityTranslucentEmissiveCull
        );

        ModelRegistry.registerLegs(
                registryId,
                model(null, null, null, null,
                        () -> source.get().LeftLeg,
                        () -> source.get().RightLeg),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );

        ModelRegistry.registerBoots(
                registryId,
                model(null, null, null, null, null, null),
                () -> texture,
                BuiltInModels::normalRendering,
                RenderType::entityTranslucent
        );
    }
}