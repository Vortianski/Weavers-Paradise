package xox.labvorty.weaversparadise.fabric.init;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import xox.labvorty.weaversparadise.data.loot.ConfigLootChance;
import xox.labvorty.weaversparadise.data.loot.PlushieLoot;
import xox.labvorty.weaversparadise.data.loot.RandomizePlushieLootFunction;

public class WeaversParadiseLoot {
    public static void register() {
        Registry.register(
                BuiltInRegistries.LOOT_FUNCTION_TYPE,
                ResourceLocation.fromNamespaceAndPath("weaversparadise", "randomize_plushie"),
                RandomizePlushieLootFunction.TYPE
        );

        Registry.register(BuiltInRegistries.LOOT_CONDITION_TYPE,
                ResourceLocation.fromNamespaceAndPath("weaversparadise", "config_chance"),
                ConfigLootChance.TYPE);

        LootTableEvents.MODIFY.register((key, builder, source, registries) -> {
            if (!PlushieLoot.isChest(key.location())) {
                return;
            }

            builder.withPool(LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .add(NestedLootTable.lootTableReference(PlushieLoot.TABLE)));
        });
    }
}
