package xox.labvorty.weaversparadise.data.enchantment;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.items.clothing.hand_warmers.SilkHandWarmersItem;
import xox.labvorty.weaversparadise.items.clothing.thigh_highs.CottonThighHighsItem;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public final class ClothingEnchantmentEffects {
    public static final TagKey<Item> ENCHANTABLE_CLOTHING = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath("weaversparadise", "enchantable_clothing")
    );

    private static final ThreadLocal<Player> MOVEMENT_EXHAUSTION_PLAYER = new ThreadLocal<>();

    public static int level(LivingEntity entity, ResourceKey<Enchantment> key) {
        return level(entity, key, stack -> true);
    }

    public static int level(LivingEntity entity, ResourceKey<Enchantment> key, Predicate<ItemStack> filter) {
        return level(equipped(entity), key, filter);
    }

    private static List<ItemStack> equipped(LivingEntity entity) {
        if (!WeaversConfig.itemAbilities.getAsBoolean()) {
            return List.of();
        }

        Set<ItemStack> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack stack : entity.getArmorSlots()) {
            if (usable(stack) && seen.add(stack)) stacks.add(stack);
        }

        for (ItemStack stack : EquipmentItems.all(entity)) {
            if (usable(stack) && seen.add(stack)) stacks.add(stack);
        }

        return stacks;
    }

    private static boolean usable(ItemStack stack) {
        return !stack.isEmpty() && stack.is(ENCHANTABLE_CLOTHING) && stack.isEnchanted()
                && (!stack.isDamageableItem() || stack.getMaxDamage() - stack.getDamageValue() > 1);
    }

    private static int level(List<ItemStack> stacks, ResourceKey<Enchantment> key, Predicate<ItemStack> filter) {
        int result = 0;

        for (ItemStack stack : stacks) {
            if (!filter.test(stack)) {
                continue;
            }

            for (var entry : EnchantmentHelper.getEnchantmentsForCrafting(stack).entrySet()) {
                Holder<Enchantment> enchantment = entry.getKey();
                if (enchantment.is(key) && enchantment.value().isSupportedItem(stack)) {
                    result = Math.max(result, Math.min(entry.getIntValue(), enchantment.value().getMaxLevel()));
                }
            }
        }

        return result;
    }

    public static void updateAttributes(LivingEntity entity) {
        List<ItemStack> equipped = equipped(entity);
        int oxygen = level(equipped, WeaversParadiseEnchantments.BREATHING_EXERCISE, stack -> true);
        int upperGrace = level(equipped, WeaversParadiseEnchantments.GRACEFUL, stack -> stack.getItem() instanceof Upperwear);
        int pantsGrace = level(equipped, WeaversParadiseEnchantments.GRACEFUL, stack -> stack.getItem() instanceof Pants);
        int handGrace = level(equipped, WeaversParadiseEnchantments.GRACEFUL, stack -> stack.getItem() instanceof SilkHandWarmersItem);
        int upperCozy = level(equipped, WeaversParadiseEnchantments.SOFT_AND_COZY, stack -> stack.getItem() instanceof Upperwear);
        int pantsCozy = level(equipped, WeaversParadiseEnchantments.SOFT_AND_COZY, stack -> stack.getItem() instanceof Pants);
        int feetCozy = level(equipped, WeaversParadiseEnchantments.SOFT_AND_COZY, stack -> stack.getItem() instanceof CottonThighHighsItem);

        // These attributes have a zero base. Multiplying it, as in the old implementation, gave no benefit.
        modifier(entity, Attributes.OXYGEN_BONUS, "breathing_exercise", oxygen / 6.0, AttributeModifier.Operation.ADD_VALUE);
        modifier(entity, Attributes.WATER_MOVEMENT_EFFICIENCY, "graceful_upperwear", upperGrace * 0.02, AttributeModifier.Operation.ADD_VALUE);
        modifier(entity, Attributes.WATER_MOVEMENT_EFFICIENCY, "graceful_pants", pantsGrace * 0.02, AttributeModifier.Operation.ADD_VALUE);
        modifier(entity, Attributes.SUBMERGED_MINING_SPEED, "graceful_hand_warmers", handGrace * 0.02, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        modifier(entity, Attributes.BURNING_TIME, "soft_and_cozy_upperwear", -upperCozy * 0.02, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        modifier(entity, Attributes.MOVEMENT_EFFICIENCY, "soft_and_cozy_pants", pantsCozy * 0.02, AttributeModifier.Operation.ADD_VALUE);
        modifier(entity, Attributes.SAFE_FALL_DISTANCE, "soft_and_cozy_thigh_highs", feetCozy * 0.25, AttributeModifier.Operation.ADD_VALUE);

        if (entity instanceof Player player) {
            boolean walking = player.onGround() && !player.isSprinting() && !player.isShiftKeyDown()
                    && !player.isInWater() && !player.isFallFlying() && !player.isPassenger() && !player.getAbilities().flying;
            int wayfarer = walking ? level(equipped, WeaversParadiseEnchantments.WAYFARER, stack -> true) : 0;
            int determination = player.getHealth() < player.getMaxHealth() * 0.3F
                    ? level(equipped, WeaversParadiseEnchantments.DETERMINATION, stack -> true) : 0;

            modifier(player, Attributes.MOVEMENT_SPEED, "wayfarer", wayfarer * 0.05, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            modifier(player, Attributes.MOVEMENT_SPEED, "determination", determination * 0.10, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        }
    }

    private static void modifier(LivingEntity entity, Holder<Attribute> attribute, String name, double value,
                                 AttributeModifier.Operation operation) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance == null) {
            return;
        }

        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("weaversparadise", "enchantment/" + name);
        AttributeModifier current = instance.getModifier(id);

        if (current != null && current.amount() == value && current.operation() == operation) {
            return;
        }
        if (current != null) instance.removeModifier(id);
        if (value != 0.0) instance.addTransientModifier(new AttributeModifier(id, value, operation));
    }

    public static void duringMovement(Player player, Runnable action) {
        Player previous = MOVEMENT_EXHAUSTION_PLAYER.get();
        MOVEMENT_EXHAUSTION_PLAYER.set(player);
        try {
            action.run();
        } finally {
            if (previous == null) MOVEMENT_EXHAUSTION_PLAYER.remove();
            else MOVEMENT_EXHAUSTION_PLAYER.set(previous);
        }
    }

    public static float movementExhaustion(Player player, float amount) {
        if (MOVEMENT_EXHAUSTION_PLAYER.get() != player) {
            return amount;
        }
        return amount * (1.0F - 0.10F * level(player, WeaversParadiseEnchantments.ENDURANCE));
    }

    public static boolean surefooted(Entity entity) {
        return entity instanceof Player player && level(player, WeaversParadiseEnchantments.SUREFOOTED) > 0;
    }
}
