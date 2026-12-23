package xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.ClientHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticPreview;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.AdditionalCosplayMeshCache;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.api.client.model.transformer.HumanoidModelBaker;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.layer.WearableItemLayer;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

import java.util.Optional;

@Mixin(WearableItemLayer.class)
public class WearableItemLayerMixin {
    @ModifyExpressionValue(
            method = "getArmorModel",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/DefaultedRegistry;getKey(Ljava/lang/Object;)Lnet/minecraft/resources/ResourceLocation;",
                    ordinal = 0
            )
    )
    private ResourceLocation weaversparadise$useSeparateCosplayMeshCache(
            ResourceLocation armorItemKey,
            HumanoidArmorLayer<?, ?, ?> armorLayer,
            HumanoidModel<?> defaultArmorModel,
            Model armorModel,
            LivingEntity livingEntity,
            @Local(argsOnly = true) EquipmentSlot slot
    ) {
        ModelReplacer main = CosmeticRegistry.resolve(weaversparadise$selectedCosmetic(livingEntity), slot, false);
        if (main == null) {
            return armorItemKey;
        }

        ResourceLocation cosplayItemKey = main.modelId();
        return ResourceLocation.fromNamespaceAndPath(
                cosplayItemKey.getNamespace(),
                "epicfight_cosplay/" + cosplayItemKey.getPath() + "/" + slot.getName()
        );
    }

    @ModifyExpressionValue(
            method = "getArmorModel",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/packs/resources/ResourceManager;getResource(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;"
            )
    )
    private Optional<Skill.Resource> weaversparadise$skipEpicFightArmorOverrideForCosplay(
            Optional<Skill.Resource> epicFightArmorModel,
            @Local(argsOnly = true) LivingEntity livingEntity,
            @Local(argsOnly = true) EquipmentSlot slot
    ) {
        return CosmeticRegistry.resolve(weaversparadise$selectedCosmetic(livingEntity), slot, false) != null
                ? Optional.empty() : epicFightArmorModel;
    }

    @Redirect(
            method = "getArmorModel",
            at = @At(
                    value = "INVOKE",
                    target = "Lyesman/epicfight/api/client/model/transformer/HumanoidModelBaker;bakeArmor(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ArmorItem;Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/client/model/HumanoidModel;Lnet/minecraft/client/model/Model;Lnet/minecraft/client/model/HumanoidModel;Lyesman/epicfight/client/mesh/HumanoidMesh;)Lyesman/epicfight/api/client/model/SkinnedMesh;",
                    remap = false
            ),
            remap = false
    )
    private SkinnedMesh weaversparadise$bakeCosplayWithoutArmorTransformers(
            LivingEntity livingEntity,
            ItemStack itemStack,
            ArmorItem armorItem,
            EquipmentSlot slot,
            HumanoidModel<?> entityArmorModel,
            Model selectedArmorModel,
            HumanoidModel<?> defaultArmorModel,
            HumanoidMesh humanoidMesh
    ) {
        if (CosmeticRegistry.resolve(weaversparadise$selectedCosmetic(livingEntity), slot, false) != null
                && selectedArmorModel instanceof HumanoidModel<?> cosplayModel) {
            return HumanoidModelBaker.VANILLA_TRANSFORMER.transformArmorModel(cosplayModel);
        }

        return HumanoidModelBaker.bakeArmor(
                livingEntity, itemStack, armorItem, slot, entityArmorModel,
                selectedArmorModel, defaultArmorModel, humanoidMesh);
    }

    @Redirect(
            method = "renderLayer(Lyesman/epicfight/world/capabilities/entitypatch/LivingEntityPatch;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I[Lyesman/epicfight/api/utils/math/OpenMatrix4f;FFFF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/neoforged/neoforge/client/ClientHooks;getArmorModel(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/client/model/HumanoidModel;)Lnet/minecraft/client/model/Model;"
            ),
            remap = false
    )
    private Model weaversparadise$useCosplayModel(
            LivingEntity livingEntity,
            ItemStack itemStack,
            EquipmentSlot slot,
            HumanoidModel<?> defaultModel,
            LivingEntityPatch<?> entityPatch,
            LivingEntity target,
            HumanoidArmorLayer<?, ?, ?> armorLayer,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            OpenMatrix4f[] poseMatrices,
            float f1,
            float f2,
            float f3,
            float f4
    ) {
        ModelReplacer main = CosmeticRegistry.resolve(weaversparadise$selectedCosmetic(livingEntity), slot, false);
        if (main == null) {
            return ClientHooks.getArmorModel(livingEntity, itemStack, slot, defaultModel);
        }

        HumanoidModel<?> cosplayModel = main.modelForSlot(slot, livingEntity, defaultModel);
        ClientHooks.copyModelProperties(defaultModel, cosplayModel);
        return cosplayModel;
    }

    @WrapOperation(
            method = "renderLayer(Lyesman/epicfight/world/capabilities/entitypatch/LivingEntityPatch;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I[Lyesman/epicfight/api/utils/math/OpenMatrix4f;FFFF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lyesman/epicfight/client/renderer/patched/layer/WearableItemLayer;renderArmor(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILyesman/epicfight/api/client/model/SkinnedMesh;Lyesman/epicfight/api/model/Armature;FFFLnet/minecraft/resources/ResourceLocation;[Lyesman/epicfight/api/utils/math/OpenMatrix4f;)V"
            ),
            remap = false
    )
    private void weaversparadise$renderCosplayAdditionalMesh(
            WearableItemLayer<?, ?, ?, ?> wearableItemLayer,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            SkinnedMesh armorMesh,
            Armature armature,
            float red,
            float green,
            float blue,
            ResourceLocation texture,
            OpenMatrix4f[] poseMatrices,
            Operation<Void> original,
            LivingEntityPatch<?> entityPatch,
            LivingEntity livingEntity,
            HumanoidArmorLayer<?, ?, ?> armorLayer,
            PoseStack layerPoseStack,
            MultiBufferSource layerBuffer,
            int layerPackedLight,
            OpenMatrix4f[] layerPoseMatrices,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            @Local(index = 30) int materialLayerIndex,
            @Local(index = 15) EquipmentSlot slot,
            @Local(index = 17) ItemStack itemStack,
            @Local(index = 19) ArmorItem armorItem,
            @Local(index = 21) HumanoidModel<?> defaultModel
    ) {
        ItemStack cosmetic = weaversparadise$selectedCosmetic(livingEntity);
        ModelReplacer main = CosmeticRegistry.resolve(cosmetic, slot, false);
        if (main == null) {
            original.call(wearableItemLayer, poseStack, buffer, packedLight, armorMesh, armature,
                    red, green, blue, texture, poseMatrices);
        } else if (materialLayerIndex == 0) {
            ItemStack part = CosmeticRegistry.renderingStack(cosmetic, slot, false);
            var passes = main.renderPasses(slot, false, part, itemStack, livingEntity,
                    packedLight, OverlayTexture.NO_OVERLAY);
            for (ModelReplacer.RenderPass pass : passes) {
                weaversparadise$drawPass(armorMesh, pass, poseStack, buffer, armature, poseMatrices);
            }
        }

        if (materialLayerIndex != 0) return;

        ModelReplacer extra = CosmeticRegistry.resolve(cosmetic, slot, true);
        if (extra == null) return;

        HumanoidModel<?> additionalModel = extra.additionalModelForSlot(slot, livingEntity, defaultModel);
        if (additionalModel == null) return;

        SkinnedMesh additionalMesh = AdditionalCosplayMeshCache.getOrBake(extra.modelId(), slot, additionalModel);
        ItemStack part = CosmeticRegistry.renderingStack(cosmetic, slot, true);
        for (ModelReplacer.RenderPass pass : extra.renderPasses(slot, true, part, itemStack, livingEntity,
                packedLight, OverlayTexture.NO_OVERLAY)) {
            weaversparadise$drawPass(additionalMesh, pass, poseStack, buffer, armature, poseMatrices);
        }
    }

    @Unique
    private void weaversparadise$drawPass(SkinnedMesh mesh, ModelReplacer.RenderPass pass,
                                          PoseStack poseStack, MultiBufferSource buffer,
                                          Armature armature, OpenMatrix4f[] poseMatrices) {
        ModelReplacer.RenderingData data = pass.data();
        int color = data.color();
        float red = ((color >>> 16) & 255) / 255.0F;
        float green = ((color >>> 8) & 255) / 255.0F;
        float blue = (color & 255) / 255.0F;
        float alpha = (color >>> 24) / 255.0F;
        mesh.draw(poseStack, buffer, pass.renderType(), Mesh.DrawingFunction.NEW_ENTITY,
                data.light(), red, green, blue, alpha, data.overlay(), armature, poseMatrices);
    }

    @Unique
    private ItemStack weaversparadise$selectedCosmetic(LivingEntity entity) {
        ItemStack preview = CosmeticPreview.get(entity);
        if (preview != null) return preview;

        var match = VortyLibCurioUtilities.findFirstCurioOfType(entity, ModelReplacer.class);
        return match == null || !match.enabled() ? ItemStack.EMPTY : match.stack();
    }
}
