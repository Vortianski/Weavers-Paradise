package xox.labvorty.weaversparadise.renderers.ber;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.block.BlahajBlock;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.data.model.BlahajModel;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedBlockItem;
import xox.labvorty.weaversparadise.renderers.model.BlahajModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class BlahajBER implements BlockEntityRenderer<BlahajBlockEntity> {
    private final BlahajModel<?> model;

    public BlahajBER(BlockEntityRendererProvider.Context context) {
        this.model = new BlahajModel<>(context.bakeLayer(BlahajModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlahajBlockEntity blockEntity, float partialTicks, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, int j) {
        ItemStack itemStack = blockEntity.getItemStack();
        if (itemStack.isEmpty() || !(itemStack.getItem() instanceof DoubleSidedBlockItem)) {
            return;
        }

        int rotationValue = blockEntity.getBlockState().getValue(BlahajBlock.ROTATION);
        float yRot = rotationValue * 360.0F / 16.0F;

        poseStack.pushPose();
        poseStack.translate(0.5, 0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(-yRot));

        BlahajModelRenderer.render(
                multiBufferSource,
                poseStack,
                model,
                itemStack,
                new RenderingData(
                        new Vector3f(1, 1, 1),
                        new Vector3f(180, 180, 0),
                        new Vector3f(0, -1.5f, 0),
                        new Vector3f(0, 0, 0)
                ),
                packedLight,
                Minecraft.getInstance().player
        );

        poseStack.popPose();
    }
}
