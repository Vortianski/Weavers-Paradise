package xox.labvorty.weaversparadise.items.clothing.misc;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

public class LeatherGlovesItem extends Item {
    public LeatherGlovesItem() {
        super(
                new Properties()
                        .durability(64)
                        .component(
                                DataComponents.DYED_COLOR,
                                new DyedItemColor(
                                        DyedItemColor.LEATHER_COLOR,
                                        false
                                )
                        )
        );
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
        return repairCandidate.is(Items.LEATHER);
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }
}
