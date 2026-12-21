package xox.labvorty.weaversparadise.items.clothing.pants;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class OverallsItem extends SingleSidedClothingItem implements Pants {
    public OverallsItem() {
        super(EquipmentSlot.LEGS);
    }

    @Override
    public int getClothAmount() {
        return 16;
    }

    @Override
    public Type getType() {
        return Type.OVERALLS;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
