package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;

import java.util.function.Function;
import java.util.function.Supplier;

public record CosplayProvider(
        Function<ModelData, HumanoidModel<?>> modelFunction,
        Supplier<ResourceLocation> textureFunction,
        Function<RenderProvider, ModelReplacer.RenderingData> renderingDataFunction,
        Function<ResourceLocation, RenderType> renderTypeFunction,
        boolean shouldRenderAdditional,
        Function<ModelData, HumanoidModel<?>> additionalModelFunction,
        Supplier<ResourceLocation> additionalTextureFunction,
        Function<RenderProvider, ModelReplacer.RenderingData> additionalRenderingDataFunction,
        Function<ResourceLocation, RenderType> additionalRenderTypeFunction
) {}