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
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.renderers.utilities.ClothingBoneRendering;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

import java.util.Locale;

public class UpperwearModelRenderer {
    public static void render(
            MultiBufferSource multiBufferSource,
            PoseStack poseStack,
            UpperWearModel<?> model,
            ItemStack itemStack,
            RenderingData renderingData,
            int packedLight,
            LivingEntity livingEntity
    ) {
        if (renderingData.worn() && WeaversConfig.restricted(livingEntity, "upperwear", EquipmentSlot.CHEST)) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        int ticks = 0;
        if (minecraft.level != null) {
            ticks = (int)minecraft.level.getGameTime();
        }

        if (itemStack.getItem() instanceof Upperwear upperwear) {
            SingleSidedClothingData singleSidedClothingData = itemStack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
            if (singleSidedClothingData == null) {
                return;
            }
            Upperwear.Type type = upperwear.getType();
            ClothingSideData sideData = singleSidedClothingData.side();
            if (sideData == null) {
                return;
            }
            Pair<Integer, Integer> fCO = RenderingUtilities.handleColor(
                    sideData.dyeTypeOne(),
                    sideData.colorPrimaryOne(),
                    sideData.colorSecondaryOne(),
                    sideData.lightValueOne(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> fCT = RenderingUtilities.handleColor(
                    sideData.dyeTypeTwo(),
                    sideData.colorPrimaryTwo(),
                    sideData.colorSecondaryTwo(),
                    sideData.lightValueTwo(),
                    livingEntity,
                    packedLight,
                    ticks
            );
            String identifier;
            if (type.equals(Upperwear.Type.CROP_TOP_LONG_SLEEVED) || type.equals(Upperwear.Type.HOODIE)) {
                identifier = type.name().toLowerCase(Locale.ROOT) + (singleSidedClothingData.flag() ? "_sag" : "");
            } else if (type.equals(Upperwear.Type.SHIRT)) {
                identifier = type.name().toLowerCase(Locale.ROOT) + (singleSidedClothingData.flag() ? "_open" : "");
            } else {
                identifier = type.name().toLowerCase(Locale.ROOT);
            }
            ItemTexture itemTexture = TextureRegistry.find(
                    identifier,
                    sideData.stencil(),
                    upperwear.getMaterial()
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
                    sideData.dyeTypeOne(),
                    itemTexture.textureOne(),
                    type.name().toLowerCase(Locale.ROOT),
                    itemStack.isEnchanted()
            );
            ClothingBoneRendering.render(
                    model.Body,
                    poseStack,
                    vc1,
                    fCO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCO.getA(),
                    renderingData,
                    livingEntity
            );
            ClothingBoneRendering.render(
                    model.RightArm,
                    poseStack,
                    vc1,
                    fCO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCO.getA(),
                    renderingData,
                    livingEntity
            );
            ClothingBoneRendering.render(
                    model.LeftArm,
                    poseStack,
                    vc1,
                    fCO.getB(),
                    OverlayTexture.NO_OVERLAY,
                    fCO.getA(),
                    renderingData,
                    livingEntity
            );

            if (itemTexture.renderType()) {
                VertexConsumer vc2 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        sideData.dyeTypeTwo(),
                        itemTexture.textureTwo(),
                        type.name().toLowerCase(Locale.ROOT),
                        itemStack.isEnchanted()
                );
                ClothingBoneRendering.render(
                        model.Body,
                        poseStack,
                        vc2,
                        fCT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCT.getA(),
                        renderingData,
                        livingEntity
                );
                ClothingBoneRendering.render(
                        model.RightArm,
                        poseStack,
                        vc2,
                        fCT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCT.getA(),
                        renderingData,
                        livingEntity
                );
                ClothingBoneRendering.render(
                        model.LeftArm,
                        poseStack,
                        vc2,
                        fCT.getB(),
                        OverlayTexture.NO_OVERLAY,
                        fCT.getA(),
                        renderingData,
                        livingEntity
                );
            }

            poseStack.popPose();
        }
    }
}
