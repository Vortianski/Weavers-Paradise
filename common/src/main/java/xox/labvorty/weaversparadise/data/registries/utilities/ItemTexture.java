package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.resources.ResourceLocation;

public record ItemTexture(
        String clothingType,
        String stencil,
        String material,
        ResourceLocation textureOne,
        ResourceLocation textureTwo,
        boolean renderType
) {}