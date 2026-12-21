package xox.labvorty.weaversparadise.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import xox.labvorty.weaversparadise.WeaversParadisePlatform;

public class WeaversParadiseNeoForgePlatform implements WeaversParadisePlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isServer() {
        return FMLEnvironment.dist == Dist.DEDICATED_SERVER;
    }
}
