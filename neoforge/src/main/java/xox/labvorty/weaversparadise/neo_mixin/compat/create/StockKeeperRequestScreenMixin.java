package xox.labvorty.weaversparadise.neo_mixin.compat.create;

import com.simibubi.create.content.logistics.stockTicker.StockKeeperRequestScreen;
import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xox.labvorty.weaversparadise.neoforge.compat.create.StockKeeperCompat;

@Mixin(StockKeeperRequestScreen.class)
public class StockKeeperRequestScreenMixin {
    @Shadow
    StockTickerBlockEntity blockEntity;

    @Redirect(
            method = "containerTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;closeContainer()V"
            )
    )
    private void weaversparadise$preventClose(Player player) {
        if (StockKeeperCompat.hasKeeper(blockEntity)) {
            return;
        }

        player.closeContainer();
    }

}
