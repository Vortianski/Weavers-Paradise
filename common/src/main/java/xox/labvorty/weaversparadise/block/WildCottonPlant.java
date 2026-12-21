package xox.labvorty.weaversparadise.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.SuspiciousStewEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;


public class WildCottonPlant extends FlowerBlock {
    public WildCottonPlant() {
        super(SuspiciousStewEffects.EMPTY, Properties.of()
                .noCollission()
                .sound(SoundType.GRASS)
                .instabreak()
                .offsetType(OffsetType.NONE)
                .pushReaction(PushReaction.DESTROY)
                .mapColor(MapColor.PLANT)
        );
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        CottonHarvest.protectOrDamage(level, player);

        return super.playerWillDestroy(level, pos, state, player);
    }
}
