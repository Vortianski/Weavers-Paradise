package xox.labvorty.weaversparadise.items.clothing.cape;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class DenimCapeItem extends SingleSidedClothingItem implements Cape {
    public DenimCapeItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public String getMaterial() {
        return "denim";
    }

    @Override
    public int getClothAmount() {
        return 6;
    }

    @Override
    public Type getType() {
        return Type.CAPE;
    }
}
