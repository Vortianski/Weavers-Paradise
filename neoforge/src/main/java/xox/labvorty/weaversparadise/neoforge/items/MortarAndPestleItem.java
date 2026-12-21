package xox.labvorty.weaversparadise.neoforge.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MortarAndPestleItem extends Item {
    public MortarAndPestleItem() {
        super(
                new Properties()
                        .stacksTo(1)
        );
    }

    @Override
    public boolean hasCraftingRemainingItem(@NotNull ItemStack itemStack) {
        return true;
    }

    @Override
    public @NotNull ItemStack getCraftingRemainingItem(@NotNull ItemStack itemStack) {
        return itemStack.copy();
    }
}
