package xox.labvorty.weaversparadise.mixins.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import xox.labvorty.weaversparadise.mixin_helpers.KeyMappingAccessor;

@Mixin(KeyMapping.class)
public class KeyMappingMixin implements KeyMappingAccessor {
    @Shadow
    private InputConstants.Key key;

    @Override
    public int weaversparadise$getKey() {
        return key.getValue();
    }
}
