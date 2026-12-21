package xox.labvorty.weaversparadise.items.clothing.cape;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.Cap;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

public class SilkCapeItem extends SingleSidedClothingItem implements Cape {
    public SilkCapeItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public String getMaterial() {
        return "silk";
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
