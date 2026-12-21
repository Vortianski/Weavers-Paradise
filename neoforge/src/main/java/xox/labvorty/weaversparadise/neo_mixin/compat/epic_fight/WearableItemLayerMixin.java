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
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.ClientHooks;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.AdditionalCosplayMeshCache;
import yesman.epicfight.api.client.event.types.render.AnimatedArmorTextureEvent;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.api.client.model.transformer.HumanoidModelBaker;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.ColorUtil;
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
        VortyLibCurioUtilities.CurioMatch<ModelReplacer> match = VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class);
        if (match == null) {
            return armorItemKey;
        }

        ResourceLocation cosplayItemKey = BuiltInRegistries.ITEM.getKey(match.stack().getItem());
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
            @Local(argsOnly = true) LivingEntity livingEntity
    ) {
        return VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class) != null ? Optional.empty() : epicFightArmorModel;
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
        if (VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class) != null && selectedArmorModel instanceof HumanoidModel<?> cosplayModel) {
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
                    target = "Lyesman/epicfight/api/client/event/types/render/AnimatedArmorTextureEvent;getResultLocation()Lnet/minecraft/resources/ResourceLocation;"
            ),
            remap = false
    )
    private ResourceLocation weaversparadise$useCosplayTexture(AnimatedArmorTextureEvent event) {
        VortyLibCurioUtilities.CurioMatch<ModelReplacer> match = VortyLibCurioUtilities.findFirstCurioOfType(event.getLivingEntity(), ModelReplacer.class);
        if (match != null) {
            return match.value().textureForSlot(event.getEquipmentSlot());
        }

        return event.getResultLocation();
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
        VortyLibCurioUtilities.CurioMatch<ModelReplacer> match = VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class);
        if (match == null) {
            return ClientHooks.getArmorModel(livingEntity, itemStack, slot, defaultModel);
        }

        HumanoidModel<?> cosplayModel = match.value().modelForSlot(slot, livingEntity, defaultModel);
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
        original.call(wearableItemLayer, poseStack, buffer, packedLight, armorMesh, armature,
                red, green, blue, texture, poseMatrices);

        if (materialLayerIndex != 0) {
            return;
        }

        VortyLibCurioUtilities.CurioMatch<ModelReplacer> match = VortyLibCurioUtilities.findFirstCurioOfType(livingEntity, ModelReplacer.class);
        if (match == null) {
            return;
        }

        HumanoidModel<?> additionalModel = match.value().additionalModelForSlot(slot, livingEntity, defaultModel);
        if (additionalModel == null) {
            return;
        }

        SkinnedMesh additionalMesh = AdditionalCosplayMeshCache.getOrBake(match.stack().getItem(), slot, additionalModel);
        ResourceLocation additionalTexture = match.value().additionalTextureForSlot(slot);
        var renderType = match.value().additionalRenderTypeForSlot(slot, additionalTexture);
        if (renderType == null) {
            return;
        }

        var renderingData = match.value().additionalRenderingDataForSlot(
                slot, itemStack, packedLight, OverlayTexture.NO_OVERLAY);
        Vector4f color = ColorUtil.unpackToARGBF(renderingData.color());
        additionalMesh.draw(poseStack, buffer, renderType, Mesh.DrawingFunction.NEW_ENTITY,
                renderingData.light(), color.x, color.y, color.z, color.w, renderingData.overlay(), armature, poseMatrices);
    }
}
