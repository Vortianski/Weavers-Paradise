package xox.labvorty.weaversparadise.neo_mixin.compat.create;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.AllPartialModels;
import net.createmod.catnip.render.CachedBuffers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.block.PlushieBlock;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.neoforge.compat.create.StockKeeperCompat;
import xox.labvorty.weaversparadise.renderers.ber.PlushieBlockEntityRenderer;

@Mixin(PlushieBlockEntityRenderer.class)
public abstract class PlushieBlockEntityRendererMixin {
    @Inject(method = "render(Lxox/labvorty/weaversparadise/block/entities/PlushieBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At("TAIL"))
    private void weaversparadise$renderStockHat(PlushieBlockEntity blockEntity, float partialTick,
                                               PoseStack poseStack, MultiBufferSource buffer,
                                               int packedLight, int packedOverlay, CallbackInfo ci) {
        if (StockKeeperCompat.findTicker(blockEntity.getLevel(), blockEntity.getBlockPos()) == null) {
            return;
        }

        int rotation = blockEntity.getBlockState().getValue(PlushieBlock.ROTATION);
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(-rotation * 360.0F / 16.0F));
        poseStack.translate(0.0, 0.3, -0.3);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(10.0F));
        poseStack.scale(0.55F, 0.55F, 0.55F);

        CachedBuffers.partial(AllPartialModels.LOGISTICS_HAT, blockEntity.getBlockState())
                .light(packedLight)
                .renderInto(poseStack, buffer.getBuffer(RenderType.cutoutMipped()));

        poseStack.popPose();
    }
}
