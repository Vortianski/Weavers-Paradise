package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class CottonCropTopLongSleevedItem extends SingleSidedClothingItem implements Upperwear {
    public CottonCropTopLongSleevedItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 14;
    }

    @Override
    public Type getType() {
        return Type.CROP_TOP_LONG_SLEEVED;
    }

    @Override
    public String getMaterial() {
        return "cotton";
    }
}
