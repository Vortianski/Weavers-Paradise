
package xox.labvorty.weaversparadise.neo_mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.data.registries.ModelCache;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.neoforge.data.config.ClientConfig;

@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerMixin<T extends LivingEntity, M extends HumanoidModel<T>, A extends HumanoidModel<T>> {
    @Inject(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("HEAD"),
            cancellable = true
    )
    public void weaversparadise$replaceRenderer(
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int packedLight,
            T livingEntity,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        VortyLibCurioUtilities.CurioMatch<ModelReplacer> match =
                VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class);

        if (match == null || !match.enabled()) {
            return;
        }

        ModelReplacer replacer = match.value();

        weaversparadise$renderReplacedPiece(replacer, poseStack, multiBufferSource, livingEntity, EquipmentSlot.CHEST, packedLight);
        weaversparadise$renderReplacedPiece(replacer, poseStack, multiBufferSource, livingEntity, EquipmentSlot.LEGS, packedLight);
        weaversparadise$renderReplacedPiece(replacer, poseStack, multiBufferSource, livingEntity, EquipmentSlot.FEET, packedLight);
        weaversparadise$renderReplacedPiece(replacer, poseStack, multiBufferSource, livingEntity, EquipmentSlot.HEAD, packedLight);

        ci.cancel();
    }

    @SuppressWarnings("unchecked")
    @Unique
    private void weaversparadise$renderReplacedPiece(
            ModelReplacer modelReplacer,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            T livingEntity,
            EquipmentSlot equipmentSlot,
            int packedLight
    ) {
        ItemStack itemStack = livingEntity.getItemBySlot(equipmentSlot);

        if (!((itemStack.getItem() instanceof ArmorItem armorItem && armorItem.getEquipmentSlot() == equipmentSlot) || ClientConfig.FULL_ARMOR.get())) {
            return;
        }

        HumanoidModel<?> parentModel = ((HumanoidArmorLayer<T, M, A>) (Object) this).getParentModel();

        HumanoidModel<?> model = ModelCache.model(
                modelReplacer.modelId(),
                equipmentSlot,
                () -> modelReplacer.modelForSlot(equipmentSlot, livingEntity, parentModel)
        );

        weaversparadise$copyAllProperties(parentModel, model);

        ResourceLocation texture = modelReplacer.textureForSlot(equipmentSlot);
        RenderType renderType = modelReplacer.renderTypeForSlot(equipmentSlot, texture);

        ModelReplacer.RenderingData renderingData =
                modelReplacer.renderingDataForSlot(
                        equipmentSlot,
                        itemStack,
                        packedLight,
                        OverlayTexture.NO_OVERLAY
                );

        weaversparadise$renderModel(
                multiBufferSource,
                renderType,
                poseStack,
                (A) model,
                renderingData
        );

        boolean renderAdditional = modelReplacer.shouldRenderAdditionalSlot(equipmentSlot);

        if (renderAdditional) {
            HumanoidModel<?> additionalModel = ModelCache.model(
                    modelReplacer.modelId(),
                    equipmentSlot,
                    () -> modelReplacer.modelForSlot(equipmentSlot, livingEntity, parentModel)
            );

            weaversparadise$copyAllProperties(parentModel, additionalModel);

            ResourceLocation additionalTexture =
                    modelReplacer.additionalTextureForSlot(equipmentSlot);

            RenderType additionalRenderType =
                    modelReplacer.additionalRenderTypeForSlot(equipmentSlot, additionalTexture);

            ModelReplacer.RenderingData additionalRenderingData =
                    modelReplacer.additionalRenderingDataForSlot(
                            equipmentSlot,
                            itemStack,
                            packedLight,
                            OverlayTexture.NO_OVERLAY
                    );

            weaversparadise$renderModel(
                    multiBufferSource,
                    additionalRenderType,
                    poseStack,
                    (A) additionalModel,
                    additionalRenderingData
            );

            if (!itemStack.isEmpty() && itemStack.isEnchanted()) {
                weaversparadise$renderGlint(
                        multiBufferSource,
                        poseStack,
                        (A) additionalModel,
                        additionalRenderingData
                );
            }
        }

        if (!itemStack.isEmpty() && itemStack.isEnchanted()) {
            weaversparadise$renderGlint(
                    multiBufferSource,
                    poseStack,
                    (A) model,
                    renderingData
            );
        }
    }

    @Unique
    private void weaversparadise$renderModel(
            MultiBufferSource multiBufferSource,
            RenderType renderType,
            PoseStack poseStack,
            A model,
            ModelReplacer.RenderingData renderingData
    ) {
        VertexConsumer vertexConsumer = multiBufferSource.getBuffer(renderType);

        model.renderToBuffer(
                poseStack,
                vertexConsumer,
                renderingData.light(),
                renderingData.overlay(),
                renderingData.color()
        );
    }

    @Unique
    private void weaversparadise$renderGlint(
            MultiBufferSource multiBufferSource,
            PoseStack poseStack,
            A model,
            ModelReplacer.RenderingData renderingData
    ) {
        model.renderToBuffer(
                poseStack,
                multiBufferSource.getBuffer(RenderType.armorEntityGlint()),
                renderingData.light(),
                OverlayTexture.NO_OVERLAY
        );
    }

    @Unique
    private void weaversparadise$copyAllProperties(
            HumanoidModel<?> parentModel,
            HumanoidModel<?> childModel
    ) {
        childModel.leftArmPose = parentModel.leftArmPose;
        childModel.rightArmPose = parentModel.rightArmPose;
        childModel.crouching = parentModel.crouching;
        childModel.riding = parentModel.riding;
        childModel.young = parentModel.young;

        childModel.head.copyFrom(parentModel.head);
        childModel.hat.copyFrom(parentModel.hat);
        childModel.body.copyFrom(parentModel.body);
        childModel.rightArm.copyFrom(parentModel.rightArm);
        childModel.leftArm.copyFrom(parentModel.leftArm);
        childModel.rightLeg.copyFrom(parentModel.rightLeg);
        childModel.leftLeg.copyFrom(parentModel.leftLeg);
    }
}
