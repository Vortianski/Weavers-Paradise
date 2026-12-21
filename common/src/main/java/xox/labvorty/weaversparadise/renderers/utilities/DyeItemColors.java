package xox.labvorty.weaversparadise.renderers.utilities;

import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeDataColor;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;

public final class DyeItemColors {

    public static int bottledDye(ItemStack stack, int layer) {
        if (layer != 1) {
            return -1;
        }

        DyeItemData data = BottledDyeItem.getData(stack);
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putString("dyeType", data.dyeType());
        tag.putInt("lightValue", data.lightValue());

        return 0xFF000000 | DyeTypeRegistry.get(data.dyeType()).colorParser().apply(
                new DyeDataColor(layer, tag, data.primaryColor(), data.secondaryColor(), data.lightValue())
        );
    }

    public static int chromaticFruit(ItemStack stack, int layer) {
        return layer == 0 ? -1 : rainbow(layer * 2);
    }

    public static int chromaticDust(ItemStack stack, int layer) {
        return layer == 0 ? rainbow(0) : -1;
    }

    private static int rainbow(int offset) {
        Minecraft minecraft = Minecraft.getInstance();
        long ticks = minecraft.level == null ? 0 : minecraft.level.getGameTime();
        double phase = (ticks + offset) * 0.05;
        int red = (int) (Mth.clamp(Math.sin(phase) * 0.5 + 0.5, 0.0, 1.0) * 255);
        int green = (int) (Mth.clamp(Math.sin(phase + 2 * Math.PI / 3) * 0.5 + 0.5, 0.0, 1.0) * 255);
        int blue = (int) (Mth.clamp(Math.sin(phase + 4 * Math.PI / 3) * 0.5 + 0.5, 0.0, 1.0) * 255);
        return 0xFF000000 | red << 16 | green << 8 | blue;
    }
}
