package xox.labvorty.weaversparadise.data.registries.initializers;

import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.WeaversUtilities;

public class BuiltInTextures {
    private static final String DEFAULT = "default";
    private static final String COTTON = "cotton";
    private static final String SILK = "silk";
    private static final String WOOL = "wool";
    private static final String DENIM = "denim";

    public static void register() {
        registerDefaultTexture("shirt", COTTON);
        registerDefaultTexture("shirt_open", "shirt/open", COTTON);
        registerDefaultTexture("shirt", SILK);
        registerDefaultTexture("shirt_open", "shirt/open", SILK);
        for (String stencil : WeaversUtilities.shirtStencils()) {
            registerTexture("shirt", COTTON, stencil, true);
            registerTexture("shirt_open", "shirt/open", COTTON, stencil, true);
            registerTexture("shirt", SILK, stencil, true);
            registerTexture("shirt_open", "shirt/open", SILK, stencil, true);
        }

        registerDefaultTexture("thigh_highs", COTTON);
        registerDefaultTexture("thigh_highs", SILK);
        registerDefaultTexture("thigh_highs", WOOL);
        for (String stencil : WeaversUtilities.thighHighsStencils()) {
            registerTexture("thigh_highs", COTTON, stencil, true);
            registerTexture("thigh_highs", SILK, stencil, true);
            registerTexture("thigh_highs", WOOL, stencil, true);
        }

        registerDefaultTexture("hand_warmers", COTTON);
        registerDefaultTexture("hand_warmers", SILK);
        registerDefaultTexture("hand_warmers", WOOL);
        for (String stencil : WeaversUtilities.handWarmersStencils()) {
            registerTexture("hand_warmers", COTTON, stencil, true);
            registerTexture("hand_warmers", SILK, stencil, true);
            registerTexture("hand_warmers", WOOL, stencil, true);
        }

        registerDefaultTexture("crop_top_long_sleeved", COTTON);
        registerDefaultTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", COTTON);
        registerDefaultTexture("crop_top_long_sleeved", SILK);
        registerDefaultTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", SILK);
        registerDefaultTexture("crop_top_long_sleeved", WOOL);
        registerDefaultTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", WOOL);
        for (String stencil : WeaversUtilities.cropTopLongSleevedStencils()) {
            registerTexture("crop_top_long_sleeved", COTTON, stencil, true);
            registerTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", COTTON, stencil, true);
            registerTexture("crop_top_long_sleeved", SILK, stencil, true);
            registerTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", SILK, stencil, true);
            registerTexture("crop_top_long_sleeved", WOOL, stencil, true);
            registerTexture("crop_top_long_sleeved_sag", "crop_top_long_sleeved/sag", WOOL, stencil, true);
        }

        registerDefaultTexture("crop_top_short_sleeved", COTTON);
        registerDefaultTexture("crop_top_short_sleeved", SILK);
        registerDefaultTexture("crop_top_short_sleeved", WOOL);
        for (String stencil : WeaversUtilities.cropTopShortSleevedStencils()) {
            registerTexture("crop_top_short_sleeved", COTTON, stencil, true);
            registerTexture("crop_top_short_sleeved", SILK, stencil, true);
            registerTexture("crop_top_short_sleeved", WOOL, stencil, true);
        }

        registerDefaultTexture("cold_shoulder_top", COTTON);
        registerDefaultTexture("cold_shoulder_top", SILK);
        registerDefaultTexture("cold_shoulder_top", WOOL);
        for (String stencil : WeaversUtilities.coldShoulderTopStencils()) {
            registerTexture("cold_shoulder_top", COTTON, stencil, true);
            registerTexture("cold_shoulder_top", SILK, stencil, true);
            registerTexture("cold_shoulder_top", WOOL, stencil, true);
        }

        registerDefaultTexture("poncho", COTTON);
        for (String stencil : WeaversUtilities.ponchoStencils()) {
            registerTexture("poncho", COTTON, stencil, true);
        }

        registerDefaultTexture("hoodie", COTTON);
        registerDefaultTexture("hoodie_sag", "hoodie/sag", COTTON);
        registerDefaultTexture("hoodie", WOOL);
        registerDefaultTexture("hoodie_sag", "hoodie/sag", WOOL);
        for (String stencil : WeaversUtilities.hoodieStencils()) {
            registerTexture("hoodie", COTTON, stencil, true);
            registerTexture("hoodie_sag", "hoodie/sag", COTTON, stencil, true);
            registerTexture("hoodie", WOOL, stencil, true);
            registerTexture("hoodie_sag", "hoodie/sag", WOOL, stencil, true);
        }

        registerDefaultTexture("cape", COTTON);
        registerDefaultTexture("cape", SILK);
        registerDefaultTexture("cape", WOOL);
        registerDefaultTexture("cape", DENIM);
        for (String stencil : WeaversUtilities.capeStencils()) {
            registerTexture("cape", COTTON, stencil, true);
            registerTexture("cape", SILK, stencil, true);
            registerTexture("cape", WOOL, stencil, true);
            registerTexture("cape", DENIM, stencil, true);
        }

        registerDefaultTexture("choker", "primary");
        registerDefaultTexture("choker", "secondary");
        for (String stencil : WeaversUtilities.chokerStencils()) {
            registerTexture("choker", "primary", stencil, true);
            registerTexture("choker", "secondary", stencil, true);
        }

        registerDefaultTexture("ushanka", "primary");
        registerDefaultTexture("ushanka", "secondary");
        for (String stencil : WeaversUtilities.ushankaStencils()) {
            registerTexture("ushanka", "primary", stencil, true);
            registerTexture("ushanka", "secondary", stencil, true);
        }

        registerDefaultTexture("cap", DENIM);
        for (String stencil : WeaversUtilities.capStencils()) {
            registerTexture("cap", DENIM, stencil, true);
        }

        registerDefaultTexture("pompon_hat", COTTON);
        for (String stencil : WeaversUtilities.pomponHatStencils()) {
            registerTexture("pompon_hat", COTTON, stencil, true);
        }

        registerDefaultTexture("pants", COTTON);
        registerDefaultTexture("pants", SILK);
        registerDefaultTexture("pants", WOOL);
        registerDefaultTexture("pants", DENIM);
        for (String stencil : WeaversUtilities.pantsStencilsT()) {
            registerTexture("pants", COTTON, stencil, true);
            registerTexture("pants", SILK, stencil, true);
            registerTexture("pants", WOOL, stencil, true);
            registerTexture("pants", DENIM, stencil, true);
        }
        registerAdditional();

        registerDefaultTexture("shorts", COTTON);
        registerDefaultTexture("shorts", SILK);
        registerDefaultTexture("shorts", WOOL);
        registerDefaultTexture("shorts", DENIM);
        for (String stencil : WeaversUtilities.shortsStencils()) {
            registerTexture("shorts", COTTON, stencil, true);
            registerTexture("shorts", SILK, stencil, true);
            registerTexture("shorts", WOOL, stencil, true);
            registerTexture("shorts", DENIM, stencil, true);
        }

        registerDefaultTexture("t_shirt", COTTON);
        registerDefaultTexture("t_shirt", WOOL);
        for (String stencil : WeaversUtilities.tShirtStencils()) {
            registerTexture("t_shirt", COTTON, stencil, true);
            registerTexture("t_shirt", WOOL, stencil, true);
        }

        registerDefaultTexture("top", SILK);
        registerDefaultTexture("top", WOOL);
        for (String stencil : WeaversUtilities.topsStencils()) {
            registerTexture("top", SILK, stencil, true);
            registerTexture("top", WOOL, stencil, true);
        }

        registerDefaultTexture("pullover", COTTON);
        registerDefaultTexture("pullover", WOOL);
        for (String stencil : WeaversUtilities.pulloverStencils()) {
            registerTexture("pullover", COTTON, stencil, true);
            registerTexture("pullover", WOOL, stencil, true);
        }

        registerDefaultTexture("overalls", COTTON);
        for (String stencil : WeaversUtilities.overallsStencils()) {
            registerTexture("overalls", COTTON, stencil, true);
        }

        registerDefaultTexture("cotton_skirt", "primary");
        registerDefaultTexture("cotton_skirt", "secondary");

        registerDefaultTexture("blahaj", "primary");
        registerDefaultTexture("blahaj", "secondary");
    }

