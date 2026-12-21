package xox.labvorty.weaversparadise.items.clothing.pants;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class CottonShortsItem extends SingleSidedClothingItem implements Pants {
    public CottonShortsItem() {
        super(EquipmentSlot.LEGS);
    }

    @Override
    public int getClothAmount() {
        return 8;
    }

    @Override
    public Type getType() {
        return Type.SHORTS;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
