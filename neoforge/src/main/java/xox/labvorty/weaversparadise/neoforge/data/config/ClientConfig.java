package xox.labvorty.weaversparadise.neoforge.data.config;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.ModConfigSpec;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;

import java.util.List;
import java.util.Map;

public final class ClientConfig {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Boolean> GUIDED_WARNING = BUILDER.define("guidedWarning", true);
    public static final ModConfigSpec.ConfigValue<Boolean> VERSION_WARNING = BUILDER.define("versionWarning", true);
    public static final ModConfigSpec.ConfigValue<Boolean> FULL_ARMOR = BUILDER.define("fullArmor", false);
    public static final ModConfigSpec.ConfigValue<Boolean> SKIN_LAYERS_COMPATIBILITY = BUILDER.define("skinLayersCompatibility", true);

    public static final ModConfigSpec.ConfigValue<List<? extends String>> THIGH_HIGHS_RESTRICTOR = BUILDER
            .comment("Items that prevent thigh highs rendering")
            .defineListAllowEmpty("thighHighsRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> HAND_WARMERS_RESTRICTOR = BUILDER
            .comment("Items that prevent hand warmers rendering")
            .defineListAllowEmpty("handWarmersRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> PANTS_RESTRICTOR = BUILDER
            .comment("Items that prevent pants rendering")
            .defineListAllowEmpty("pantsRestrictors", List.of(), () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> SHIRT_RESTRICTOR = BUILDER
            .comment("Items that prevent upperwear rendering")
            .defineListAllowEmpty("shirtRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> CHOKER_RESTRICTOR = BUILDER
            .comment("Items that prevent choker rendering")
            .defineListAllowEmpty("chokerRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> HAT_RESTRICTOR = BUILDER
            .comment("Items that prevent hats rendering")
            .defineListAllowEmpty("hatsRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> SKIRT_RESTRICTOR = BUILDER
            .comment("Items that prevent skirts rendering")
            .defineListAllowEmpty("skirtsRestrictors", WeaversConfig.COSPLAY_IDS, () -> "", ClientConfig::validId);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validId(Object value) {
        return value instanceof String id && ResourceLocation.tryParse(id) != null;
    }

    public static boolean containsItem(List<? extends String> list, Item item) {
        return list.contains(BuiltInRegistries.ITEM.getKey(item).toString());
    }

    public static void register() {
        WeaversConfig.fullArmor = FULL_ARMOR::get;
        WeaversConfig.skinLayers = () -> SKIN_LAYERS_COMPATIBILITY.get() && ModList.get().isLoaded("skinlayers3d");
        WeaversConfig.restrictors = Map.of(
                "thigh_highs", THIGH_HIGHS_RESTRICTOR::get,
                "hand_warmers", HAND_WARMERS_RESTRICTOR::get,
                "pants", PANTS_RESTRICTOR::get,
                "upperwear", SHIRT_RESTRICTOR::get,
                "choker", CHOKER_RESTRICTOR::get,
                "hat", HAT_RESTRICTOR::get,
                "skirt", SKIRT_RESTRICTOR::get
        );
        WeaversConfig.guidedWarning = GUIDED_WARNING::get;
    }
}