    private static void registerDefaultTexture(
            String type,
            String material
    ) {
        TextureRegistry.registerTexture(
                type,
                DEFAULT,
                material,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + type + "/" + material + ".png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + type + "/" + material + ".png"
                ),
                false
        );
    }

    private static void registerDefaultTexture(
            String type,
            String path,
            String material
    ) {
        TextureRegistry.registerTexture(
                type,
                DEFAULT,
                material,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + path + "/" + material + ".png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + path + "/" + material + ".png"
                ),
                false
        );
    }

    private static void registerTexture(
            String type,
            String path,
            String material,
            String stencil,
            boolean renderType
    ) {
        TextureRegistry.registerTexture(
                type,
                stencil,
                material,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + path + "/" + material + "_" + stencil + "_1.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + path + "/" + material + "_" + stencil + "_2.png"
                ),
                renderType
        );
    }

    private static void registerTexture(
            String type,
            String material,
            String stencil,
            boolean renderType
    ) {
        TextureRegistry.registerTexture(
                type,
                stencil,
                material,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + type + "/" + material + "_" + stencil + "_1.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/" + type + "/" + material + "_" + stencil + "_2.png"
                ),
                renderType
        );
    }

    private static void registerAdditional() {
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.STARS,
                COTTON,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/cotton_stars.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/stars.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.STARS,
                SILK,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/silk_stars.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/stars.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.STARS,
                WOOL,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/wool_stars.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/stars.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.STARS,
                DENIM,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/denim_stars.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/stars.png"
                ),
                true
        );

        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.DIRT,
                COTTON,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/cotton_dirt.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/dirt.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.DIRT,
                SILK,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/silk_dirt.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/dirt.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.DIRT,
                WOOL,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/wool_dirt.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/dirt.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.DIRT,
                DENIM,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/denim_dirt.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/dirt.png"
                ),
                true
        );

        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.FLOWERS,
                COTTON,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/cotton_flowers.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/flowers.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.FLOWERS,
                SILK,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/silk_flowers.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/flowers.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.FLOWERS,
                WOOL,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/wool_flowers.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/flowers.png"
                ),
                true
        );
        TextureRegistry.registerTexture(
                "pants",
                WeaversUtilities.FLOWERS,
                DENIM,
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/denim_flowers.png"
                ),
                ResourceLocation.fromNamespaceAndPath(
                        WeaversParadiseMod.MOD_ID,
                        "textures/clothing/variants/pants/flowers.png"
                ),
                true
        );
    }
}
