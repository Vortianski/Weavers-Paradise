package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.entities.HangingFlagEntity;

public class WeaversParadiseEntities {
    public static final EntityType<HangingFlagEntity> FLAG_ENTITY = register(
            "hanging_flag_entity",
            EntityType.Builder.<HangingFlagEntity>of(
                            HangingFlagEntity::new,
                            MobCategory.MISC
                    )
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(10)
                    .updateInterval(Integer.MAX_VALUE)
                    .noSummon()
    );

    public static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                builder.build(name)
        );
    }

    public static void register() {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseEntities.FLAG_ENTITY = () -> FLAG_ENTITY;
    }
}
