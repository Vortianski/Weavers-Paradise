package xox.labvorty.weaversparadise.neoforge.compat.create;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import net.createmod.catnip.data.Iterate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;

public final class StockKeeperCompat {
    public static StockTickerBlockEntity findTicker(Level level, BlockPos keeperPos) {
        if (level == null) return null;
        for (int y : Iterate.zeroAndOne) {
            for (Direction side : Iterate.horizontalDirections) {
                BlockPos pos = keeperPos.above(y).relative(side);
                if (!level.isLoaded(pos) || !AllBlocks.STOCK_TICKER.has(level.getBlockState(pos))) continue;
                if (level.getBlockEntity(pos) instanceof StockTickerBlockEntity ticker && !ticker.isRemoved()) {
                    return ticker;
                }
            }
        }
        return null;
    }

    public static boolean hasKeeper(StockTickerBlockEntity ticker) {
        Level level = ticker.getLevel();
        if (level == null || ticker.isRemoved()) return false;
        for (int y : Iterate.zeroAndOne) {
            for (Direction side : Iterate.horizontalDirections) {
                BlockPos pos = ticker.getBlockPos().below(y).relative(side);
                if (!level.isLoaded(pos)) continue;
                BlockEntity keeper = level.getBlockEntity(pos);
                if (keeper != null && !keeper.isRemoved()
                        && (keeper instanceof BlahajBlockEntity || keeper instanceof PlushieBlockEntity)) return true;
            }
        }
        return false;
    }
}
