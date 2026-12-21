package xox.labvorty.weaversparadise.mixins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.mixin_helpers.PlayerModelAccessor;
import xox.labvorty.weaversparadise.renderers.utilities.CapeRendering;

@Mixin(CapeLayer.class)
public abstract class CapeLayerMixin {

    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V",
            at = @At("HEAD"), cancellable = true)
    private void weaversparadise$renderCape(PoseStack pose, MultiBufferSource buffers, int packedLight,
                                          AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                                          float partialTick, float ageInTicks, float netHeadYaw, float headPitch,
                                          CallbackInfo ci) {
        if (player.isInvisible() || !player.isModelPartShown(PlayerModelPart.CAPE)
                || player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) return;

        ItemStack cape = CapeRendering.findCape(player);
        if (cape.isEmpty()) {
            return;
        }

        PlayerModel<?> model = ((CapeLayer) (Object) this).getParentModel();

        double dx = Mth.lerp((double) partialTick, player.xCloakO, player.xCloak)
                - Mth.lerp((double) partialTick, player.xo, player.getX());
        double dy = Mth.lerp((double) partialTick, player.yCloakO, player.yCloak)
                - Mth.lerp((double) partialTick, player.yo, player.getY());
        double dz = Mth.lerp((double) partialTick, player.zCloakO, player.zCloak)
                - Mth.lerp((double) partialTick, player.zo, player.getZ());

        float yaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
        double sin = Mth.sin(yaw * Mth.DEG_TO_RAD);
        double cos = -Mth.cos(yaw * Mth.DEG_TO_RAD);
        float vertical = Mth.clamp((float) dy * 10.0f, -6.0f, 32.0f);
        float forward = Mth.clamp((float) (dx * sin + dz * cos) * 100.0f, 0.0f, 150.0f);
        float sideways = Mth.clamp((float) (dx * cos - dz * sin) * 100.0f, -20.0f, 20.0f);
        float bob = Mth.lerp(partialTick, player.oBob, player.bob);
        vertical += Mth.sin(Mth.lerp(partialTick, player.walkDistO, player.walkDist) * 6.0f) * 32.0f * bob;
        if (player.isCrouching()) vertical += 25.0f;

        pose.pushPose();
        double capeOffset = 0.125;
        if (player.isModelPartShown(PlayerModelPart.JACKET)
                && WeaversConfig.skinLayers.getAsBoolean()) {
            capeOffset += 1.0 / 64.0;
        }
        pose.translate(0.0, 0.0, capeOffset);
        pose.mulPose(Axis.XP.rotationDegrees(6.0f + forward / 2.0f + vertical));
        pose.mulPose(Axis.ZP.rotationDegrees(sideways / 2.0f));
        pose.mulPose(Axis.YP.rotationDegrees(180.0f - sideways / 2.0f));

        boolean rendered = CapeRendering.render(cape, player, pose, buffers, packedLight, cape.hasFoil(),
                ((PlayerModelAccessor) model).weaversparadise$getCloak()::render);
        pose.popPose();

        if (rendered) ci.cancel();
    }
}
