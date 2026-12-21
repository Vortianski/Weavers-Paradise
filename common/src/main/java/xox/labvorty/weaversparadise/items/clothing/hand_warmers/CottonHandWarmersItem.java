package xox.labvorty.weaversparadise.items.clothing.hand_warmers;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;

public class CottonHandWarmersItem extends DoubleSidedClothingItem implements HandWarmers {
    public CottonHandWarmersItem() {
        super(EquipmentSlot.FEET);
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }

    @Override
    public int getClothAmount() {
        return 4;
    }

    @Override
    public Type getType() {
        return Type.HAND_WARMERS;
    }
}
