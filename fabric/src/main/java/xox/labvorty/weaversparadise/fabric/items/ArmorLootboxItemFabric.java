package xox.labvorty.weaversparadise.fabric.items;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import xox.labvorty.weaversparadise.items.armor.ArmorLootboxItem;

import java.util.List;

public class ArmorLootboxItemFabric extends ArmorLootboxItem {
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        appendDropPreview(tooltip, Util.getMillis() / 50L);
    }
}
