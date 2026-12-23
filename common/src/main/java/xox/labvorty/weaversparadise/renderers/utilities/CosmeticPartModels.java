package xox.labvorty.weaversparadise.renderers.utilities;

import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.mixins.client.ItemPropertiesMixin;

public class CosmeticPartModels {
    public static void register() {
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            ItemPropertiesMixin.weaversparadise$register(
                    CosmeticRegistry.partItem(slot),
                    ResourceLocation.parse("weaversparadise:cosmetic_source"),
                    (stack, level, entity, seed) -> {
                        ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());
                        if (!CosmeticRegistry.hasPart(source, slot)) return 0.0F;

                        int index = CosmeticRegistry.iconIndex(source);
                        return index <= 13 ? index / 16.0F : 0.0F;
                    }
            );
        }
    }
}
