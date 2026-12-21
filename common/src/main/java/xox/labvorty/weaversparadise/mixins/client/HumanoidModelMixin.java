package xox.labvorty.weaversparadise.mixins.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.items.misc.Plushie;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Inject(method = "poseRightArm", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/model/AnimationUtils;animateCrossbowHold(Lnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/model/geom/ModelPart;Z)V",
            shift = At.Shift.AFTER))
    private void weaversparadise$poseRightArm(LivingEntity entity, CallbackInfo ci) {
        var stack = entity.getMainArm() == HumanoidArm.RIGHT ? entity.getMainHandItem() : entity.getOffhandItem();
        if (!entity.isUsingItem() && stack.getItem() instanceof Plushie) weaversparadise$cuddle();
    }

    @Inject(method = "poseLeftArm", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/model/AnimationUtils;animateCrossbowHold(Lnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/model/geom/ModelPart;Z)V",
            shift = At.Shift.AFTER))
    private void weaversparadise$poseLeftArm(LivingEntity entity, CallbackInfo ci) {
        var stack = entity.getMainArm() == HumanoidArm.LEFT ? entity.getMainHandItem() : entity.getOffhandItem();
        if (!entity.isUsingItem() && stack.getItem() instanceof Plushie) weaversparadise$cuddle();
    }

    @Unique
    private void weaversparadise$cuddle() {
        rightArm.xRot = -0.95F;
        rightArm.yRot = (float) (-Math.PI / 8);
        leftArm.xRot = -0.90F;
        leftArm.yRot = (float) (Math.PI / 8);
    }
}
