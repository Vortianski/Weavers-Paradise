//Credits Break this bone! by makar_flexer
package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.data.model.HandWarmersModel;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;

@Mixin(value = HandWarmersModel.class, remap = false)
public class HandWarmersModelMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void btb$initBends(ModelPart root, CallbackInfo ci) {
        HandWarmersModel<?> self = (HandWarmersModel<?>) (Object) this;
        BendContext.initArm(self.RightArm);
        BendContext.initArm(self.LeftArm);
    }

}
