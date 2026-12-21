package xox.labvorty.weaversparadise.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

@Mixin(Player.class)
public abstract class BellStepMixin {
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
