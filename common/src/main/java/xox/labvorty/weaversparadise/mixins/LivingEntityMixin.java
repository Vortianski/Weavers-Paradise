package xox.labvorty.weaversparadise.mixins;

import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.data.ClothingDamage;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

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
        var sounds = ChokerAccessoryItem.getSounds(EquipmentItems.find(player, "choker_trinket"));
        if (!sounds.isEmpty()) player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                sounds.get(player.getRandom().nextInt(sounds.size())), SoundSource.NEUTRAL, 1.0F, 0.9F + player.getRandom().nextFloat() * 0.2F);
    }
}
