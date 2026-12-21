
package xox.labvorty.weaversparadise.data.registries;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public final class ModelCache {
    private static final Map<Key, HumanoidModel<?>> MODELS = new HashMap<>();
    private static final Map<List<String>, Set<Item>> ITEM_SETS = new HashMap<>();

    private record Key(ResourceLocation modelId, EquipmentSlot slot, boolean additional) {
    }

    public static HumanoidModel<?> model(
            ResourceLocation modelId,
            EquipmentSlot slot,
            Supplier<HumanoidModel<?>> build
    ) {
        return getModel(new Key(modelId, slot, false), build);
    }

    public static HumanoidModel<?> additionalModel(
            ResourceLocation modelId,
            EquipmentSlot slot,
            Supplier<HumanoidModel<?>> build
    ) {
        return getModel(new Key(modelId, slot, true), build);
    }

    private static HumanoidModel<?> getModel(
            Key key,
            Supplier<HumanoidModel<?>> build
    ) {
        return MODELS.computeIfAbsent(key, ignored -> build.get());
    }

    public static boolean containsItem(List<? extends String> ids, Item item) {
        List<String> key = List.copyOf(ids);

        return ITEM_SETS.computeIfAbsent(key, ModelCache::resolve).contains(item);
    }

    private static Set<Item> resolve(List<String> ids) {
        Set<Item> items = new HashSet<>();

        for (String id : ids) {
            ResourceLocation location = ResourceLocation.tryParse(id);

            if (location != null && BuiltInRegistries.ITEM.containsKey(location)) {
                items.add(BuiltInRegistries.ITEM.get(location));
            }
        }

        return items;
    }

    public static void clear() {
        MODELS.clear();
        ITEM_SETS.clear();
    }
}
