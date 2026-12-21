package xox.labvorty.weaversparadise.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(FarmBlock.class)
public abstract class FarmBlockEnchantmentMixin {
    @Inject(method = "turnToDirt", at = @At("HEAD"), cancellable = true)
    private static void weaversparadise$protectFarmland(Entity entity, BlockState state, Level level, BlockPos pos, CallbackInfo ci) {
        if (ClothingEnchantmentEffects.surefooted(entity)) ci.cancel();
    }
}
