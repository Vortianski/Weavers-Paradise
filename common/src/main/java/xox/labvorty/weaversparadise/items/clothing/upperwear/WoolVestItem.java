package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class WoolVestItem extends SingleSidedClothingItem implements Upperwear {
    public WoolVestItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 8;
    }

    @Override
    public Type getType() {
        return Type.TOP;
    }

    @Override
    public String getMaterial() {
        return "wool";
    }
}
