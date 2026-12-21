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
import xox.labvorty.weaversparadise.data.model.ChokerModel;
import xox.labvorty.weaversparadise.data.model.UshankaModel;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;
import xox.labvorty.weaversparadise.items.defined.Ushanka;
import xox.labvorty.weaversparadise.renderers.model.ChokerModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.UshankaModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class UshankaBEWLR extends BlockEntityWithoutLevelRenderer {
    private final UshankaModel<?> model;

    public UshankaBEWLR(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
        this.model = new UshankaModel<>(entityModelSet.bakeLayer(UshankaModel.LAYER_LOCATION));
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
        if (itemStack.getItem() instanceof Ushanka) {
            float scale = 1.0f;

            float ytranslation = 0.85f;

            float additionalXrot = 0;
            float additionalYrot = 0;
            float additionalZrot = 0;

            switch (itemDisplayContext) {
                case GUI -> {
                    ytranslation = 0.25f;
                    additionalYrot = -225f;
                    additionalXrot = -22.5f;
                }
                case THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND -> {
                    scale = 0.75f;
                    ytranslation = 0.1f;
                    additionalYrot = 180f;
                }
                case FIXED -> {
                    ytranslation = 0.5f;
                    additionalYrot = 0f;
                }
                case GROUND -> {
                    ytranslation = 0.25f;
                    scale = 0.7f;
                }
                case HEAD -> {
                    scale = 0;
                }
            }

            UshankaModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    model,
                    itemStack,
                    new RenderingData(
                            new Vector3f(scale, scale, scale),
                            new Vector3f(180, 180, 0),
                            new Vector3f(-0.5f, -ytranslation, 0.5f),
                            new Vector3f(additionalXrot, additionalYrot, additionalZrot)
                    ),
                    packedLight,
                    Minecraft.getInstance().player
            );
        }
    }
}
