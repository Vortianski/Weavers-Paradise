package xox.labvorty.weaversparadise.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.ClothingDamage;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.List;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "hurt", at = @At("RETURN"))
    private void weaversparadise$afterHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (!cir.getReturnValue() || amount <= 0 || entity.level().isClientSide) {
            return;
        }

        ClothingDamage.onHurt(entity, source, amount);

        if (!(entity instanceof Player player)) {
            return;
        }

        List<SoundEvent> sounds = ChokerAccessoryItem.getSounds(EquipmentItems.find(player, "choker_trinket"));
        if (!sounds.isEmpty()) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), sounds.get(player.getRandom().nextInt(sounds.size())), SoundSource.NEUTRAL, 1.0F, 0.9F + player.getRandom().nextFloat() * 0.2F);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void weaversparadise$updateEnchantmentAttributes(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (!entity.level().isClientSide) ClothingEnchantmentEffects.updateAttributes(entity);
    }

    @Inject(method = "getVisibilityPercent", at = @At("RETURN"), cancellable = true)
    private void weaversparadise$concealment(Entity observer, CallbackInfoReturnable<Double> cir) {
        if ((Object) this instanceof Player player && observer instanceof Enemy) {
            int level = ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.CONCEALMENT);
            if (level > 0) cir.setReturnValue(cir.getReturnValue() * (1.0 - 0.10 * level));
        }
    }

    @WrapMethod(method = "hurt")
    private boolean weaversparadise$damageEnchantments(DamageSource source, float amount, Operation<Boolean> original) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.level().isClientSide) return original.call(source, amount);

        if (entity instanceof Player player && source.is(DamageTypes.FLY_INTO_WALL)) {
            int level = ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.WINDBREAKER);
            amount *= 1.0F - 0.15F * level;
        }

        float healthBefore = entity.getHealth();
        boolean damaged = original.call(source, amount);
        float damage = Math.max(0.0F, healthBefore - entity.getHealth());

        if (damaged && damage > 0 && source.getEntity() instanceof Player attacker && attacker != entity) {
            int level = ClothingEnchantmentEffects.level(attacker, WeaversParadiseEnchantments.VAMPIRISM);
            if (level > 0) attacker.heal(damage * level / 15.0F);
        }

        return damaged;
    }
}
