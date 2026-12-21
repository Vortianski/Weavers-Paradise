package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class SilkShirtItem extends SingleSidedClothingItem implements Upperwear {
    public SilkShirtItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 14;
    }

    @Override
    public Type getType() {
        return Type.SHIRT;
    }

    @Override
    public String getMaterial() {
        return "silk";
    }
}
