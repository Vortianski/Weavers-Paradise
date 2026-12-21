// Credits: Break this bone! by makar_flexer (legacy layer bend cancellation).
package xox.labvorty.weaversparadise.neo_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kosmx.playerAnim.core.util.Pair;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import top.theillusivec4.curios.api.SlotContext;
import xox.labvorty.weaversparadise.neoforge.compat.emotecraft.BendContext;
import xox.labvorty.weaversparadise.renderers.curio.ClothingCurioRenderer;

@Mixin(value = ClothingCurioRenderer.class, remap = false)
public abstract class ClothingCurioRendererMixin {
    @WrapMethod(method = "render")
    private void weaversparadise$undoParentBend(ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                                                   RenderLayerParent<?, ?> parent, MultiBufferSource buffers,
                                                   int light, float limbSwing, float limbSwingAmount, float partialTick,
                                                   float ageInTicks, float netHeadYaw, float headPitch, Operation<Void> original) {
        Pair<Float, Float> bend = BendContext.lowerClothingBend(stack, slotContext.entity());
        if (bend == null) {
            original.call(stack, slotContext, poseStack, parent, buffers, light, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            return;
        }

        poseStack.pushPose();
        try {
            BendContext.undoBend(poseStack, bend);
            original.call(stack, slotContext, poseStack, parent, buffers, light, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
        } finally {
            poseStack.popPose();
        }
    }
}
