package xox.labvorty.weaversparadise.items.clothing.thigh_highs;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;

public class WoolThighHighsItem extends DoubleSidedClothingItem implements ThighHighs {
    public WoolThighHighsItem() {
        super(EquipmentSlot.FEET);
    }

    @Override
    public String getMaterial() {
        return "wool";
    }

    @Override
    public int getClothAmount() {
        return 6;
    }

    @Override
    public Type getType() {
        return Type.THIGH_HIGHS;
    }
}
