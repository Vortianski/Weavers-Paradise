package xox.labvorty.weaversparadise.items.clothing.pompon_hat;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.PomponHat;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class PomponHatItem extends SingleSidedClothingItem implements PomponHat {
    public PomponHatItem() {
        super(EquipmentSlot.HEAD);
    }

    @Override
    public int getClothAmount() {
        return 5;
    }

    @Override
    public Type getType() {
        return Type.POMPON_HAT;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
