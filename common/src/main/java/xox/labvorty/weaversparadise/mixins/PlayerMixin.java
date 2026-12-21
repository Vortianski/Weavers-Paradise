package xox.labvorty.weaversparadise.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @WrapMethod(method = "jumpFromGround")
    private void weaversparadise$enduranceJump(Operation<Void> original) {
        ClothingEnchantmentEffects.duringMovement((Player) (Object) this, () -> original.call());
    }

    @ModifyVariable(method = "causeFoodExhaustion", at = @At("HEAD"), argsOnly = true)
    private float weaversparadise$enduranceExhaustion(float amount) {
        return ClothingEnchantmentEffects.movementExhaustion((Player) (Object) this, amount);
    }

    @Inject(method = "getDestroySpeed", at = @At("RETURN"), cancellable = true)
    private void weaversparadise$starMan(BlockState state, CallbackInfoReturnable<Float> cir) {
        Player player = (Player) (Object) this;
        if (!player.onGround() && ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.STAR_MAN) > 0) {
            cir.setReturnValue(cir.getReturnValue() * 5.0F);
        }
    }

    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$heartHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        Player player = (Player) (Object) this;

        if (EquipmentItems.find(player, "choker_trinket").is(WeaversParadiseItems.HEART.get())) {
            cir.setReturnValue(WeaversParadiseSoundEvents.HURT_OLD);
        }
    }

    @Inject(method = "getFallSounds", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$heartFallSounds(CallbackInfoReturnable<LivingEntity.Fallsounds> cir) {
        Player player = (Player) (Object) this;

        if (EquipmentItems.find(player, "choker_trinket").is(WeaversParadiseItems.HEART.get())) {
            cir.setReturnValue(new LivingEntity.Fallsounds(
                    WeaversParadiseSoundEvents.FALL_SMALL_OLD,
                    WeaversParadiseSoundEvents.FALL_BIG_OLD
            ));
        }
    }

    @Inject(method = "playStepSound", at = @At("HEAD"))
    private void weaversparadise$playBellSound(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player) || player.isSilent()) {
            return;
        }

        if (!EquipmentItems.find(player, "choker_trinket").is(WeaversParadiseItems.BELL.get())) {
            return;
        }

        player.level().playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                WeaversParadiseSoundEvents.BELL,
                SoundSource.PLAYERS,
                0.25F,
                1.0F + ((player.getRandom().nextFloat() * 0.1f) * (player.getRandom().nextBoolean() ? 1 : -1))
        );
    }
}
