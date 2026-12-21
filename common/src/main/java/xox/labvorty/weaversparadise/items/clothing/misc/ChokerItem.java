package xox.labvorty.weaversparadise.items.clothing.misc;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;

public class ChokerItem extends DoubleSidedClothingItem {
    public ChokerItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 0;
    }
}
