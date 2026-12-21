package xox.labvorty.weaversparadise.renderers.bewlr;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.data.model.BlahajModel;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedBlockItem;
import xox.labvorty.weaversparadise.renderers.model.BlahajModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class BlahajBEWLR extends BlockEntityWithoutLevelRenderer {
    private final BlahajModel<?> blahajModel;

    public BlahajBEWLR(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
        this.blahajModel = new BlahajModel<>(entityModelSet.bakeLayer(BlahajModel.LAYER_LOCATION));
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
        if (itemStack.getItem() instanceof DoubleSidedBlockItem) {
            float scaleX = 1.0f;
            float scaleY = 1.0f;
            float scaleZ = 1.0f;

            float preXRot = 0;
            float preYRot = 0;
            float preZRot = 0;

            float xT = 0;
            float yT = 1.75f;
            float zT = 0;

            float postXrot = 0;
            float postYrot = 0;
            float postZrot = 0;

            switch (itemDisplayContext) {
                case GUI -> {
                    scaleX = 0.9f;
                    scaleY = 0.9f;
                    scaleZ = 0.9f;
                    xT = 0.45f;
                    yT = 1 + 0.7f;
                    postXrot = 202.5f;
                    postYrot = 45f;
                }
                case THIRD_PERSON_LEFT_HAND -> {
                    xT = 0.6f;
                    yT = 0.5f + 0.6f;
                    zT = -0.5f;
                    postXrot = 105;
                    postYrot = 0;
                    postZrot = 0;
                }
                case THIRD_PERSON_RIGHT_HAND -> {
                    xT = 0.4f;
                    yT = 0.5f + 0.6f;
                    zT = -0.5f;
                    postXrot = 105;
                    postYrot = 0;
                    postZrot = 0;
                }
                case FIRST_PERSON_RIGHT_HAND -> {
                    xT = 0.6f;
                    yT = 0.9f + 0.6f;
                    zT = -0.5f;
                    postXrot = 135f;
                    postYrot = 0;
                    postZrot = 0;
                }
                case FIRST_PERSON_LEFT_HAND -> {
                    xT = 0.4f;
                    yT = 0.9f + 0.6f;
                    zT = -0.5f;
                    postXrot = 135f;
                    postYrot = 0;
                    postZrot = 0;
                }
                case FIXED -> {
                    xT = 0.5f;
                    yT = 0.35f + 0.5f;
                    zT = -1f;
                    postXrot = 90f;
                    postYrot = 0;
                }
                case GROUND -> {
                    xT = 0.5f;
                    yT = 1 + 1f;
                    zT = 0.5f;
                    postXrot = 180f;
                }
            }

            BlahajModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    blahajModel,
                    itemStack,
                    new RenderingData(
                            new Vector3f(scaleX, scaleY, scaleZ),
                            new Vector3f(preXRot, preYRot, preZRot),
                            new Vector3f(xT, yT, zT),
                            new Vector3f(postXrot, postYrot, postZrot)
                    ),
                    packedLight,
                    Minecraft.getInstance().player
            );
        }
    }
}
