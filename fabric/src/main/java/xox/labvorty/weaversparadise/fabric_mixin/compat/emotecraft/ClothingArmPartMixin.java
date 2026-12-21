package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kosmx.playerAnim.core.util.Pair;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;

@Mixin(ModelPart.class)
public abstract class ClothingArmPartMixin {
    @WrapMethod(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V")
    private void weaversparadise$followBodyBend(PoseStack poseStack, VertexConsumer consumer,
                                               int light, int overlay, int color, Operation<Void> original) {
        Pair<Float, Float> bend = BendContext.armBodyBend((ModelPart) (Object) this);
        if (bend == null) {
            original.call(poseStack, consumer, light, overlay, color);
            return;
        }

        poseStack.pushPose();
        try {
            BendContext.applyBend(poseStack, bend);
            original.call(poseStack, consumer, light, overlay, color);
        } finally {
            poseStack.popPose();
        }
    }
}
