package xox.labvorty.weaversparadise.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerEnchantmentMixin {
    @WrapMethod(method = "checkMovementStatistics")
    private void weaversparadise$enduranceMovement(double x, double y, double z, Operation<Void> original) {
        ClothingEnchantmentEffects.duringMovement((ServerPlayer) (Object) this, () -> original.call(x, y, z));
    }
}
