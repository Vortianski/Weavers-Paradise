package xox.labvorty.weaversparadise.items.armor;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;

public class CosmeticPartItem extends Item {
    private final CosmeticSlot slot;

    public CosmeticPartItem(CosmeticSlot slot) {
        this(slot, new Properties());
    }

    public CosmeticPartItem(CosmeticSlot slot, Properties properties) {
        super(properties.stacksTo(1));
        this.slot = slot;
    }

    public CosmeticPartItem(CosmeticSlot slot, ResourceLocation source, Properties properties) {
        this(slot, properties.component(WeaversParadiseComponents.COSMETIC_SOURCE.get(), source));
    }

    public CosmeticSlot slot() {
        return slot;
    }

    @Override
    public Component getName(ItemStack stack) {
        ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());
        if (!CosmeticRegistry.hasPart(source, slot) || CosmeticRegistry.hasPartFactory(source, slot)) {
            return super.getName(stack);
        }
        return Component.translatable("item.weaversparadise.cosmetic_part.name",
                Component.translatable("item." + source.getNamespace() + "." + CosmeticRegistry.itemId(source).getPath()),
                super.getName(stack));
    }
}
