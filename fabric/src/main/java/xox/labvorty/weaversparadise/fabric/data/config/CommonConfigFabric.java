package xox.labvorty.weaversparadise.fabric.data.config;

import xox.labvorty.vortylib.data.config.fabric.ModConfigSpec;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;

public final class CommonConfigFabric {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Boolean> ITEM_SPECIAL_ABILITIES = BUILDER
            .comment("Whether items have special abilities when enchanted")
            .define("itemAbilities", true);

    public static final ModConfigSpec.ConfigValue<Double> ARMOR_LOOTBOX_CHANCE = BUILDER
            .comment("Chance for an armor lootbox to spawn in chest loot")
            .defineInRange("armorLootboxChance", 0.05, 0.0, 1.0);

    public static final ModConfigSpec.ConfigValue<Double> PLUSHIE_CHANCE = BUILDER
            .comment("Chance for a plushie to spawn in chest loot")
            .defineInRange("plushieChance", 0.05, 0.0, 1.0);

    public static final ModConfigSpec.ConfigValue<Boolean> GIVE_GUIDEBOOK_ON_FIRST_JOIN = BUILDER
            .comment("Whether players receive the Weavers Manual when joining a world for the first time")
            .define("giveGuidebookOnFirstJoin", true);

    public static final ModConfigSpec SPEC = BUILDER.build("weaversparadise", "weaversparadise-common.toml");

    public static void register() {
        WeaversConfig.itemAbilities = ITEM_SPECIAL_ABILITIES::get;
        WeaversConfig.armorLootboxChance = ARMOR_LOOTBOX_CHANCE::get;
        WeaversConfig.plushieChance = PLUSHIE_CHANCE::get;
        WeaversConfig.giveGuidebookOnFirstJoin = GIVE_GUIDEBOOK_ON_FIRST_JOIN::get;
    }
}
