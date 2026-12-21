package xox.labvorty.weaversparadise.data.components;


import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;

public final class DyeDataMigration {
    private static final String MIGRATED = "weaversparadise_dye_migrated";

    public static void migrate(ItemStack stack) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag.getBoolean(MIGRATED) || !tag.contains("dyeType", 8)) {
            return;
        }

        stack.set(WeaversParadiseComponents.DYE_ITEM_DATA.get(), new DyeItemData(
                tag.getString("dyeType"), color(tag, "One"), color(tag, "Two"),
                tag.contains("lightValue", 99) ? Math.clamp(tag.getInt("lightValue"), 0, 15) : 15
        ));

        if (stack.getItem() instanceof BottledDyeItem && tag.contains("amount", 99)) {
            stack.set(WeaversParadiseComponents.DYE_USES.get(), Math.clamp(tag.getInt("amount"), 0, BottledDyeItem.MAX_USES));
        }

        tag.putBoolean(MIGRATED, true);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    private static int color(CompoundTag tag, String side) {
        return 0xFF000000 | channel(tag, "colorRed" + side) << 16
                | channel(tag, "colorGreen" + side) << 8 | channel(tag, "colorBlue" + side);
    }

    private static int channel(CompoundTag tag, String key) {
        return tag.contains(key, 99) ? Math.clamp(tag.getInt(key), 0, 255) : 255;
    }
}
