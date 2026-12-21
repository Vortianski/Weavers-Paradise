/**
 * Adapted from Weavers Paradise: Punchy Compat by Alastorkin.
 */
package xox.labvorty.weaversparadise.fabric_mixin.compat.punchy;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import punchy.client.render.PunchyArmRenderer;
import punchy.config.PunchyConfig;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.utilities.TrinketUtilities;

@Mixin(value = PunchyArmRenderer.class, remap = false)
public abstract class PunchyArmRendererMixin {
    @Shadow
    private static void copyMatrixToSleeve(ModelPart arm, ModelPart sleeve) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    private static void applyArmMeshOffsets(PoseStack poseStack, boolean leftArm) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    private static void applyFreezeShake(PoseStack poseStack, AbstractClientPlayer player, float partialTicks) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @WrapMethod(method = "renderArmArmor")
    private static void weaversparadise$renderCosplayArmor(
            PlayerModel<?> playerModel,
            AbstractClientPlayer player,
            HumanoidArm arm,
            PoseStack poseStack,
            MultiBufferSource buffers,
            int combinedLight,
            boolean slim,
            float partialTicks,
            Operation<Void> original
    ) {
        if (!PunchyConfig.renderArmorArmsFP()) {
            original.call(playerModel, player, arm, poseStack, buffers, combinedLight, slim, partialTicks);
            return;
        }

        boolean left = arm == HumanoidArm.LEFT;
        ModelPart playerArm = left ? playerModel.leftArm : playerModel.rightArm;
        ItemStack armor = player.getItemBySlot(EquipmentSlot.CHEST);
        var match = TrinketUtilities.findFirstCurioMatch(player, ModelReplacer.class);
        boolean replaceArmor = (match != null)
                && (WeaversConfig.fullArmor.getAsBoolean()
                || armor.getItem() instanceof ArmorItem item && item.getEquipmentSlot() == EquipmentSlot.CHEST);

        HumanoidModel<?> cosplayModel = replaceArmor ? match.value().bodyModel(player, playerModel) : null;
        boolean replaced = cosplayModel != null && (left ? cosplayModel.leftArm : cosplayModel.rightArm) != null;

        if (!replaced) {
            original.call(playerModel, player, arm, poseStack, buffers, combinedLight, slim, partialTicks);
            return;
        }

        poseStack.pushPose();
        try {
            // Use the very same offset and shake as Punchy's own armor arms.
            if (slim) poseStack.translate((left ? 1.0F : -1.0F) * 0.5F / 16.0F, 0.0F, 0.0F);
            applyArmMeshOffsets(poseStack, left);
            applyFreezeShake(poseStack, player, partialTicks);

            if (replaced) {
                ModelReplacer replacer = match.value();
                ResourceLocation texture = replacer.textureForSlot(EquipmentSlot.CHEST);
                var data = replacer.renderingDataForSlot(EquipmentSlot.CHEST, armor, combinedLight, OverlayTexture.NO_OVERLAY);
                weaversparadise$renderCosplayArm(cosplayModel, playerArm, left, poseStack, buffers,
                        replacer.renderTypeForSlot(EquipmentSlot.CHEST, texture), data);
                if (replacer.shouldRenderAdditionalSlot(EquipmentSlot.CHEST)) {
                    HumanoidModel<?> additional = replacer.additionalModelForSlot(EquipmentSlot.CHEST, player, playerModel);
                    if (additional != null) {
                        var additionalTexture = replacer.additionalTextureForSlot(EquipmentSlot.CHEST);
                        var additionalData = replacer.additionalRenderingDataForSlot(EquipmentSlot.CHEST, armor, combinedLight, OverlayTexture.NO_OVERLAY);
                        weaversparadise$renderCosplayArm(additional, playerArm, left, poseStack, buffers,
                                replacer.additionalRenderTypeForSlot(EquipmentSlot.CHEST, additionalTexture), additionalData);
                    }
                }
            }

        } finally {
            poseStack.popPose();
        }
    }

    @Unique
    private static void weaversparadise$renderCosplayArm(
            HumanoidModel<?> model,
            ModelPart playerArm,
            boolean left,
            PoseStack poseStack,
            MultiBufferSource buffers,
            RenderType renderType,
            ModelReplacer.RenderingData data
    ) {
        if (renderType == null) {
            return;
        }
        ModelPart arm = left ? model.leftArm : model.rightArm;
        if (arm == null) {
            return;
        }

        boolean visible = arm.visible;
        arm.copyFrom(playerArm);
        copyMatrixToSleeve(playerArm, arm);
        arm.visible = true;
        try {
            arm.render(poseStack, buffers.getBuffer(renderType), data.light(), data.overlay(), data.color());
        } finally {
            arm.visible = visible;
        }
    }
}
