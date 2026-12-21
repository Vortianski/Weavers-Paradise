package xox.labvorty.weaversparadise.data;

import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.List;

public final class ClothingDamage {

    private static final List<ResourceKey<DamageType>> DURABILITY_FRIENDLY = List.of(
            DamageTypes.CAMPFIRE,
            DamageTypes.CRAMMING,
            DamageTypes.DRAGON_BREATH,
            DamageTypes.DROWN,
            DamageTypes.FALL,
            DamageTypes.FIREBALL,
            DamageTypes.FLY_INTO_WALL,
            DamageTypes.FREEZE,
            DamageTypes.GENERIC,
            DamageTypes.GENERIC_KILL,
            DamageTypes.HOT_FLOOR,
            DamageTypes.IN_FIRE,
            DamageTypes.IN_WALL,
            DamageTypes.INDIRECT_MAGIC,
            DamageTypes.LAVA,
            DamageTypes.MAGIC,
            DamageTypes.ON_FIRE,
            DamageTypes.FELL_OUT_OF_WORLD,
            DamageTypes.OUTSIDE_BORDER,
            DamageTypes.STALAGMITE,
            DamageTypes.STARVE,
            DamageTypes.UNATTRIBUTED_FIREBALL,
            DamageTypes.WITHER
    );

    public static void onHurt(LivingEntity entity, DamageSource source, float damage) {
        if (entity.level().isClientSide || damage <= 0.0F
                || entity instanceof Player player && player.isCreative()
                || DURABILITY_FRIENDLY.stream().anyMatch(source::is)) {
            return;
        }

        boolean fallingObject = source.is(DamageTypes.FALLING_ANVIL)
                || source.is(DamageTypes.FALLING_BLOCK)
                || source.is(DamageTypes.FALLING_STALACTITE);

        int headDamage = Math.max(1, (int) (damage * (fallingObject ? 0.3F : 0.2F)));
        int bodyDamage = Math.max(1, (int) (damage * (fallingObject ? 0.1F : 0.2F)));

        damageSlots(entity, EquipmentSlot.HEAD, headDamage, "head");
        damageSlots(entity, EquipmentSlot.FEET, bodyDamage, "legwear");
        damageSlots(entity, EquipmentSlot.LEGS, bodyDamage, "pants");
        damageSlots(entity, EquipmentSlot.CHEST, bodyDamage, "upperwear", "gloves", "necklace", "choker_trinket", "cape");
    }

    private static void damageSlots(LivingEntity entity, EquipmentSlot armorSlot, int amount, String... accessorySlots) {
        ItemStack armor = entity.getItemBySlot(armorSlot);

        if (!armor.isEmpty()) {
            // Clothing in a vanilla equipment slot does not use ArmorItem's damage path.
            ItemStack updated = damageClothing(armor, amount, entity.getRandom());
            if (updated != armor) {
                entity.setItemSlot(armorSlot, updated);
            }

            // As in the old implementation, armor protects the corresponding accessory slots.
            return;
        }

        for (String slot : accessorySlots) {
            EquipmentItems.updateSlot(entity, slot, stack -> damageClothing(stack, amount, entity.getRandom()));
        }
    }

    private static ItemStack damageClothing(ItemStack stack, int amount, RandomSource random) {
        if (stack.isEmpty() || !stack.isDamageableItem()
                || !(stack.getItem() instanceof SingleSidedClothingItem
                || stack.getItem() instanceof DoubleSidedClothingItem)) {
            return stack;
        }

        int remaining = stack.getMaxDamage() - 1 - stack.getDamageValue();
        if (remaining <= 0) {
            return stack;
        }

        int unbreaking = 0;
        for (var entry : EnchantmentHelper.getEnchantmentsForCrafting(stack).entrySet()) {
            if (entry.getKey().is(Enchantments.UNBREAKING)) {
                unbreaking = Math.max(0, entry.getIntValue());
                break;
            }
        }

        int appliedDamage = 0;
        if (unbreaking == 0) {
            appliedDamage = Math.min(amount, remaining);
        } else {
            for (int i = 0; i < amount && appliedDamage < remaining; i++) {
                if (random.nextInt(unbreaking + 1) == 0) {
                    appliedDamage++;
                }
            }
        }

        if (appliedDamage == 0) {
            return stack;
        }

        ItemStack updated = stack.copy();
        updated.setDamageValue(stack.getDamageValue() + appliedDamage);
        return updated;
    }
}
