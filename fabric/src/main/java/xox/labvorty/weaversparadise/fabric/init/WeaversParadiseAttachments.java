package xox.labvorty.weaversparadise.fabric.init;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.data.listeners.SculkPulse;

@SuppressWarnings({"UnstableApiUsage", "deprecation"})
public final class WeaversParadiseAttachments {
    public static final AttachmentType<Long> SCULK_PULSE = AttachmentRegistry.<Long>builder()
            .initializer(() -> 0L)
            .syncWith(ByteBufCodecs.VAR_LONG, AttachmentSyncPredicate.all())
            .buildAndRegister(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "sculk_pulse"));

    public static void register() {
        SculkPulse.register(
                entity -> entity.getAttachedOrElse(SCULK_PULSE, 0L),
                (entity, value) -> entity.setAttached(SCULK_PULSE, value)
        );
    }
}
