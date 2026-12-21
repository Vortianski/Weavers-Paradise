// Credits: Break this bone! by makar_flexer (legacy render context).
package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @WrapMethod(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V")
    private void weaversparadise$withAnimationContext(LivingEntity entity, float yaw, float partialTicks,
                                                     PoseStack poseStack, MultiBufferSource buffers,
                                                     int light, Operation<Void> original) {
        LivingEntity previous = BendContext.enter(entity);
        boolean previousArms = BendContext.enterArmRendering(false, entity);
        try {
            original.call(entity, yaw, partialTicks, poseStack, buffers, light);
        } finally {
            BendContext.exitArmRendering(previousArms);
            BendContext.exit(previous);
        }
    }
}
