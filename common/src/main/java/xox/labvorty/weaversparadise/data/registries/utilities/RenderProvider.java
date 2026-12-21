package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.world.item.ItemStack;

public record RenderProvider(
        ItemStack itemStack,
        int packedLight,
        int packedOverlay
) {}