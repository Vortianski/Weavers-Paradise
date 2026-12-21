package xox.labvorty.weaversparadise.items.clothing.cap;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Cap;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class CapItem extends SingleSidedClothingItem implements Cap {
    public CapItem() {
        super(EquipmentSlot.HEAD);
    }

    @Override
    public String getMaterial() {
        return "denim";
    }

    @Override
    public int getClothAmount() {
        return 5;
    }

    @Override
    public Type getType() {
        return Type.CAP;
    }
}
