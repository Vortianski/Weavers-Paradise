package xox.labvorty.weaversparadise.mixins;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

@Mixin(Player.class)
public abstract class HeartTrinketSoundMixin {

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
}
