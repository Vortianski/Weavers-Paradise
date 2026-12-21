package xox.labvorty.weaversparadise.cinit;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public final class WeaversParadiseSoundEvents {
    public static final ResourceLocation BELL_ID = ResourceLocation.fromNamespaceAndPath("weaversparadise", "bell");
    public static final SoundEvent BELL = SoundEvent.createVariableRangeEvent(BELL_ID);

    public static final ResourceLocation HURT_OLD_ID = ResourceLocation.fromNamespaceAndPath("weaversparadise", "weaversparadise.hurt_old");
    public static final ResourceLocation FALL_SMALL_OLD_ID = ResourceLocation.fromNamespaceAndPath("weaversparadise", "weaversparadise.fall_small_old");
    public static final ResourceLocation FALL_BIG_OLD_ID = ResourceLocation.fromNamespaceAndPath("weaversparadise", "weaversparadise.fall_big_old");

    public static final SoundEvent HURT_OLD = SoundEvent.createVariableRangeEvent(HURT_OLD_ID);
    public static final SoundEvent FALL_SMALL_OLD = SoundEvent.createVariableRangeEvent(FALL_SMALL_OLD_ID);
    public static final SoundEvent FALL_BIG_OLD = SoundEvent.createVariableRangeEvent(FALL_BIG_OLD_ID);

}
