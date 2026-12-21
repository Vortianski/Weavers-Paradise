package xox.labvorty.weaversparadise.items.clothing.ushanka;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Ushanka;

public class UshankaItem extends DoubleSidedClothingItem implements Ushanka {
    public UshankaItem() {
        super(EquipmentSlot.HEAD);
    }

    @Override
    public String getMaterial() {
        return "wool";
    }

    @Override
    public int getClothAmount() {
        return 4;
    }

    @Override
    public Type getType() {
        return Type.USHANKA;
    }
}
