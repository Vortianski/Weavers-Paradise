package xox.labvorty.weaversparadise.mixins.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.data.config.CosmeticSkinLayers;
import xox.labvorty.weaversparadise.items.misc.Plushie;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {
    @WrapMethod(
            method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
    )
    private void weaversparadise$renderPlayer(
            AbstractClientPlayer player,
            float entityYaw,
            float partialTicks,
            PoseStack poseStack,
            MultiBufferSource buffers,
            int packedLight,
            Operation<Void> original
    ) {
        PlayerRenderer renderer = (PlayerRenderer) (Object) this;

        CosmeticSkinLayers.render(
                player,
                renderer.getModel(),
                () -> original.call(
                        player,
                        entityYaw,
                        partialTicks,
                        poseStack,
                        buffers,
                        packedLight
                )
        );
    }

    @WrapMethod(method = "renderHand")
    private void weaversparadise$renderHand(
            PoseStack poseStack,
            MultiBufferSource buffers,
            int packedLight,
            AbstractClientPlayer player,
            ModelPart arm,
            ModelPart sleeve,
            Operation<Void> original
    ) {
        PlayerRenderer renderer = (PlayerRenderer) (Object) this;

        CosmeticSkinLayers.render(
                player,
                renderer.getModel(),
                () -> original.call(
                        poseStack,
                        buffers,
                        packedLight,
                        player,
                        arm,
                        sleeve
                )
        );
    }

    @Inject(method = "getArmPose", at = @At("RETURN"), cancellable = true)
    private static void weaversparadise$cuddlePlushie(
            AbstractClientPlayer player,
            InteractionHand hand,
            CallbackInfoReturnable<HumanoidModel.ArmPose> cir
    ) {
        if (!player.isUsingItem()
                && player.getItemInHand(hand).getItem() instanceof Plushie) {
            cir.setReturnValue(HumanoidModel.ArmPose.CROSSBOW_HOLD);
        }
    }
}