package xox.labvorty.weaversparadise.neoforge.compat.epic_fight;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.api.client.model.transformer.HumanoidModelBaker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AdditionalCosplayMeshCache {
    private static final Map<Key, SkinnedMesh> MESHES = new ConcurrentHashMap<>();

    public static SkinnedMesh getOrBake(ResourceLocation modelId, EquipmentSlot slot, HumanoidModel<?> model) {
        return MESHES.computeIfAbsent(new Key(modelId, slot), ignored ->
                HumanoidModelBaker.VANILLA_TRANSFORMER.transformArmorModel(model));
    }

    private record Key(ResourceLocation item, EquipmentSlot slot) {
    }
}