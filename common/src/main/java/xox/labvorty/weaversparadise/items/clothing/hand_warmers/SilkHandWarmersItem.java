package xox.labvorty.weaversparadise.items.clothing.hand_warmers;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;

public class SilkHandWarmersItem extends DoubleSidedClothingItem implements HandWarmers {
    public SilkHandWarmersItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public String getMaterial() {
        return "silk";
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
