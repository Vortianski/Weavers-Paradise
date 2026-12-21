package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class CottonTShirtItem extends SingleSidedClothingItem implements Upperwear {
    public CottonTShirtItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 12;
    }

    @Override
    public Type getType() {
        return Type.T_SHIRT;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
