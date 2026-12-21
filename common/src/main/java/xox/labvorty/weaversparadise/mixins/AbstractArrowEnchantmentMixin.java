package xox.labvorty.weaversparadise.mixins;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowEnchantmentMixin {
    @Inject(method = "onHitEntity", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$deflectArrow(EntityHitResult hit, CallbackInfo ci) {
        if (!(hit.getEntity() instanceof Player player) || player.level().isClientSide) return;
        int level = ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.TOUGH_AS_NAILS);
        if (level == 0 || player.getRandom().nextFloat() >= level / 30.0F) return;

        AbstractArrow arrow = (AbstractArrow) (Object) this;
        Vec3 away = arrow.position().subtract(player.position()).normalize();
        double speed = Math.max(arrow.getDeltaMovement().length(), 0.8D) * 0.2D;
        Vec3 motion = away.scale(speed).add(0.0D, 0.15D, 0.0D);
        arrow.setDeltaMovement(motion);
        arrow.hurtMarked = true;
        arrow.setYRot((float) (Mth.atan2(motion.x, motion.z) * 180.0 / Math.PI));
        arrow.setXRot((float) (Mth.atan2(motion.y, motion.horizontalDistance()) * 180.0 / Math.PI));

        ci.cancel();
    }
}
