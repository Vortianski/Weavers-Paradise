package xox.labvorty.weaversparadise.data.clothcrafting;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.IdentityHashMap;
import java.util.Map;

public final class ClothcraftingModifiers {
    private static final Map<Item, ClothcraftingModifier> PROVIDERS = new IdentityHashMap<>();
    private static final ClothcraftingModifier NONE = new ClothcraftingModifier() {};

    public static synchronized void register(Item item, ClothcraftingModifier provider) {
        if (item == null || provider == null || PROVIDERS.putIfAbsent(item, provider) != null) throw new IllegalArgumentException("Invalid or duplicate clothcrafting modifier registration");
    }

    public static ClothcraftingModifier get(ItemStack stack) {
        return stack.isEmpty() ? NONE : PROVIDERS.getOrDefault(stack.getItem(), NONE);
    }

    public static boolean isModifier(ItemStack stack) {
        return !stack.isEmpty() && PROVIDERS.containsKey(stack.getItem());
    }
}
