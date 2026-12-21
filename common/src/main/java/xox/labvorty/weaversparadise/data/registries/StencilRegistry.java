package xox.labvorty.weaversparadise.data.registries;

import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class StencilRegistry {
    private static final Map<String, Set<Item>> registry = new HashMap<>();

    public static void register(
            String string,
            Item item
    ) {
        registry.computeIfAbsent(string, key -> new HashSet<>()).add(item);
    }

    public static Item getStencil(String string) {
        return registry.getOrDefault(string, Set.of()).stream().findFirst().orElse(null);
    }

    public static boolean accepts(String stencil, Item item) {
        return "default".equals(stencil) || registry.getOrDefault(stencil, Set.of()).contains(item);
    }

}
