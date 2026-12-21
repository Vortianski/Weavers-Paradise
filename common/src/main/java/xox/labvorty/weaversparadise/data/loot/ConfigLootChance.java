package xox.labvorty.weaversparadise.data.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;

public record ConfigLootChance(String kind) implements LootItemCondition {
    public static final MapCodec<ConfigLootChance> CODEC = Codec.STRING.fieldOf("kind")
            .xmap(ConfigLootChance::new, ConfigLootChance::kind);
    public static final LootItemConditionType TYPE = new LootItemConditionType(CODEC);

    @Override
    public LootItemConditionType getType() {
        return TYPE;
    }

    @Override
    public boolean test(LootContext context) {
        double chance = switch (kind) {
            case "plushie" -> WeaversConfig.plushieChance.getAsDouble();
            case "armor_lootbox" -> WeaversConfig.armorLootboxChance.getAsDouble();
            default -> 0.0;
        };
        return context.getRandom().nextDouble() < chance;
    }
}
