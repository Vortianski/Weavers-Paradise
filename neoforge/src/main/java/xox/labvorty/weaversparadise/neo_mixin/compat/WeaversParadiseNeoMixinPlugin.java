package xox.labvorty.weaversparadise.neo_mixin.compat;

import net.neoforged.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class WeaversParadiseNeoMixinPlugin implements IMixinConfigPlugin {
    private static final String CREATE = "create";
    private static final String CREATE_MIXIN_PACKAGE = "xox.labvorty.weaversparadise.neo_mixin.compat.create.";
    private static final String WILDFIRES_FGM = "wildfire_gender";
    private static final String WILDFIRES_FGM_PACKAGE = "xox.labvorty.weaversparadise.neo_mixin.compat.wildfire_female_gender.";
    private static final String PUNCHY = "punchy";
    private static final String PUNCHY_PACKAGE = "xox.labvorty.weaversparadise.neo_mixin.compat.punchy.";
    private static final String EMOTECRAFT = "playeranimator";
    private static final String EMOTECRAFT_PACKAGE = "xox.labvorty.weaversparadise.neo_mixin.compat.emotecraft.";

    private static final String EPIC_FIGHT = "epicfight";
    private static final String EPIC_FIGHT_PACKAGE = "xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight.";

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.startsWith(CREATE_MIXIN_PACKAGE)) {
            return isModLoaded(CREATE);
        }

        if (mixinClassName.startsWith(WILDFIRES_FGM_PACKAGE)) {
            return isModLoaded(WILDFIRES_FGM);
        }

        if (mixinClassName.startsWith(PUNCHY_PACKAGE)) {
            return isModLoaded(PUNCHY);
        }

        if (mixinClassName.startsWith(EMOTECRAFT_PACKAGE)) {
            return isModLoaded(EMOTECRAFT);
        }

        if (mixinClassName.startsWith(EPIC_FIGHT_PACKAGE)) {
            return isModLoaded(EPIC_FIGHT);
        }

        return true;
    }

    private static boolean isModLoaded(String modId) {
        return LoadingModList.get().getModFileById(modId) != null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
