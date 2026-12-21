// Credits: Break this bone! by makar_flexer (legacy bend integration).
package xox.labvorty.weaversparadise.neoforge.compat.emotecraft;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kosmx.playerAnim.core.util.Pair;
import dev.kosmx.playerAnim.impl.Helper;
import dev.kosmx.playerAnim.impl.IAnimatedPlayer;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import dev.kosmx.playerAnim.impl.animation.IBendHelper;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.items.clothing.misc.LeatherGlovesItem;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.Skirt;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;
import xox.labvorty.weaversparadise.items.defined.Upperwear;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class BendContext {
    private static final float BODY_PIVOT = 0.375F;
    private static final ThreadLocal<LivingEntity> CURRENT = new ThreadLocal<>();
    private static final ThreadLocal<Boolean> FOLLOW_ARMS = ThreadLocal.withInitial(() -> false);
    private static final Set<ModelPart> ARM_PARTS = Collections.synchronizedSet(
            Collections.newSetFromMap(new WeakHashMap<>())
    );

    @Nullable
    public static LivingEntity enter(LivingEntity entity) {
        LivingEntity previous = CURRENT.get();
        CURRENT.set(entity);
        return previous;
    }

    public static void exit(@Nullable LivingEntity previous) {
        if (previous == null) {
            CURRENT.remove();
        } else {
            CURRENT.set(previous);
        }
    }

    public static boolean enterArmRendering(boolean enabled, LivingEntity entity) {
        boolean previous = FOLLOW_ARMS.get();
        FOLLOW_ARMS.set(enabled && CURRENT.get() == entity);
        return previous;
    }

    public static void exitArmRendering(boolean previous) {
        if (previous) {
            FOLLOW_ARMS.set(true);
        } else {
            FOLLOW_ARMS.remove();
        }
    }

    public static void initBend(ModelPart part, Direction direction) {
        IBendHelper.INSTANCE.initBend(part, direction);
    }

    public static void initArm(ModelPart part) {
        initBend(part, Direction.UP);
        ARM_PARTS.add(part);
    }

    @Nullable
    private static AnimationApplier activeAnimation() {
        if (!Helper.isBendEnabled() || !(CURRENT.get() instanceof IAnimatedPlayer player)) {
            return null;
        }

        AnimationApplier animation = player.playerAnimator_getAnimation();
        return animation != null && animation.isActive() ? animation : null;
    }

    @Nullable
    public static Pair<Float, Float> bodyBend() {
        AnimationApplier animation = activeAnimation();
        return animation == null ? null : animation.getBend("body");
    }

    @Nullable
    public static Pair<Float, Float> armBodyBend(ModelPart part) {
        if (!FOLLOW_ARMS.get() || !ARM_PARTS.contains(part)) {
            return null;
        }
        return bodyBend();
    }

    @Nullable
    public static Pair<Float, Float> lowerClothingBend(ItemStack stack, LivingEntity entity) {
        if (CURRENT.get() != entity) {
            return null;
        }
        if (!(stack.getItem() instanceof Upperwear
                || stack.getItem() instanceof Pants
                || stack.getItem() instanceof ThighHighs
                || stack.getItem() instanceof HandWarmers
                || stack.getItem() instanceof LeatherGlovesItem
                || stack.getItem() instanceof Skirt)) {
            return null;
        }
        return bodyBend();
    }

    public static void applyBend(PoseStack poseStack, Pair<Float, Float> bend) {
        IBendHelper.rotateMatrixStack(poseStack, bend);
    }

    public static void undoBend(PoseStack poseStack, Pair<Float, Float> bend) {
        float axisAngle = -bend.getLeft();
        Vector3f axis = new Vector3f((float) Math.cos(axisAngle), 0.0F, (float) Math.sin(axisAngle));
        poseStack.translate(0.0F, BODY_PIVOT, 0.0F);
        poseStack.mulPose(new Quaternionf().rotateAxis(-bend.getRight(), axis));
        poseStack.translate(0.0F, -BODY_PIVOT, 0.0F);
    }
}
