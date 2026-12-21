package xox.labvorty.weaversparadise.data.listeners;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.gameevent.EntityPositionSource;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.phys.Vec3;

public class SculkPlayerListener implements GameEventListener {
    private final ServerPlayer player;
    private final PositionSource positionSource;

    public SculkPlayerListener(ServerPlayer player) {
        this.player = player;
        this.positionSource = new EntityPositionSource(player, player.getEyeHeight());
    }

    @Override
    public PositionSource getListenerSource() {
        return positionSource;
    }

    @Override
    public int getListenerRadius() {
        return 8;
    }

    @Override
    public boolean handleGameEvent(ServerLevel level, Holder<GameEvent> event, GameEvent.Context context, Vec3 position) {
        if (context.sourceEntity() == player || player.isRemoved() || player.serverLevel() != level) {
            return false;
        }

        return SculkPulse.trigger(player);
    }
}
