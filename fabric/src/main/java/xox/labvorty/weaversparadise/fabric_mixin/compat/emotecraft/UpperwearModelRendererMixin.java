package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;
import xox.labvorty.weaversparadise.renderers.model.UpperwearModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

@Mixin(value = UpperwearModelRenderer.class, remap = false)
public abstract class UpperwearModelRendererMixin {
    @WrapMethod(method = "render")
    private static void weaversparadise$renderAnimatedArms(MultiBufferSource buffers, PoseStack poseStack,
                                                          UpperWearModel<?> model, ItemStack stack,
                                                          RenderingData data, int light,
                                                          LivingEntity entity, Operation<Void> original) {
        boolean previous = BendContext.enterArmRendering(data.worn(), entity);
        try {
            original.call(buffers, poseStack, model, stack, data, light, entity);
        } finally {
            BendContext.exitArmRendering(previous);
        }
    }
}
