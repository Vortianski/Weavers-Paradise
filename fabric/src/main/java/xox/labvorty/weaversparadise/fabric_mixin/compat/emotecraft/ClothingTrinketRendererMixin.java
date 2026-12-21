// Credits: Break this bone! by makar_flexer (legacy layer bend cancellation).
package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.trinkets.api.SlotReference;
import dev.kosmx.playerAnim.core.util.Pair;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;
import xox.labvorty.weaversparadise.renderers.trinkets.ClothingTrinketRenderer;

@Mixin(value = ClothingTrinketRenderer.class, remap = false)
public abstract class ClothingTrinketRendererMixin {
    @WrapMethod(method = "render")
    private void weaversparadise$undoParentBend(ItemStack stack, SlotReference slotReference,
                                                   EntityModel<? extends LivingEntity> parentModel, PoseStack poseStack,
                                                   MultiBufferSource buffers, int light, LivingEntity entity,
                                                   float limbSwing, float limbSwingAmount, float partialTick,
                                                   float ageInTicks, float netHeadYaw, float headPitch, Operation<Void> original) {
        Pair<Float, Float> bend = BendContext.lowerClothingBend(stack, entity);
        if (bend == null) {
            original.call(stack, slotReference, parentModel, poseStack, buffers, light, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            return;
        }

        poseStack.pushPose();
        try {
            BendContext.undoBend(poseStack, bend);
            original.call(stack, slotReference, parentModel, poseStack, buffers, light, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
        } finally {
            poseStack.popPose();
        }
    }
}
