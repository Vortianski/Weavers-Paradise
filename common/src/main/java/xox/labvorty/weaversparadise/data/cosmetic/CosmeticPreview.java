package xox.labvorty.weaversparadise.data.cosmetic;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CosmeticPreview {
    private static final ThreadLocal<Preview> CURRENT = new ThreadLocal<>();

    public static ItemStack get(LivingEntity entity) {
        Preview preview = CURRENT.get();
        return preview != null && preview.entity() == entity ? preview.stack() : null;
    }

    public static void render(LivingEntity entity, ItemStack stack, Runnable renderer) {
        Preview previous = CURRENT.get();
        CURRENT.set(new Preview(entity, stack));
        try {
            renderer.run();
        } finally {
            if (previous == null) CURRENT.remove();
            else CURRENT.set(previous);
        }
    }

    private record Preview(LivingEntity entity, ItemStack stack) {}
}
