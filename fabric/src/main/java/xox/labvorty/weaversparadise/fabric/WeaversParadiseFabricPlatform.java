package xox.labvorty.weaversparadise.fabric;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import xox.labvorty.weaversparadise.WeaversParadisePlatform;

public class WeaversParadiseFabricPlatform implements WeaversParadisePlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isServer() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
    }
}
