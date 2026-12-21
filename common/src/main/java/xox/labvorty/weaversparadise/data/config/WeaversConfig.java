package xox.labvorty.weaversparadise.data.config;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

public final class WeaversConfig {
    public static final List<String> COSPLAY_IDS = List.of("astolfo", "bridget", "felix", "griffith", "niko", "gabriel", "giselle", "mikkela", "expie", "gaster", "ralsei", "minos_prime", "jaya_utomo").stream().map(name -> "weaversparadise:" + name + "_cosmetics").toList();
    public static BooleanSupplier itemAbilities = () -> true;
    public static DoubleSupplier armorLootboxChance = () -> 0.05;
    public static DoubleSupplier plushieChance = () -> 0.05;
    public static BooleanSupplier fullArmor = () -> false;
    public static BooleanSupplier skinLayers = () -> false;
    public static Map<String, Supplier<List<? extends String>>> restrictors = Map.of();

    public static boolean restricted(LivingEntity entity, String type, EquipmentSlot slot) {
        if (entity == null || !restrictors.containsKey(type)) {
            return false;
        }
        List<? extends String> ids = restrictors.get(type).get();
        if (ids.isEmpty()) {
            return false;
        }
        if (matches(entity, entity.getItemBySlot(slot), ids, slot)) {
            return true;
        }

        for (ItemStack equipped : EquipmentItems.all(entity)) {
            if (matches(entity, equipped, ids, slot)) {
                return true;
            }
        }
        return false;
    }

    private static boolean matches(LivingEntity entity, ItemStack stack, List<? extends String> ids, EquipmentSlot slot) {
        if (stack.isEmpty() || !ids.contains(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString())) {
            return false;
        }
        if (!(stack.getItem() instanceof ModelReplacer)) {
            return true;
        }
        if (fullArmor.getAsBoolean()) {
            return true;
        }
        ItemStack armor = entity.getItemBySlot(slot);
        return !armor.isEmpty() && !(armor.getItem() instanceof SingleSidedClothingItem)
                && !(armor.getItem() instanceof DoubleSidedClothingItem);
    }
}
