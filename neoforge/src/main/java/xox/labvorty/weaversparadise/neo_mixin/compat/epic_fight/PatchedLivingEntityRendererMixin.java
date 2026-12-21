package xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.EpicFightClothingRenderer;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.renderer.patched.entity.PatchedLivingEntityRenderer;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@Mixin(value = PatchedLivingEntityRenderer.class, remap = false)
public abstract class PatchedLivingEntityRendererMixin {
    @WrapMethod(method = "renderLayer(Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;Lyesman/epicfight/world/capabilities/entitypatch/LivingEntityPatch;Lnet/minecraft/world/entity/LivingEntity;[Lyesman/epicfight/api/utils/math/OpenMatrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;IF)V")
    private void weaversparadise$renderAnimatedClothing(
            LivingEntityRenderer<?, ?> renderer, LivingEntityPatch<?> patch, LivingEntity entity,
            OpenMatrix4f[] matrices, MultiBufferSource buffers, PoseStack pose, int light,
            float partialTick, Operation<Void> original
    ) {
        EpicFightClothingRenderer.renderLayers(entity, pose, buffers, light, patch.getArmature(), matrices,
                () -> original.call(renderer, patch, entity, matrices, buffers, pose, light, partialTick));
    }
}
