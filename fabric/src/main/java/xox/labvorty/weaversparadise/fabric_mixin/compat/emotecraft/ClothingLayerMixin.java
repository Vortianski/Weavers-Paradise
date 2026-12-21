// Credits: Break this bone! by makar_flexer.
package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import dev.kosmx.playerAnim.impl.IUpperPartHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.renderers.layer.HandWarmersRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.PantsRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.SkirtRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.ThighHighsRenderLayer;
import xox.labvorty.weaversparadise.renderers.layer.UpperwearRenderLayer;

@Mixin(value = {
        UpperwearRenderLayer.class,
        PantsRenderLayer.class,
        ThighHighsRenderLayer.class,
        HandWarmersRenderLayer.class,
        SkirtRenderLayer.class
}, remap = false)
public abstract class ClothingLayerMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void weaversparadise$markLowerLayer(CallbackInfo ci) {
        if ((Object) this instanceof IUpperPartHelper helper) {
            helper.setUpperPart(false);
        }
    }
}
