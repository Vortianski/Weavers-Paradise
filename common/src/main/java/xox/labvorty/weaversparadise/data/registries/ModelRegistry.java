package xox.labvorty.weaversparadise.data.registries;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.data.registries.utilities.CosplayProvider;
import xox.labvorty.weaversparadise.data.registries.utilities.ModelData;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderProvider;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

public final class ModelRegistry {
    private static final HumanoidModel<?> EMPTY = new HumanoidModel<>(
            new ModelPart(
                    Collections.emptyList(),
                    Map.of(
                            "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                            "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())
                    )
            )
    );
    private static final CosplayProvider DEFAULT = new CosplayProvider(
            modelData -> EMPTY,
            () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
            renderProvider -> new ModelReplacer.RenderingData(-1, renderProvider.packedLight(), renderProvider.packedOverlay()),
            RenderType::entityTranslucent,
            false,
            modelData -> EMPTY,
            () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
            renderProvider -> new ModelReplacer.RenderingData(-1, renderProvider.packedLight(), renderProvider.packedOverlay()),
            RenderType::entityTranslucent
    );

    private static final Map<ResourceLocation, Map<CosmeticSlot, Function<ModelData, HumanoidModel<?>>>> PART_MODELS = new HashMap<>();
    private static final Map<ResourceLocation, Map<CosmeticSlot, Function<RenderProvider, List<ModelReplacer.RenderPass>>>> RENDER_PASSES = new HashMap<>();

    public static void registerPart(ResourceLocation source, CosmeticSlot slot,
                                    Function<ModelData, HumanoidModel<?>> model,
                                    Function<RenderProvider, List<ModelReplacer.RenderPass>> passes) {
        if (getPartModel(source, slot) != null || getRenderPasses(source, slot) != null) {
            throw new IllegalArgumentException("Duplicate cosmetic model provider: " + source + " / " + slot);
        }
        PART_MODELS.computeIfAbsent(source, ignored -> new EnumMap<>(CosmeticSlot.class)).put(slot, model);
        registerRenderPasses(source, slot, passes);
    }

    public static Function<ModelData, HumanoidModel<?>> getPartModel(ResourceLocation source, CosmeticSlot slot) {
        return PART_MODELS.getOrDefault(source, Map.of()).get(slot);
    }

    public static void registerRenderPasses(ResourceLocation source, CosmeticSlot slot,
                                            Function<RenderProvider, List<ModelReplacer.RenderPass>> provider) {
        if (RENDER_PASSES.computeIfAbsent(source, ignored -> new EnumMap<>(CosmeticSlot.class))
                .putIfAbsent(slot, provider) != null) {
            throw new IllegalArgumentException("Duplicate cosmetic render provider: " + source + " / " + slot);
        }
    }

    public static Function<RenderProvider, List<ModelReplacer.RenderPass>> getRenderPasses(
            ResourceLocation source, CosmeticSlot slot
    ) {
        return RENDER_PASSES.getOrDefault(source, Map.of()).get(slot);
    }

    private static final Map<ResourceLocation, CosplayProvider> head = new HashMap<>();
    private static final Map<ResourceLocation, CosplayProvider> body = new HashMap<>();
    private static final Map<ResourceLocation, CosplayProvider> legs = new HashMap<>();
    private static final Map<ResourceLocation, CosplayProvider> boots = new HashMap<>();

    public static void registerHead(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction
    ) {
        registerHead(
                resourceLocation,
                modelFunction,
                textureFunction,
                renderingDataFunction,
                renderTypeFunction,
                false,
                modelData -> EMPTY,
                () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
                renderProvider -> new ModelReplacer.RenderingData(
                        -1,
                        renderProvider.packedLight(),
                        renderProvider.packedOverlay()
                ),
                RenderType::entityTranslucent
        );
    }

    public static void registerHead(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction,
            boolean shouldRender,
            Function<ModelData, HumanoidModel<?>> additionalModelFunction,
            Supplier<ResourceLocation> additionalTextureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> additionalRenderingDataFunction,
            Function<ResourceLocation, RenderType> additionalRenderTypeFunction
    ) {
        register(
                head,
                resourceLocation,
                new CosplayProvider(
                        modelFunction,
                        textureFunction,
                        renderingDataFunction,
                        renderTypeFunction,
                        shouldRender,
                        additionalModelFunction,
                        additionalTextureFunction,
                        additionalRenderingDataFunction,
                        additionalRenderTypeFunction
                )
        );
    }

    public static void registerBody(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction
    ) {
        registerBody(
                resourceLocation,
                modelFunction,
                textureFunction,
                renderingDataFunction,
                renderTypeFunction,
                false,
                modelData -> EMPTY,
                () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
                renderProvider -> new ModelReplacer.RenderingData(
                        -1,
                        renderProvider.packedLight(),
                        renderProvider.packedOverlay()
                ),
                RenderType::entityTranslucent
        );
    }

    public static void registerBody(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction,
            boolean shouldRender,
            Function<ModelData, HumanoidModel<?>> additionalModelFunction,
            Supplier<ResourceLocation> additionalTextureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> additionalRenderingDataFunction,
            Function<ResourceLocation, RenderType> additionalRenderTypeFunction
    ) {
        register(
                body,
                resourceLocation,
                new CosplayProvider(
                        modelFunction,
                        textureFunction,
                        renderingDataFunction,
                        renderTypeFunction,
                        shouldRender,
                        additionalModelFunction,
                        additionalTextureFunction,
                        additionalRenderingDataFunction,
                        additionalRenderTypeFunction
                )
        );
    }

    public static void registerLegs(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction
    ) {
        registerLegs(
                resourceLocation,
                modelFunction,
                textureFunction,
                renderingDataFunction,
                renderTypeFunction,
                false,
                modelData -> EMPTY,
                () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
                renderProvider -> new ModelReplacer.RenderingData(
                        -1,
                        renderProvider.packedLight(),
                        renderProvider.packedOverlay()
                ),
                RenderType::entityTranslucent
        );
    }

    public static void registerLegs(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction,
            boolean shouldRender,
            Function<ModelData, HumanoidModel<?>> additionalModelFunction,
            Supplier<ResourceLocation> additionalTextureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> additionalRenderingDataFunction,
            Function<ResourceLocation, RenderType> additionalRenderTypeFunction
    ) {
        register(
                legs,
                resourceLocation,
                new CosplayProvider(
                        modelFunction,
                        textureFunction,
                        renderingDataFunction,
                        renderTypeFunction,
                        shouldRender,
                        additionalModelFunction,
                        additionalTextureFunction,
                        additionalRenderingDataFunction,
                        additionalRenderTypeFunction
                )
        );
    }

    public static void registerBoots(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction
    ) {
        registerBoots(
                resourceLocation,
                modelFunction,
                textureFunction,
                renderingDataFunction,
                renderTypeFunction,
                false,
                modelData -> EMPTY,
                () -> ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"),
                renderProvider -> new ModelReplacer.RenderingData(
                        -1,
                        renderProvider.packedLight(),
                        renderProvider.packedOverlay()
                ),
                RenderType::entityTranslucent
        );
    }

    public static void registerBoots(
            ResourceLocation resourceLocation,
            Function<ModelData, HumanoidModel<?>> modelFunction,
            Supplier<ResourceLocation> textureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
            Function<ResourceLocation, RenderType> renderTypeFunction,
            boolean shouldRender,
            Function<ModelData, HumanoidModel<?>> additionalModelFunction,
            Supplier<ResourceLocation> additionalTextureFunction,
            Function<RenderProvider, ModelReplacer.RenderingData> additionalRenderingDataFunction,
            Function<ResourceLocation, RenderType> additionalRenderTypeFunction
    ) {
        register(
                boots,
                resourceLocation,
                new CosplayProvider(
                        modelFunction,
                        textureFunction,
                        renderingDataFunction,
                        renderTypeFunction,
                        shouldRender,
                        additionalModelFunction,
                        additionalTextureFunction,
                        additionalRenderingDataFunction,
                        additionalRenderTypeFunction
                )
        );
    }

    private static void register(
            Map<ResourceLocation, CosplayProvider> registry,
            ResourceLocation resourceLocation,
            CosplayProvider provider
    ) {
        if (registry.putIfAbsent(resourceLocation, provider) != null) {
            throw new IllegalArgumentException("Duplicate cosplay model provider: " + resourceLocation);
        }
    }

    public static CosplayProvider getHead(ResourceLocation resourceLocation) {
        return head.getOrDefault(resourceLocation, DEFAULT);
    }

    public static CosplayProvider getBody(ResourceLocation resourceLocation) {
        return body.getOrDefault(resourceLocation, DEFAULT);
    }

    public static CosplayProvider getLegs(ResourceLocation resourceLocation) {
        return legs.getOrDefault(resourceLocation, DEFAULT);
    }

    public static CosplayProvider getBoots(ResourceLocation resourceLocation) {
        return boots.getOrDefault(resourceLocation, DEFAULT);
    }
}