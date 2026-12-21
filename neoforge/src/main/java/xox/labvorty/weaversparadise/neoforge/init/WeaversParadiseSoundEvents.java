package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class WeaversParadiseSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, "weaversparadise");

    static {
        SOUND_EVENTS.register(
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.BELL_ID.getPath(),
                () -> xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.BELL
        );
        SOUND_EVENTS.register(
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.HURT_OLD_ID.getPath(),
                () -> xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.HURT_OLD
        );
        SOUND_EVENTS.register(
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_SMALL_OLD_ID.getPath(),
                () -> xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_SMALL_OLD
        );
        SOUND_EVENTS.register(
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_BIG_OLD_ID.getPath(),
                () -> xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_BIG_OLD
        );
    }

    public static void register(IEventBus modEventBus) {
        SOUND_EVENTS.register(modEventBus);
    }
}
