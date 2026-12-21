package xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.EpicFightClothingRenderer;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.renderer.patched.layer.WearableItemLayer;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

@Mixin(value = WearableItemLayer.class, remap = false)
public abstract class WearableClothingLayerMixin {
    // At HEAD rather than on a renderArmor invocation: clothes must render even
    // when the player has no vanilla armor. Leave the existing cosplay mixin intact.
    @Inject(
            method = "renderLayer(Lyesman/epicfight/world/capabilities/entitypatch/LivingEntityPatch;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I[Lyesman/epicfight/api/utils/math/OpenMatrix4f;FFFF)V",
            at = @At("HEAD")
    )
    private void weaversparadise$renderClothing(
            LivingEntityPatch<?> patch, LivingEntity entity, HumanoidArmorLayer<?, ?, ?> armorLayer,
            PoseStack pose, MultiBufferSource buffers, int packedLight, OpenMatrix4f[] matrices,
            float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, CallbackInfo ci
    ) {
        EpicFightClothingRenderer.render(entity, pose, buffers, packedLight, patch.getArmature(), matrices);
    }
}
