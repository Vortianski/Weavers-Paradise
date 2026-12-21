package xox.labvorty.weaversparadise.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(Player.class)
public abstract class PlayerEnchantmentMixin {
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
}
