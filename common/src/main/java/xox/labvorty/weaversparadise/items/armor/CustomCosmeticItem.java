package xox.labvorty.weaversparadise.items.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;

import java.util.List;

public class CustomCosmeticItem extends RegistryCosmeticItem {
    public CustomCosmeticItem() {
        super(ResourceLocation.parse("weaversparadise:custom"));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        CosmeticPartsData data = CosmeticRegistry.data(stack);
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            ResourceLocation source = data.parts().get(slot);
            if (source != null) {
                tooltip.add(data.partStack(slot).getHoverName().copy().withStyle(ChatFormatting.GRAY));
            }
        }

        tooltip.add(Component.translatable("weaversparadise.cosmetics.stitching_table").withStyle(ChatFormatting.DARK_GRAY));
    }
}
