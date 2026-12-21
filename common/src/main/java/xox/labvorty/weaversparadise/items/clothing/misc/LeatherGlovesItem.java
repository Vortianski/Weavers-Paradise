package xox.labvorty.weaversparadise.items.clothing.misc;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class LeatherGlovesItem extends Item {

    public LeatherGlovesItem() {
        super(new Properties().durability(64));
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
