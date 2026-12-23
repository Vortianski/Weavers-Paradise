
package xox.labvorty.weaversparadise.neo_mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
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
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticPreview;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.registries.ModelCache;
import xox.labvorty.weaversparadise.items.armor.CustomCosmeticItem;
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
        ItemStack cosmeticStack = weaversparadise$selectedCosmetic(livingEntity);
        if (!(cosmeticStack.getItem() instanceof ModelReplacer)) {
            return;
        }

        weaversparadise$renderReplacedPiece(cosmeticStack, poseStack, multiBufferSource, livingEntity, EquipmentSlot.CHEST, packedLight);
        weaversparadise$renderReplacedPiece(cosmeticStack, poseStack, multiBufferSource, livingEntity, EquipmentSlot.LEGS, packedLight);
        weaversparadise$renderReplacedPiece(cosmeticStack, poseStack, multiBufferSource, livingEntity, EquipmentSlot.FEET, packedLight);
        weaversparadise$renderReplacedPiece(cosmeticStack, poseStack, multiBufferSource, livingEntity, EquipmentSlot.HEAD, packedLight);

        if (!(cosmeticStack.getItem() instanceof CustomCosmeticItem)) {
            ci.cancel();
        }
    }

    @Inject(method = "renderArmorPiece", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$skipReplacedMain(
            PoseStack poseStack, MultiBufferSource buffers, T livingEntity,
            EquipmentSlot slot, int light, A model, CallbackInfo ci
    ) {
        ItemStack stack = weaversparadise$selectedCosmetic(livingEntity);
        if (stack.getItem() instanceof CustomCosmeticItem
                && CosmeticRegistry.resolve(stack, slot, false) != null) {
            ci.cancel();
        }
    }

    @Unique
    private ItemStack weaversparadise$selectedCosmetic(T livingEntity) {
        ItemStack preview = CosmeticPreview.get(livingEntity);
        if (preview != null) return preview;

        var match = VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class);
        return match == null || !match.enabled() ? ItemStack.EMPTY : match.stack();
    }

    @SuppressWarnings("unchecked")
    @Unique
    private void weaversparadise$renderReplacedPiece(
            ItemStack cosmeticStack,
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

        ModelReplacer main = CosmeticRegistry.resolve(cosmeticStack, equipmentSlot, false);
        ModelReplacer additional = CosmeticRegistry.resolve(cosmeticStack, equipmentSlot, true);

        if (main != null) {
            HumanoidModel<?> model = ModelCache.model(
                    main.modelId(), equipmentSlot,
                    () -> main.modelForSlot(equipmentSlot, livingEntity, parentModel)
            );
            weaversparadise$copyAllProperties(parentModel, model);

            ItemStack part = CosmeticRegistry.renderingStack(cosmeticStack, equipmentSlot, false);
            var passes = main.renderPasses(equipmentSlot, false, part, itemStack,
                    livingEntity, packedLight, OverlayTexture.NO_OVERLAY);
            for (ModelReplacer.RenderPass pass : passes) {
                weaversparadise$renderModel(multiBufferSource, pass.renderType(), poseStack, (A) model, pass.data());
            }

            if (!passes.isEmpty() && (itemStack.hasFoil() || part.hasFoil())) {
                weaversparadise$renderGlint(multiBufferSource, poseStack, (A) model, passes.getFirst().data());
            }
        }

        if (additional != null) {
            HumanoidModel<?> model = ModelCache.additionalModel(
                    additional.modelId(), equipmentSlot,
                    () -> additional.additionalModelForSlot(equipmentSlot, livingEntity, parentModel)
            );
            weaversparadise$copyAllProperties(parentModel, model);

            ItemStack part = CosmeticRegistry.renderingStack(cosmeticStack, equipmentSlot, true);
            var passes = additional.renderPasses(equipmentSlot, true, part, itemStack,
                    livingEntity, packedLight, OverlayTexture.NO_OVERLAY);
            for (ModelReplacer.RenderPass pass : passes) {
                weaversparadise$renderModel(multiBufferSource, pass.renderType(), poseStack, (A) model, pass.data());
            }

            if (!passes.isEmpty() && (itemStack.hasFoil() || part.hasFoil())) {
                weaversparadise$renderGlint(multiBufferSource, poseStack, (A) model, passes.getFirst().data());
            }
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
