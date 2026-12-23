package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public record RenderProvider(
        ItemStack itemStack,
        int packedLight,
        int packedOverlay,
        LivingEntity livingEntity
) {
    public RenderProvider(ItemStack itemStack, int packedLight, int packedOverlay) {
        this(itemStack, packedLight, packedOverlay, null);
    }
}