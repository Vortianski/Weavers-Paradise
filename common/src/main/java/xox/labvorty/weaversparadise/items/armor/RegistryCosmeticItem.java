package xox.labvorty.weaversparadise.items.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import xox.labvorty.weaversparadise.items.defined.RegistryModelReplacer;

import java.util.List;

public class RegistryCosmeticItem extends Item implements RegistryModelReplacer {
    private final ResourceLocation modelId;

    public RegistryCosmeticItem(ResourceLocation modelId) {
        super(
                new Properties()
                        .stacksTo(1)
                        .rarity(Rarity.RARE)
        );
        this.modelId = modelId;
    }

    public ResourceLocation getModelId() {
        return modelId;
    }

    @Override
    public ResourceLocation modelId() {
        return modelId;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, tooltipContext, list, tooltipFlag);
        list.add(Component.translatable("weaversparadise.tooltip.armor_cosmetics").withStyle(style -> style.withColor(ChatFormatting.GRAY)));
    }
}