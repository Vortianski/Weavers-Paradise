package xox.labvorty.weaversparadise.items.clothing.pants;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class CottonPantsItem extends SingleSidedClothingItem implements Pants {
    public CottonPantsItem() {
        super(EquipmentSlot.LEGS);
    }

    @Override
    public int getClothAmount() {
        return 8;
    }

    @Override
    public Type getType() {
        return Type.PANTS;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
