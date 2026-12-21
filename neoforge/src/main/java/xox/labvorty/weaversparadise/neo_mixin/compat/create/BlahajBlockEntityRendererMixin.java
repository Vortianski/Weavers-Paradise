package xox.labvorty.weaversparadise.neo_mixin.compat.create;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.AllPartialModels;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.neoforge.compat.create.StockKeeperCompat;
import xox.labvorty.weaversparadise.renderers.ber.BlahajBER;

@Mixin(BlahajBER.class)
public class BlahajBlockEntityRendererMixin {
    @Inject(
            method = "render(Lxox/labvorty/weaversparadise/block/entities/BlahajBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", target = "Lxox/labvorty/weaversparadise/renderers/model/BlahajModelRenderer;render(Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;Lxox/labvorty/weaversparadise/data/model/BlahajModel;Lnet/minecraft/world/item/ItemStack;Lxox/labvorty/weaversparadise/renderers/utilities/RenderingData;ILnet/minecraft/world/entity/LivingEntity;)V")
    )
    private void weaversparadise$renderStockHat(
            BlahajBlockEntity blockEntity,
            float partialTicks,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int packedLight,
            int j,
            CallbackInfo ci
    ) {
        if (blockEntity.getLevel() != null && StockKeeperCompat.findTicker(blockEntity.getLevel(), blockEntity.getBlockPos()) != null) {

            poseStack.pushPose();

            poseStack.translate(0.0, 0.3, -0.25);

            poseStack.mulPose(Axis.YP.rotationDegrees(180));

            poseStack.scale(0.65f, 0.65f, 0.65f);

            SuperByteBuffer hatBuffer = CachedBuffers.partial(
                    AllPartialModels.LOGISTICS_HAT,
                    blockEntity.getBlockState()
            );

            hatBuffer
                    .light(packedLight)
                    .renderInto(
                            poseStack,
                            multiBufferSource.getBuffer(RenderType.cutoutMipped())
                    );

            poseStack.popPose();
        }
    }

}
