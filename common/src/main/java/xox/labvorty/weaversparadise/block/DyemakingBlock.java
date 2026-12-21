package xox.labvorty.weaversparadise.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.block.entities.DyemakingBlockEntity;

public class DyemakingBlock extends WorkstationBlock.Directional {
    public DyemakingBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends DyemakingBlock> codec() {
        return simpleCodec(DyemakingBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DyemakingBlockEntity(pos, state);
    }

}
