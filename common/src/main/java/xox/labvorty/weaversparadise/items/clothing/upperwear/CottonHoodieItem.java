package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class CottonHoodieItem extends SingleSidedClothingItem implements Upperwear {
    public CottonHoodieItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 15;
    }

    @Override
    public Type getType() {
        return Type.HOODIE;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
