package xox.labvorty.weaversparadise.fabric_mixin.compat.emotecraft;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.fabric.compat.emotecraft.BendContext;
import xox.labvorty.weaversparadise.items.clothing.misc.LeatherGlovesItem;
import xox.labvorty.weaversparadise.renderers.model.WornClothingRenderer;

@Mixin(value = WornClothingRenderer.class, remap = false)
public abstract class WornClothingRendererMixin {
    // Leather gloves use the hand warmers' arms but bypass HandWarmersModelRenderer.
    @WrapMethod(method = "render")
    private void weaversparadise$renderGloveArms(ItemStack stack, EntityModel<?> parentModel,
                                                PoseStack poseStack, MultiBufferSource buffers,
                                                int light, LivingEntity entity, Operation<Void> original) {
        boolean previous = BendContext.enterArmRendering(stack.getItem() instanceof LeatherGlovesItem, entity);
        try {
            original.call(stack, parentModel, poseStack, buffers, light, entity);
        } finally {
            BendContext.exitArmRendering(previous);
        }
    }
}
