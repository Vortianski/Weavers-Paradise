package xox.labvorty.weaversparadise.items.clothing.misc;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Skirt;

public class CottonSkirtItem extends DoubleSidedClothingItem implements Skirt {
    public CottonSkirtItem() {
        super(EquipmentSlot.LEGS);
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }

    @Override
    public int getClothAmount() {
        return 5;
    }

    @Override
    public Type getType() {
        return Type.SKIRT;
    }
}
