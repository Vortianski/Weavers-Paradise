package xox.labvorty.weaversparadise.renderers.ber;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.block.PlushieBlock;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.data.model.SlimPlushieModel;
import xox.labvorty.weaversparadise.data.model.WidePlushieModel;
import xox.labvorty.weaversparadise.renderers.utilities.PlushieSkinCache;

public class PlushieBlockEntityRenderer implements BlockEntityRenderer<PlushieBlockEntity> {
    private final SlimPlushieModel<?> slimPlushieModel;
    private final WidePlushieModel<?> widePlushieModel;

    public PlushieBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.slimPlushieModel = new SlimPlushieModel<>(context.bakeLayer(SlimPlushieModel.LAYER_LOCATION));
        this.widePlushieModel = new WidePlushieModel<>(context.bakeLayer(WidePlushieModel.LAYER_LOCATION));
    }

    @Override
    public void render(
            @NotNull PlushieBlockEntity blockEntity,
            float partialTick,
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource buffer,
            int packedLight,
            int packedOverlay
    ) {
        PlayerSkin skin = PlushieSkinCache.get(blockEntity.getProfile());

        ResourceLocation skinTexture = skin.texture();
        PlayerSkin.Model model = skin.model();

        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityTranslucent(skinTexture));

        int rotationValue = blockEntity.getBlockState().getValue(PlushieBlock.ROTATION);
        float yRot = rotationValue * 360.0F / 16.0F;

        poseStack.pushPose();

        poseStack.translate(0.5, 0.75, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(-yRot));
        poseStack.scale(0.5F, -0.5F, 0.5F);

        if (model == PlayerSkin.Model.SLIM) {
            this.slimPlushieModel.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay);
        } else {
            this.widePlushieModel.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay);
        }

        poseStack.popPose();
    }
}