package xox.labvorty.weaversparadise.mixins;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.data.listeners.SculkPlayerListener;

import java.util.function.BiConsumer;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Unique
    private DynamicGameEventListener<SculkPlayerListener> weaversparadise$sculkListener;

    @Unique
    private ServerLevel weaversparadise$listenerLevel;

    @Inject(method = "updateDynamicGameEventListener", at = @At("TAIL"))
    private void weaversparadise$updateSculkListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> consumer,
                                                    CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player)) {
            return;
        }

        ServerLevel level = player.serverLevel();

        if (weaversparadise$sculkListener == null || weaversparadise$listenerLevel != level) {
            if (weaversparadise$sculkListener != null) {
                weaversparadise$sculkListener.remove(weaversparadise$listenerLevel);
            }

            weaversparadise$sculkListener = new DynamicGameEventListener<>(new SculkPlayerListener(player));
            weaversparadise$listenerLevel = level;
        }

        consumer.accept(weaversparadise$sculkListener, level);
    }
}
