package xox.labvorty.weaversparadise.data.recipes;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.DyeMixing;

import java.util.List;

/** Two illustrative dyemaking layouts, not actual crafting recipes. */
public record BottledDyeDisplay(boolean withCore) {
    public static List<BottledDyeDisplay> examples() {
        return List.of(new BottledDyeDisplay(false), new BottledDyeDisplay(true));
    }

    public ItemStack water() {
        return PotionContents.createItemStack(Items.POTION, Potions.WATER);
    }

    public ItemStack dye() {
        return new ItemStack(Items.RED_DYE);
    }

    public ItemStack core() {
        ItemStack stack = WeaversParadiseItems.DYE_CORE.get().getDefaultInstance();
        stack.set(WeaversParadiseComponents.DYE_ITEM_DATA.get(),
                new DyeItemData("glowstone", 0xFFFFFFFF, 0xFFFFFFFF, 15));
        return stack;
    }

    public ItemStack output() {
        ItemStack stack = WeaversParadiseItems.BOTTLED_DYE.get().getDefaultInstance();
        stack.set(WeaversParadiseComponents.DYE_ITEM_DATA.get(),
                new DyeItemData(withCore ? "glowstone" : "default", DyeMixing.color(dye()), 0xFFFFFFFF, 15));
        return stack;
    }
}
