package xox.labvorty.weaversparadise.data.components;


import net.minecraft.world.Container;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xox.labvorty.weaversparadise.items.dye.PigmentItem;

public final class DyeMixing {
    public static boolean isDye(ItemStack stack) {
        return stack.getItem() instanceof DyeItem || stack.getItem() instanceof PigmentItem;
    }

    public static int mix(Container inventory, int start, int end) {
        int red = 0;
        int green = 0;
        int blue = 0;
        int count = 0;

        for (int slot = start; slot < end; slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty() || !isDye(stack)) {
                continue;
            }
            int color = color(stack);

            red += color >> 16 & 255;
            green += color >> 8 & 255;
            blue += color & 255;
            count++;
        }

        return count == 0 ? 0xFFFFFFFF : 0xFF000000 | (red / count) << 16 | (green / count) << 8 | blue / count;
    }

    public static int color(ItemStack stack) {
        if (stack.getItem() instanceof PigmentItem) {
            return PigmentItem.getColor(stack);
        }
        if (stack.is(Items.WHITE_DYE)) {
            return 0xFFF9FFFE;
        }
        if (stack.is(Items.LIGHT_GRAY_DYE)) {
            return 0xFF9D9D97;
        }
        if (stack.is(Items.GRAY_DYE)) {
            return 0xFF474F52;
        }
        if (stack.is(Items.BLACK_DYE)) {
            return 0xFF1D1D21;
        }
        if (stack.is(Items.BROWN_DYE)) {
            return 0xFF835432;
        }
        if (stack.is(Items.RED_DYE)) {
            return 0xFFB02E26;
        }
        if (stack.is(Items.ORANGE_DYE)) {
            return 0xFFF9801D;
        }
        if (stack.is(Items.YELLOW_DYE)) {
            return 0xFFFED83D;
        }
        if (stack.is(Items.LIME_DYE)) {
            return 0xFF80C71F;
        }
        if (stack.is(Items.GREEN_DYE)) {
            return 0xFF5E7C16;
        }
        if (stack.is(Items.CYAN_DYE)) {
            return 0xFF169C9C;
        }
        if (stack.is(Items.LIGHT_BLUE_DYE)) {
            return 0xFF3AB3DA;
        }
        if (stack.is(Items.BLUE_DYE)) {
            return 0xFF3C44AA;
        }
        if (stack.is(Items.PURPLE_DYE)) {
            return 0xFF8932B8;
        }
        if (stack.is(Items.MAGENTA_DYE)) {
            return 0xFFC74EBD;
        }
        if (stack.is(Items.PINK_DYE)) {
            return 0xFFF38BAA;
        }

        return stack.getItem() instanceof DyeItem dye ? 0xFF000000 | dye.getDyeColor().getTextureDiffuseColor() : 0xFFFFFFFF;
    }

}
