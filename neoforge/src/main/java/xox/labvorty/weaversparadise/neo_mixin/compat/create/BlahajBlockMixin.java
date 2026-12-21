package xox.labvorty.weaversparadise.neo_mixin.compat.create;

import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import com.simibubi.create.content.logistics.stockTicker.StockTickerInteractionHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.block.BlahajBlock;
import xox.labvorty.weaversparadise.block.PlushieBlock;
import xox.labvorty.weaversparadise.items.misc.PlushieRenameTokenItem;
import xox.labvorty.weaversparadise.neoforge.compat.create.StockKeeperCompat;

@Mixin(BlockBehaviour.class)
public abstract class BlahajBlockMixin {
    @Inject(
            method = "useItemOn",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$openStock(
            ItemStack itemStack,
            BlockState blockState,
            Level level,
            BlockPos blockPos,
            Player player,
            InteractionHand interactionHand,
            BlockHitResult blockHitResult,
            CallbackInfoReturnable<ItemInteractionResult> cir
    ) {
        Object object = this;
        if (object instanceof BlahajBlock || object instanceof PlushieBlock) {
            if (object instanceof PlushieBlock && itemStack.getItem() instanceof PlushieRenameTokenItem) {
                return;
            }
            StockTickerBlockEntity stockTicker = StockKeeperCompat.findTicker(level, blockPos);
            if (stockTicker != null) {
                StockTickerInteractionHandler.interactWithLogisticsManagerAt(player, level, stockTicker.getBlockPos());
                cir.setReturnValue(ItemInteractionResult.SUCCESS);
            }
        }
    }

}
