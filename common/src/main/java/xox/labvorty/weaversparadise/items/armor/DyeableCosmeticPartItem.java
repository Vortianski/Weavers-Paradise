package xox.labvorty.weaversparadise.items.armor;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.data.tooltip_components.SingleSidedTooltipComponent;

import java.util.Optional;

public class DyeableCosmeticPartItem extends CosmeticPartItem {
    public DyeableCosmeticPartItem(CosmeticSlot slot, ResourceLocation source) {
        this(slot, source, new Properties());
    }

    public DyeableCosmeticPartItem(CosmeticSlot slot, ResourceLocation source, Properties properties) {
        super(slot, source, properties.component(
                WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                new SingleSidedClothingData(
                        new ClothingSideData("default", "default", "default",
                                0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 15, 15),
                        false,
                        new CompoundTag()
                )
        ));
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        SingleSidedClothingData data = stack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (data == null || data.side() == null) return Optional.empty();
        return Optional.of(new SingleSidedTooltipComponent(
                data, stack.getOrDefault(WeaversParadiseComponents.QUALITY.get(), -1)));
    }
}
