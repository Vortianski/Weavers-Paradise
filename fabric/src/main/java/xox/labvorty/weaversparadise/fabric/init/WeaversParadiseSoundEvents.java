package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class WeaversParadiseSoundEvents {
    public static void register() {
        Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.BELL_ID,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.BELL
        );
        Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.HURT_OLD_ID,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.HURT_OLD
        );
        Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_SMALL_OLD_ID,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_SMALL_OLD
        );
        Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_BIG_OLD_ID,
                xox.labvorty.weaversparadise.cinit.WeaversParadiseSoundEvents.FALL_BIG_OLD
        );
    }
}
