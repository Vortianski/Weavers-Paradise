package xox.labvorty.weaversparadise.neoforge.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import xox.labvorty.weaversparadise.data.loot.ConfigLootChance;
import xox.labvorty.weaversparadise.data.loot.RandomizePlushieLootFunction;
import xox.labvorty.weaversparadise.neoforge.data.loot.PlushieLootModifier;

public class WeaversParadiseLoot {

    private static final DeferredRegister<LootItemFunctionType<?>> FUNCTIONS =
            DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, "weaversparadise");

    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, "weaversparadise");

    private static final DeferredRegister<LootItemConditionType> CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, "weaversparadise");

    static {
        CONDITIONS.register("config_chance", () -> ConfigLootChance.TYPE);
        FUNCTIONS.register("randomize_plushie", () -> RandomizePlushieLootFunction.TYPE);
        MODIFIERS.register("plushie_loot_modifier", () -> PlushieLootModifier.CODEC);
    }

    public static void register(IEventBus modEventBus) {
        CONDITIONS.register(modEventBus);
        FUNCTIONS.register(modEventBus);
        MODIFIERS.register(modEventBus);
    }
}
