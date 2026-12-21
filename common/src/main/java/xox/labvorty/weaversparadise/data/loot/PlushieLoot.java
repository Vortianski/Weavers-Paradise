package xox.labvorty.weaversparadise.data.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public final class PlushieLoot {

    public static final ResourceKey<LootTable> TABLE = ResourceKey.create(
            Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath("weaversparadise", "gameplay/plushies")
    );

    public static boolean isChest(ResourceLocation id) {
        return id != null && id.getPath().startsWith("chests/");
    }
}
