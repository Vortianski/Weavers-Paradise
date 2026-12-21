package xox.labvorty.weaversparadise.data.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StencilRegistry {
    private static final Map<String, Set<Item>> registry = new HashMap<>();

    public static void register(String stencil, Item item) {
        registry.computeIfAbsent(stencil, key -> new HashSet<>()).add(item);
    }

    public static Item getStencil(String stencil) {
        return registry.getOrDefault(stencil, Set.of())
                .stream()
                .findFirst()
                .orElse(null);
    }

    public static boolean accepts(String stencil, Item item) {
        return "default".equals(stencil)
                || registry.getOrDefault(stencil, Set.of()).contains(item);
    }

    public static List<Item> getApplicableItems(String stencil) {
        if ("default".equals(stencil)) {
            return BuiltInRegistries.ITEM.stream()
                    .filter(item ->
                            item.components().has(
                                    WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get()
                            ) || item.components().has(
                                    WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get()
                            )
                    )
                    .sorted(Comparator.comparing(Item::getDescriptionId))
                    .toList();
        }

        return registry.getOrDefault(stencil, Set.of())
                .stream()
                .sorted(Comparator.comparing(Item::getDescriptionId))
                .toList();
    }
}