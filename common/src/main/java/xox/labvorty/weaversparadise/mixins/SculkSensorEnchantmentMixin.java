package xox.labvorty.weaversparadise.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;
import xox.labvorty.weaversparadise.items.clothing.hand_warmers.WoolHandWarmersItem;
import xox.labvorty.weaversparadise.items.clothing.thigh_highs.WoolThighHighsItem;

@Mixin(targets = "net.minecraft.world.level.block.entity.SculkSensorBlockEntity$VibrationUser")
public abstract class SculkSensorEnchantmentMixin {
    @Inject(method = "canReceiveVibration", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$soundMuffler(
            ServerLevel level,
            BlockPos pos,
            Holder<GameEvent> event,
            GameEvent.Context context,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!(context.sourceEntity() instanceof Player player)) return;

        if ((event.is(GameEvent.STEP.key()) || event.is(GameEvent.HIT_GROUND.key())) && ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.SOUND_MUFFLER, stack -> stack.getItem() instanceof WoolThighHighsItem) > 0) {
            cir.setReturnValue(false);
        }

        if ((event.is(GameEvent.BLOCK_PLACE.key())
                || event.is(GameEvent.BLOCK_DESTROY.key())
                || event.is(GameEvent.BLOCK_ACTIVATE.key())
                || event.is(GameEvent.BLOCK_DEACTIVATE.key())
                || event.is(GameEvent.BLOCK_CHANGE.key()))
                && ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.SOUND_MUFFLER, stack -> stack.getItem() instanceof WoolHandWarmersItem) > 0
        ) {
            cir.setReturnValue(false);
        }
    }
}
