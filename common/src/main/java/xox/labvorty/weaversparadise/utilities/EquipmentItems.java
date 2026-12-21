package xox.labvorty.weaversparadise.utilities;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public final class EquipmentItems {
    private static BiFunction<LivingEntity, String, ItemStack> finder = (entity, slot) -> ItemStack.EMPTY;

    private static Function<LivingEntity, List<ItemStack>> allFinder = entity -> List.of();

    private static SlotUpdater slotUpdater = (entity, slot, updater) -> {};

    public static void setSlotUpdater(SlotUpdater value) {
        slotUpdater = value;
    }

    public static void updateSlot(LivingEntity entity, String slot, UnaryOperator<ItemStack> updater) {
        slotUpdater.update(entity, slot, updater);
    }

    public static void setAllFinder(Function<LivingEntity, List<ItemStack>> value) {
        allFinder = value;
    }

    public static List<ItemStack> all(LivingEntity entity) {
        return allFinder.apply(entity);
    }

    public static void setFinder(BiFunction<LivingEntity, String, ItemStack> value) {
        finder = value;
    }

    public static ItemStack find(LivingEntity entity, String slot) {
        return finder.apply(entity, slot);
    }

    @FunctionalInterface
    public interface SlotUpdater {
        void update(LivingEntity entity, String slot, UnaryOperator<ItemStack> updater);
    }
}
