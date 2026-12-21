package xox.labvorty.weaversparadise.fabric.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MortarAndPestleItem extends Item {
    public MortarAndPestleItem() {
        super(
                new Properties()
                        .stacksTo(1)
        );
    }

    @Override
    public boolean hasCraftingRemainingItem() {
        return true;
    }

    @Override
    public ItemStack getRecipeRemainder(ItemStack itemStack) {
        return itemStack.copy();
    }
}
