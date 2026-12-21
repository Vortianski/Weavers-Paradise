package xox.labvorty.weaversparadise.data.listeners;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.ObjLongConsumer;
import java.util.function.ToLongFunction;

public final class SculkPulse {
    public static final int DURATION = 60;

    private static ToLongFunction<LivingEntity> read = entity -> 0L;
    private static ObjLongConsumer<LivingEntity> write = (entity, value) -> {};

    public static void register(ToLongFunction<LivingEntity> reader, ObjLongConsumer<LivingEntity> writer) {
        read = reader;
        write = writer;
    }

    public static int remaining(LivingEntity entity) {
        if (entity == null) {
            return 0;
        }

        return (int) Math.max(0L, Math.min(DURATION, read.applyAsLong(entity) - entity.level().getGameTime()));
    }

    public static boolean trigger(ServerPlayer player) {
        if (remaining(player) > 0) {
            return false;
        }

        write.accept(player, player.level().getGameTime() + DURATION);
        return true;
    }
}
