package xox.labvorty.weaversparadise.renderers.utilities;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.renderers.model.WornClothingRenderer;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.*;

public final class AnimatedClothingEquipment {
    public static List<ItemStack> collect(LivingEntity entity, boolean armsOnly) {
        List<ItemStack> result = new ArrayList<>();
        Set<ItemStack> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ItemStack stack : entity.getArmorSlots()) add(stack, armsOnly, seen, result);
        for (ItemStack stack : EquipmentItems.all(entity)) add(stack, armsOnly, seen, result);
        return result;
    }

    private static void add(ItemStack stack, boolean armsOnly, Set<ItemStack> seen, List<ItemStack> result) {
        if (stack.isEmpty() || !seen.add(stack)) {
            return;
        }
        if (armsOnly ? WornClothingRenderer.isArmClothing(stack) : WornClothingRenderer.isClothing(stack)) {
            result.add(stack);
        }
    }
}
