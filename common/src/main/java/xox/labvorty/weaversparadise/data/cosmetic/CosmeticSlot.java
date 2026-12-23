package xox.labvorty.weaversparadise.data.cosmetic;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EquipmentSlot;

public enum CosmeticSlot implements StringRepresentable {
    HEAD("head", EquipmentSlot.HEAD, false),
    BODY("body", EquipmentSlot.CHEST, false),
    LEGS("legs", EquipmentSlot.LEGS, false),
    BOOTS("boots", EquipmentSlot.FEET, false),
    ADDITIONAL_HEAD("additional_head", EquipmentSlot.HEAD, true),
    ADDITIONAL_BODY("additional_body", EquipmentSlot.CHEST, true),
    ADDITIONAL_LEGS("additional_legs", EquipmentSlot.LEGS, true),
    ADDITIONAL_BOOTS("additional_boots", EquipmentSlot.FEET, true);

    public static final Codec<CosmeticSlot> CODEC = StringRepresentable.fromEnum(CosmeticSlot::values);

    private final String name;
    private final EquipmentSlot slot;
    private final boolean additional;

    CosmeticSlot(String name, EquipmentSlot slot, boolean additional) {
        this.name = name;
        this.slot = slot;
        this.additional = additional;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public EquipmentSlot equipmentSlot() {
        return slot;
    }

    public boolean additional() {
        return additional;
    }

    public static CosmeticSlot of(EquipmentSlot slot, boolean additional) {
        for (CosmeticSlot part : values()) {
            if (part.slot == slot && part.additional == additional) return part;
        }
        throw new IllegalArgumentException("Not an armor slot: " + slot);
    }
}
