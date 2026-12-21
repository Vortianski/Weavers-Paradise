package xox.labvorty.weaversparadise.items.clothing.misc;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.DyedItemColor;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;

import java.util.ArrayList;
import java.util.List;

public class ChokerAccessoryItem extends Item {

    public ChokerAccessoryItem() {
        super(new Properties()
                .durability(100)
                .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false)));
    }

    public static List<SoundEvent> getSounds(ItemStack stack) {
        if (stack.is(WeaversParadiseItems.FISH.get())) {
            return List.of(SoundEvents.AXOLOTL_IDLE_AIR);
        }
        if (stack.is(WeaversParadiseItems.CAT_RING.get())) {
            return List.of(SoundEvents.CAT_PURR, SoundEvents.CAT_PURREOW, SoundEvents.CAT_AMBIENT);
        }
        if (stack.is(WeaversParadiseItems.RING.get())) {
            return List.of(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_SLEEP);
        }
        if (stack.is(WeaversParadiseItems.PLATE.get())) {
            return List.of(SoundEvents.WOLF_AMBIENT);
        }
        return List.of();
    }

    public static List<ItemStack> getVariants(Item item) {
        List<ItemStack> variants = new ArrayList<>();
        for (MetalType metal : MetalType.values()) {
            ItemStack stack = item.getDefaultInstance();
            setMetal(stack, metal);
            variants.add(stack);
        }
        return variants;
    }

    public static void setMetal(ItemStack stack, MetalType metal) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putString("metalType", metal.id);
        tag.putInt("color", metal.color);
        tag.putInt("damage", metal.durability);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        stack.set(DataComponents.DYED_COLOR, new DyedItemColor(metal.color & 0xFFFFFF, false));
        stack.set(DataComponents.MAX_DAMAGE, metal.durability);
        stack.set(DataComponents.DAMAGE, Math.min(stack.getDamageValue(), metal.durability - 1));
    }

    public static MetalType getMetal(ItemStack stack) {
        String id = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getString("metalType");
        for (MetalType type : MetalType.values()) {
            if (type.id.equals(id)) {
                return type;
            }
        }
        return MetalType.IRON;
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
        return repairCandidate.is(getMetal(stack).ingredient);
    }

    public enum MetalType {
        IRON("minecraft:iron_ingot", Items.IRON_INGOT, 0xFFFFFFFF, 100),
        GOLD("minecraft:gold_ingot", Items.GOLD_INGOT, 0xFFFFFFFF, 25),
        COPPER("minecraft:copper_ingot", Items.COPPER_INGOT, -34267, 50);

        private final String id;
        private final Item ingredient;
        private final int color;
        private final int durability;

        MetalType(String id, Item ingredient, int color, int durability) {
            this.id = id;
            this.ingredient = ingredient;
            this.color = color;
            this.durability = durability;
        }
    }
}
