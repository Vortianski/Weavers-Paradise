package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.resources.ResourceLocation;

public record RenderData(
        String dyeType,
        String clothingType,
        ResourceLocation resourceLocation
) {}