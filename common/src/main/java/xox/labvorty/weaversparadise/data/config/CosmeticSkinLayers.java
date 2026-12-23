package xox.labvorty.weaversparadise.data.config;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticPreview;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class CosmeticSkinLayers {
    private static final ThreadLocal<Set<ModelPart>> HIDDEN_PARTS = new ThreadLocal<>();

    private static BiPredicate<LivingEntity, EquipmentSlot> cosmeticsChecker = (entity, slot) -> false;

    public static void setCosmeticsChecker(Predicate<LivingEntity> checker) {
        cosmeticsChecker = (entity, slot) -> checker.test(entity);
    }

    public static void setCosmeticsSlotChecker(BiPredicate<LivingEntity, EquipmentSlot> checker) {
        cosmeticsChecker = checker;
    }

    public static boolean shouldSkip(ModelPart part) {
        Set<ModelPart> parts = HIDDEN_PARTS.get();
        return parts != null && parts.contains(part);
    }

    public static void render(
            LivingEntity entity,
            PlayerModel<?> model,
            Runnable renderer
    ) {
        Set<ModelPart> previous = HIDDEN_PARTS.get();
        Set<ModelPart> hidden = Collections.newSetFromMap(new IdentityHashMap<>());

        if (!entity.isSpectator()) {
            if (hasArmor(entity, EquipmentSlot.HEAD)) {
                hidden.add(model.hat);
            }

            if (hasArmor(entity, EquipmentSlot.CHEST)) {
                hidden.add(model.jacket);
                hidden.add(model.leftSleeve);
                hidden.add(model.rightSleeve);
            }

            if (hasArmor(entity, EquipmentSlot.LEGS)
                    || hasArmor(entity, EquipmentSlot.FEET)) {
                hidden.add(model.leftPants);
                hidden.add(model.rightPants);
            }
        }

        HIDDEN_PARTS.set(hidden);

        try {
            renderer.run();
        } finally {
            if (previous == null) {
                HIDDEN_PARTS.remove();
            } else {
                HIDDEN_PARTS.set(previous);
            }
        }
    }

    private static boolean hasArmor(LivingEntity entity, EquipmentSlot slot) {
        ItemStack preview = CosmeticPreview.get(entity);
        boolean replaces = preview != null ? CosmeticRegistry.replaces(preview, slot) : cosmeticsChecker.test(entity, slot);
        return replaces && (WeaversConfig.fullArmor.getAsBoolean()
                || entity.getItemBySlot(slot).getItem() instanceof ArmorItem armor
                && armor.getEquipmentSlot() == slot);
    }
}