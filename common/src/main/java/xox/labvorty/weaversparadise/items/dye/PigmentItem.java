package xox.labvorty.weaversparadise.items.dye;


import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.DyedItemColor;

import java.util.ArrayList;
import java.util.List;

public class PigmentItem extends Item {
    public PigmentItem() {
        super(new Properties().component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false)));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip,
                                TooltipFlag flag) {
        int color = getColor(stack) & 0xFFFFFF;
        tooltip.add(Component.translatable("weaversparadise.tooltip.pigment_color",
                Component.literal(String.format("#%06X", color)).withColor(color == 0 ? 0x888888 : color))
                .withStyle(ChatFormatting.GRAY));
        if (flag.isAdvanced()) {
            tooltip.add(Component.literal("Red: " + (color >> 16 & 255)).withStyle(ChatFormatting.RED));
            tooltip.add(Component.literal("Green: " + (color >> 8 & 255)).withStyle(ChatFormatting.GREEN));
            tooltip.add(Component.literal("Blue: " + (color & 255)).withStyle(ChatFormatting.BLUE));
        }
    }

    public static List<ItemStack> getColorVariants(Item item) {
        List<ItemStack> variants = new ArrayList<>();
        int[] colors = {
                0xFFFFFF, 0x000000, 0xFF0000, 0x00FF00, 0x0000FF,
                0xFFFF00, 0x00FFFF, 0xFF00FF, 0xFF8000, 0x8000FF,
                0xFF80C0, 0x804020, 0x808080, 0xC0C0C0
        };

        for (int color : colors) {
            ItemStack stack = item.getDefaultInstance();
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(color, false));
            variants.add(stack);
        }

        return variants;
    }

    public static int getColor(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag.contains("red", 99) && tag.contains("green", 99) && tag.contains("blue", 99)) {
            return 0xFF000000 | Math.clamp(tag.getInt("red"), 0, 255) << 16
                    | Math.clamp(tag.getInt("green"), 0, 255) << 8 | Math.clamp(tag.getInt("blue"), 0, 255);
        }
        return 0xFF000000 | DyedItemColor.getOrDefault(stack, 0xFFFFFF);
    }
}
