package xox.labvorty.weaversparadise.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.block.entities.DyeingBarrelBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;

public class DyeingBarrelBlock extends WorkstationBlock {
    public DyeingBarrelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends DyeingBarrelBlock> codec() {
        return simpleCodec(DyeingBarrelBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DyeingBarrelBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null : createTickerHelper(
                type, WeaversParadiseBlockEntities.DYEING_BARREL_BE.get(),
                (world, pos, blockState, entity) -> entity.serverTick()
        );
    }
}
