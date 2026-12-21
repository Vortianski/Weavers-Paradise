package xox.labvorty.weaversparadise.compat.weaversparadise;

import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.WeaversParadiseMod;

import java.util.HashMap;
import java.util.Map;

public class MigrationHelper {
    private static final Map<ResourceLocation, ResourceLocation> alias = new HashMap<>();

    public static void addAlias(String oldItem, String newItem) {
        addAlias(
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, oldItem),
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, newItem)
        );
    }

    public static void addAlias(ResourceLocation oldId, ResourceLocation newId) {
        alias.put(oldId, newId);
    }

    public static Map<ResourceLocation, ResourceLocation> getAlias() {
        return alias;
    }

    static {
        // Upperwear
        addAlias("shirt_cotton", "cotton_shirt");
        addAlias("shirt_silk", "silk_shirt");
        addAlias("long_sleeve_cotton", "cotton_long_sleeve");
        addAlias("sweater_wool", "sweater");
        addAlias("t_shirt", "cotton_t_shirt");

        // Hand Warmers
        addAlias("hand_warmers_cotton", "cotton_hand_warmers");
        addAlias("hand_warmers_silk", "silk_hand_warmers");
        addAlias("hand_warmers_wool", "wool_hand_warmers");

        // Thigh Highs
        addAlias("thigh_highs_cotton", "cotton_thigh_highs");
        addAlias("thigh_highs_silk", "silk_thigh_highs");
        addAlias("thigh_highs_wool", "wool_thigh_highs");

        // Pants
        addAlias("pants_cotton", "cotton_pants");
        addAlias("pants_silk", "silk_pants");
        addAlias("pants_wool", "wool_pants");
        addAlias("pants_jeans", "denim_pants");

        // Skirts
        addAlias("skirt_cotton", "cotton_skirt");

        // Materials
        addAlias("jeans_cloth", "denim_cloth");
        addAlias("jeans_spool", "denim_spool");
        addAlias("jeans_pant_leg", "denim_pant_leg");

        // Instruments
        addAlias("needle_with_thread", "threaded_needle");

        // Food
        addAlias("kozinaki", "gozinaki");
    }
}
