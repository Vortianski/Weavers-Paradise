package xox.labvorty.weaversparadise.renderers.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.data.model.HandWarmersModel;
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.renderers.utilities.ClothingBoneRendering;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

import java.util.Locale;

public class HandWarmersModelRenderer {
    public static void render(
            MultiBufferSource multiBufferSource,
            PoseStack poseStack,
            HandWarmersModel<?> model,
            ItemStack itemStack,
            RenderingData renderingData,
            int packedLight,
            LivingEntity livingEntity
    ) {
        if (renderingData.worn() && WeaversConfig.restricted(livingEntity, "hand_warmers", EquipmentSlot.CHEST)) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        int ticks = 0;
        if (minecraft.level != null) {
            ticks = (int)minecraft.level.getGameTime();
        }

        if (itemStack.getItem() instanceof HandWarmers handWarmers) {
            DoubleSidedClothingData doubleSidedClothingData = itemStack.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
            if (doubleSidedClothingData == null) {
                return;
            }
            ClothingSideData leftSide = doubleSidedClothingData.left();
            ClothingSideData rightSide = doubleSidedClothingData.right();
            if (leftSide == null || rightSide == null) {
                return;
            }
            String type = handWarmers.getType().name().toLowerCase(Locale.ROOT);

            Pair<Integer, Integer> fCLO = RenderingUtilities.handleColor(
                    leftSide.dyeTypeOne(),
                    leftSide.colorPrimaryOne(),
                    leftSide.colorSecondaryOne(),
                    leftSide.lightValueOne(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCLT = RenderingUtilities.handleColor(
                    leftSide.dyeTypeTwo(),
                    leftSide.colorPrimaryTwo(),
                    leftSide.colorSecondaryTwo(),
                    leftSide.lightValueTwo(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCRO = RenderingUtilities.handleColor(
                    rightSide.dyeTypeOne(),
                    rightSide.colorPrimaryOne(),
                    rightSide.colorSecondaryOne(),
                    rightSide.lightValueOne(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCRT = RenderingUtilities.handleColor(
                    rightSide.dyeTypeTwo(),
                    rightSide.colorPrimaryTwo(),
                    rightSide.colorSecondaryTwo(),
                    rightSide.lightValueTwo(),
                    livingEntity,
                    packedLight,
                    ticks
            );

            ItemTexture leftTexture = TextureRegistry.find(
                    type,
                    leftSide.stencil(),
                    handWarmers.getMaterial()
            );
            ItemTexture rightTexture = TextureRegistry.find(
                    type,
                    rightSide.stencil(),
                    handWarmers.getMaterial()
            );

            poseStack.pushPose();

            poseStack.mulPose(Axis.XP.rotationDegrees(renderingData.preRotation().x));
            poseStack.mulPose(Axis.YP.rotationDegrees(renderingData.preRotation().y));
            poseStack.mulPose(Axis.ZP.rotationDegrees(renderingData.preRotation().z));
            poseStack.translate(renderingData.translation().x, renderingData.translation().y, renderingData.translation().z);
            poseStack.scale(renderingData.scale().x, renderingData.scale().y, renderingData.scale().z);
            poseStack.mulPose(Axis.XP.rotationDegrees(renderingData.rotation().x));
            poseStack.mulPose(Axis.YP.rotationDegrees(renderingData.rotation().y));
            poseStack.mulPose(Axis.ZP.rotationDegrees(renderingData.rotation().z));

            VertexConsumer vc1 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    leftSide.dyeTypeOne(),
                    leftTexture.textureOne(),
                    type,
                    itemStack.isEnchanted()
            );
            ClothingBoneRendering.render(
                    model.LeftArm,
                    poseStack,
                    vc1,
                    fCLO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCLO.getA(),
                    renderingData,
                    livingEntity
            );

            if (leftTexture.renderType()) {
                VertexConsumer vc2 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        leftSide.dyeTypeTwo(),
                        leftTexture.textureTwo(),
                        type,
                        itemStack.isEnchanted()
                );
                ClothingBoneRendering.render(
                        model.LeftArm,
                        poseStack,
                        vc2,
                        fCLT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCLT.getA(),
                        renderingData,
                        livingEntity
                );
            }

            VertexConsumer vc3 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    rightSide.dyeTypeOne(),
                    rightTexture.textureOne(),
                    type,
                    itemStack.isEnchanted()
            );
            ClothingBoneRendering.render(
                    model.RightArm,
                    poseStack,
                    vc3,
                    fCRO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCRO.getA(),
                    renderingData,
                    livingEntity
            );

            if (rightTexture.renderType()) {
                VertexConsumer vc4 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        rightSide.dyeTypeTwo(),
                        rightTexture.textureTwo(),
                        type,
                        itemStack.isEnchanted()
                );
                ClothingBoneRendering.render(
                        model.RightArm,
                        poseStack,
                        vc4,
                        fCRT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCRT.getA(),
                        renderingData,
                        livingEntity
                );
            }

            poseStack.popPose();
        }
    }

    public static void renderGUI(
            MultiBufferSource multiBufferSource,
            PoseStack poseStack,
            ThighHighsModel<?> model,
            ItemStack itemStack,
            RenderingData renderingData,
            int packedLight,
            LivingEntity livingEntity
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        int ticks = 0;
        if (minecraft.level != null) {
            ticks = (int)minecraft.level.getGameTime();
        }

        if (itemStack.getItem() instanceof HandWarmers handWarmers) {
            DoubleSidedClothingData doubleSidedClothingData = itemStack.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
            if (doubleSidedClothingData == null) {
                return;
            }
            ClothingSideData leftSide = doubleSidedClothingData.left();
            ClothingSideData rightSide = doubleSidedClothingData.right();
            if (leftSide == null || rightSide == null) {
                return;
            }
            String type = handWarmers.getType().name().toLowerCase(Locale.ROOT);

            Pair<Integer, Integer> fCLO = RenderingUtilities.handleColor(
                    leftSide.dyeTypeOne(),
                    leftSide.colorPrimaryOne(),
                    leftSide.colorSecondaryOne(),
                    leftSide.lightValueOne(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCLT = RenderingUtilities.handleColor(
                    leftSide.dyeTypeTwo(),
                    leftSide.colorPrimaryTwo(),
                    leftSide.colorSecondaryTwo(),
                    leftSide.lightValueTwo(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCRO = RenderingUtilities.handleColor(
                    rightSide.dyeTypeOne(),
                    rightSide.colorPrimaryOne(),
                    rightSide.colorSecondaryOne(),
                    rightSide.lightValueOne(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCRT = RenderingUtilities.handleColor(
                    rightSide.dyeTypeTwo(),
                    rightSide.colorPrimaryTwo(),
                    rightSide.colorSecondaryTwo(),
                    rightSide.lightValueTwo(),
                    livingEntity,
                    packedLight,
                    ticks
            );

            ItemTexture leftTexture = TextureRegistry.find(
                    type,
                    leftSide.stencil(),
                    handWarmers.getMaterial()
            );
            ItemTexture rightTexture = TextureRegistry.find(
                    type,
                    rightSide.stencil(),
                    handWarmers.getMaterial()
            );

            poseStack.pushPose();

            poseStack.mulPose(Axis.XP.rotationDegrees(renderingData.preRotation().x));
            poseStack.mulPose(Axis.YP.rotationDegrees(renderingData.preRotation().y));
            poseStack.mulPose(Axis.ZP.rotationDegrees(renderingData.preRotation().z));
            poseStack.translate(renderingData.translation().x, renderingData.translation().y, renderingData.translation().z);
            poseStack.scale(renderingData.scale().x, renderingData.scale().y, renderingData.scale().z);
            poseStack.mulPose(Axis.XP.rotationDegrees(renderingData.rotation().x));
            poseStack.mulPose(Axis.YP.rotationDegrees(renderingData.rotation().y));
            poseStack.mulPose(Axis.ZP.rotationDegrees(renderingData.rotation().z));

            VertexConsumer vc1 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    leftSide.dyeTypeOne(),
                    leftTexture.textureOne(),
                    type,
                    itemStack.isEnchanted()
            );
            ClothingBoneRendering.render(
                    model.LeftLeg,
                    poseStack,
                    vc1,
                    fCLO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCLO.getA(),
                    renderingData,
                    livingEntity
            );

            if (leftTexture.renderType()) {
                VertexConsumer vc2 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        leftSide.dyeTypeTwo(),
                        leftTexture.textureTwo(),
                        type,
                        itemStack.isEnchanted()
                );
                ClothingBoneRendering.render(
                        model.LeftLeg,
                        poseStack,
                        vc2,
                        fCLT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCLT.getA(),
                        renderingData,
                        livingEntity
                );
            }

            VertexConsumer vc3 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    rightSide.dyeTypeOne(),
                    rightTexture.textureOne(),
                    type,
                    itemStack.isEnchanted()
            );
            ClothingBoneRendering.render(
                    model.RightLeg,
                    poseStack,
                    vc3,
                    fCRO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCRO.getA(),
                    renderingData,
                    livingEntity
            );

            if (rightTexture.renderType()) {
                VertexConsumer vc4 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        rightSide.dyeTypeTwo(),
                        rightTexture.textureTwo(),
                        type,
                        itemStack.isEnchanted()
                );
                ClothingBoneRendering.render(
                        model.RightLeg,
                        poseStack,
                        vc4,
                        fCRT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCRT.getA(),
                        renderingData,
                        livingEntity
                );
            }

            poseStack.popPose();
        }
    }
}
