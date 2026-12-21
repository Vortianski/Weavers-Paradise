package xox.labvorty.weaversparadise.fabric.items;

import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;

public class CottonBollItem extends Item {
    public CottonBollItem() {
        super(
                new Properties()
                        .stacksTo(16)
        );
    }

    @Override
    public boolean hasCraftingRemainingItem() {
        return true;
    }

    @Override
    public ItemStack getRecipeRemainder(ItemStack itemStack) {
        RandomSource randomSource = RandomSource.create();
        ItemStack stack = new ItemStack(WeaversParadiseItems.COTTON_SEEDS.get());
        stack.setCount(randomSource.nextInt(3));

        return stack;
    }
}
