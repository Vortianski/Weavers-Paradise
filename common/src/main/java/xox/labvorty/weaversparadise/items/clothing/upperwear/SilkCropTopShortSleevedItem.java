package xox.labvorty.weaversparadise.items.clothing.upperwear;

import net.minecraft.world.entity.EquipmentSlot;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

public class SilkCropTopShortSleevedItem extends SingleSidedClothingItem implements Upperwear {
    public SilkCropTopShortSleevedItem() {
        super(EquipmentSlot.CHEST);
    }

    @Override
    public int getClothAmount() {
        return 12;
    }

    @Override
    public Type getType() {
        return Type.CROP_TOP_SHORT_SLEEVED;
    }

    @Override
    public String getMaterial() {
        return "silk";
    }
}
