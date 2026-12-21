package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.LivingEntity;

public record ModelData(LivingEntity livingEntity, HumanoidModel<?> parentModel) {}