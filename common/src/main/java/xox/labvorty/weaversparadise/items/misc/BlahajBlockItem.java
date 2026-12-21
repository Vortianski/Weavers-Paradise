package xox.labvorty.weaversparadise.items.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedBlockItem;

public class BlahajBlockItem extends DoubleSidedBlockItem implements Plushie {
    public BlahajBlockItem(Block block) {
        super(block);
    }

    @Override
    protected boolean updateCustomBlockEntityTag(@NotNull BlockPos pos, @NotNull Level level, @Nullable Player player, @NotNull ItemStack stack, @NotNull BlockState state) {
        BlockEntity blockEntity = level.getBlockEntity(pos);

        if (blockEntity instanceof BlahajBlockEntity blahajBlockEntity) {
            blahajBlockEntity.setItemStack(stack);
        }

        return super.updateCustomBlockEntityTag(pos, level, player, stack, state);
    }
}
