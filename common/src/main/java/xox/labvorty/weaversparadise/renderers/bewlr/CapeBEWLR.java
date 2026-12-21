package xox.labvorty.weaversparadise.renderers.bewlr;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.mixin_helpers.PlayerModelAccessor;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

public class CapeBEWLR extends BlockEntityWithoutLevelRenderer {
    private final PlayerModel<?> playerModel;

    public CapeBEWLR(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);

        this.playerModel = new PlayerModel<>(entityModelSet.bakeLayer(ModelLayers.PLAYER), false);
    }

    @Override
    public void renderByItem(
            ItemStack itemStack,
            ItemDisplayContext itemDisplayContext,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int packedLight,
            int packedOverlay
    ) {
        if (itemStack.getItem() instanceof Cape cape) {
            Minecraft minecraft = Minecraft.getInstance();
            int ticks = 0;
            if (minecraft.level != null) {
                ticks = (int)minecraft.level.getGameTime();
            }

            float scale = 0.5f;

            float xRot = 0.0f;
            float yRot = 0.0f;
            float zRot = 0.0f;

            float xTranslation = 0.5f;
            float yTranslation = 1f;
            float zTranslation = 0.0f;

            float additionalXRot = 0;
            float additionalYRot = 0;
            float additionalZRot = 0;

            switch (itemDisplayContext) {
                case GUI -> {
                    scale = 0.75f;
                    yTranslation = 0.85f;
                    additionalYRot = 225f;
                    additionalXRot = -22.5f;
                }
                case THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND -> {
                    zTranslation = 0.5f;
                    additionalYRot = 180f;
                }
                case FIXED -> {
                    additionalYRot = 0f;
                    yTranslation = 0.5f;
                    zTranslation = 0.5f;
                }
                case GROUND -> {
                    scale = 0.25f;
                    yTranslation = 0.5f;
                    zTranslation = 0.5f;
                }
            }

            SingleSidedClothingData singleSidedClothingData = itemStack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
            if (singleSidedClothingData == null) {
                return;
            }
            ClothingSideData clothingSideData = singleSidedClothingData.side();
            if (clothingSideData == null) {
                return;
            }
            Pair<Integer, Integer> col1 = RenderingUtilities.handleColor(
                    clothingSideData.dyeTypeOne(),
                    clothingSideData.colorPrimaryOne(),
                    clothingSideData.colorSecondaryOne(),
                    clothingSideData.lightValueOne(),
                    minecraft.player,
                    packedLight,
                    ticks
            );
            Pair<Integer, Integer> col2 = RenderingUtilities.handleColor(
                    clothingSideData.dyeTypeTwo(),
                    clothingSideData.colorPrimaryTwo(),
                    clothingSideData.colorSecondaryTwo(),
                    clothingSideData.lightValueTwo(),
                    minecraft.player,
                    packedLight,
                    ticks
            );

            ItemTexture itemTexture = TextureRegistry.find(
                    "cape",
                    clothingSideData.stencil(),
                    cape.getMaterial()
            );

            poseStack.pushPose();

            poseStack.mulPose(Axis.XP.rotationDegrees(xRot));
            poseStack.mulPose(Axis.YP.rotationDegrees(yRot));
            poseStack.mulPose(Axis.ZP.rotationDegrees(zRot));
            poseStack.translate(xTranslation, yTranslation, zTranslation);
            poseStack.scale(scale, -scale, scale);
            poseStack.mulPose(Axis.XP.rotationDegrees(additionalXRot));
            poseStack.mulPose(Axis.YP.rotationDegrees(additionalYRot));
            poseStack.mulPose(Axis.ZP.rotationDegrees(additionalZRot));
            VertexConsumer vertexConsumer1 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    clothingSideData.dyeTypeOne(),
                    itemTexture.textureOne(),
                    "cape"
            );
            ((PlayerModelAccessor)playerModel).weaversparadise$getCloak().render(
                    poseStack,
                    vertexConsumer1,
                    col1.getB(),
                    packedOverlay,
                    col1.getA()
            );

            if (itemTexture.renderType()) {
                VertexConsumer vertexConsumer2 = RenderingUtilities.parseVC(
                        multiBufferSource,
                        clothingSideData.dyeTypeTwo(),
                        itemTexture.textureTwo(),
                        "cape"
                );
                ((PlayerModelAccessor)playerModel).weaversparadise$getCloak().render(
                        poseStack,
                        vertexConsumer2,
                        col2.getB(),
                        packedOverlay,
                        col2.getA()
                );
            }
            poseStack.popPose();
        }
    }
}
