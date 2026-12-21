//Credits Break this bone! by makar_flexer
package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;

@Mixin(value = UpperWearModel.class, remap = false)
public class UpperWearModelMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void btb$initBends(ModelPart root, CallbackInfo ci) {
        UpperWearModel<?> self = (UpperWearModel<?>) (Object) this;
        BendContext.initBend(self.Body, Direction.DOWN);
        BendContext.initArm(self.RightArm);
        BendContext.initArm(self.LeftArm);
    }

}
