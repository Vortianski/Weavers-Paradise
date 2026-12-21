package xox.labvorty.weaversparadise.neo_mixin.compat.create;

import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.neoforge.compat.create.StockKeeperCompat;

@Mixin(StockTickerBlockEntity.class)
public abstract class StockTickerBlockEntityMixin {
    @Inject(
            method = "isKeeperPresent",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$testKeeper(
            CallbackInfoReturnable<Boolean> cir
    ) {
        StockTickerBlockEntity ticker =
                (StockTickerBlockEntity) (Object) this;

        if (StockKeeperCompat.hasKeeper(ticker)) {
            cir.setReturnValue(true);
        }
    }
}
