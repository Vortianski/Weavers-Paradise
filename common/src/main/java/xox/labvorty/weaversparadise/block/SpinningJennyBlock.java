package xox.labvorty.weaversparadise.block;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.block.entities.SpinningJennyBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;

public class SpinningJennyBlock extends WorkstationBlock.Directional {
    public SpinningJennyBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends SpinningJennyBlock> codec() {
        return simpleCodec(SpinningJennyBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SpinningJennyBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null : createTickerHelper(
                type, WeaversParadiseBlockEntities.SPINNING_JENNY_BE.get(),
                (world, pos, blockState, entity) -> entity.serverTick()
        );
    }

    @Override
    public @NotNull VoxelShape getShape(
            @NotNull BlockState blockState,
            @NotNull BlockGetter blockGetter,
            @NotNull BlockPos blockPos,
            @NotNull CollisionContext collisionContext
    ) {
        return switch (blockState.getValue(FACING)) {
            case NORTH -> box(1, 0.01, 1, 15, 13, 16);
            case EAST -> box(0, 0.01, 1, 15, 13, 15);
            case WEST -> box(1, 0.01, 1, 16, 13, 15);
            default -> box(1, 0.01, 0, 15, 13, 15);
        };
    }
}
