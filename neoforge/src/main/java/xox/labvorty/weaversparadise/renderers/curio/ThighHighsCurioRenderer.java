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
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;
import xox.labvorty.weaversparadise.renderers.model.ThighHighsModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class ThighHighsCurioRenderer implements ICurioRenderer {
    private final ThighHighsModel<?> thighHighsModel;

    public ThighHighsCurioRenderer() {
        this.thighHighsModel = new ThighHighsModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ThighHighsModel.LAYER_LOCATION));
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
        if (itemStack.getItem() instanceof ThighHighs thighHighs) {
            LivingEntity livingEntity = slotContext.entity();

            M parentModel = renderLayerParent.getModel();
            if (parentModel instanceof HumanoidModel<?> humanoidModel) {
                this.thighHighsModel.LeftLeg.copyFrom(humanoidModel.leftLeg);
                this.thighHighsModel.RightLeg.copyFrom(humanoidModel.rightLeg);
            } else {
                return;
            }

            ThighHighsModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    thighHighsModel,
                    itemStack,
                    new RenderingData(
                            new Vector3f(1, 1, 1),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0)
                    ).asWorn(),
                    packedLight,
                    livingEntity
            );
        }
    }
}
