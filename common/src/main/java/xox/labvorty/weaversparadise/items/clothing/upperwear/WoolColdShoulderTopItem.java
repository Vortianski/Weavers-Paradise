package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class WoolColdShoulderTopItem extends SingleSidedClothingItem implements Upperwear {
    public WoolColdShoulderTopItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 14;
    }

    @Override
    public Type getType() {
        return Type.COLD_SHOULDER_TOP;
    }

    @Override
    public String getMaterial() {
        return "wool";
    }
}
