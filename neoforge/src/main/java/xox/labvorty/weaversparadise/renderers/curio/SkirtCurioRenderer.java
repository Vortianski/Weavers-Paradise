package xox.labvorty.weaversparadise.renderers.curio;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;
import xox.labvorty.weaversparadise.data.model.SkirtModel;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.Skirt;
import xox.labvorty.weaversparadise.renderers.model.SkirtModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class SkirtCurioRenderer implements ICurioRenderer {
    private final SkirtModel<?> model;

    public SkirtCurioRenderer() {
        this.model = new SkirtModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(SkirtModel.LAYER_LOCATION));
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack itemStack,
            SlotContext slotContext,
            PoseStack poseStack,
            RenderLayerParent<T, M> renderLayerParent,
            MultiBufferSource multiBufferSource,
            int packedLight,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (itemStack.getItem() instanceof Skirt) {
            M parentModel = renderLayerParent.getModel();
            if (parentModel instanceof HumanoidModel<?> humanoidModel) {
                model.setupLegAnimation(humanoidModel.leftLeg, humanoidModel.rightLeg);
            } else {
                return;
            }

            SkirtModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    model,
                    itemStack,
                    new RenderingData(
                            new Vector3f(1.1f, 1.1f, 1.1f),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0)
                    ).asWorn(),
                    packedLight,
                    slotContext.entity()
            );
        }
    }
}
