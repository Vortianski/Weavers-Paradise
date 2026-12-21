package xox.labvorty.weaversparadise.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(TurtleEggBlock.class)
public abstract class TurtleEggEnchantmentMixin {
    @Inject(method = "destroyEgg", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$protectEggs(Level level, BlockState state, BlockPos pos, Entity entity, int chance, CallbackInfo ci) {
        if (ClothingEnchantmentEffects.surefooted(entity)) ci.cancel();
    }
}
