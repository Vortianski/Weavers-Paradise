package xox.labvorty.weaversparadise.mixins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.ElytraModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.ElytraLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.renderers.utilities.CapeRendering;

@Mixin(ElytraLayer.class)
public abstract class ElytraLayerMixin<T extends LivingEntity, M extends EntityModel<T>> {

    @Shadow
    @Final
    private ElytraModel<T> elytraModel;

    @SuppressWarnings("unchecked")
    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("HEAD"), cancellable = true)
    private void weaversparadise$renderElytra(PoseStack pose, MultiBufferSource buffers, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        ItemStack elytra = entity.getItemBySlot(EquipmentSlot.CHEST);
        if (!elytra.is(Items.ELYTRA)) {
            return;
        }

        ItemStack cape = CapeRendering.findCape(entity);
        if (cape.isEmpty()) {
            return;
        }

        pose.pushPose();
        pose.translate(0.0, 0.0, 0.125);
        ((ElytraLayer<T, M>) (Object) this).getParentModel().copyPropertiesTo(elytraModel);
        elytraModel.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        boolean rendered = CapeRendering.render(cape, entity, pose, buffers, packedLight, elytra.hasFoil(), elytraModel::renderToBuffer);
        pose.popPose();

        if (rendered) ci.cancel();
    }
}
