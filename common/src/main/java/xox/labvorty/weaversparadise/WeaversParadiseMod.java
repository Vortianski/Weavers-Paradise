package xox.labvorty.weaversparadise;

import xox.labvorty.weaversparadise.compat.WeaversParadiseCommonCompatibilities;

public final class WeaversParadiseMod {
    public static final String MOD_ID = "weaversparadise";
    private static WeaversParadisePlatform platform;

    public static void init(WeaversParadisePlatform p) {
        platform = p;
        if (platform.isModLoaded("guided") && !platform.isServer()) {
            WeaversParadiseCommonCompatibilities.registerGuided();
        }
    }
}
