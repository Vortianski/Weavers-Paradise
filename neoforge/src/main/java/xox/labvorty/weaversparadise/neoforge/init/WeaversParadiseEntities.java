package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.entities.HangingFlagEntity;

public class WeaversParadiseEntities {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<EntityType<?>, EntityType<HangingFlagEntity>> FLAG_ENTITY = ENTITIES.register(
            "hanging_flag_entity",
            () -> EntityType.Builder.<HangingFlagEntity>of(
                    HangingFlagEntity::new,
                    MobCategory.MISC
            )
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(10)
                    .updateInterval(Integer.MAX_VALUE)
                    .noSummon()
                    .build("hanging_flag_entity")
    );

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
        xox.labvorty.weaversparadise.cinit.WeaversParadiseEntities.FLAG_ENTITY = FLAG_ENTITY::get;
    }
}
