package xox.labvorty.weaversparadise.neoforge.init;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.data.listeners.SculkPulse;

public final class WeaversParadiseAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(
            NeoForgeRegistries.Keys.ATTACHMENT_TYPES, WeaversParadiseMod.MOD_ID
    );

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Long>> SCULK_PULSE =
            ATTACHMENTS.register("sculk_pulse", () -> AttachmentType.builder(() -> 0L)
                    .sync(ByteBufCodecs.VAR_LONG)
                    .build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> FIRST_JOIN =
            ATTACHMENTS.register(
                    "first_join",
                    () -> AttachmentType.builder(() -> true)
                            .serialize(Codec.BOOL)
                            .copyOnDeath()
                            .build()
            );

    public static void register(IEventBus modEventBus) {
        ATTACHMENTS.register(modEventBus);

        SculkPulse.register(
                entity -> entity.hasData(SCULK_PULSE.get()) ? entity.getData(SCULK_PULSE.get()) : 0L,
                (entity, value) -> entity.setData(SCULK_PULSE.get(), value)
        );
    }
}
