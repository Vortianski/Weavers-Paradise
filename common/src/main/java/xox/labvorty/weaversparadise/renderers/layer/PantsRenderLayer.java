package xox.labvorty.weaversparadise.renderers.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.data.model.PantsModel;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.renderers.model.PantsModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class PantsRenderLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final PantsModel<?> pantsModel;

    public PantsRenderLayer(RenderLayerParent<T, M> renderLayerParent) {
        super(renderLayerParent);
        this.pantsModel = new PantsModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(PantsModel.LAYER_LOCATION));
    }

    @Override
    public void render(
            @NotNull PoseStack poseStack,
            @NotNull MultiBufferSource multiBufferSource,
            int packedLight,
            @NotNull T entity,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        ItemStack itemStack = entity.getItemBySlot(EquipmentSlot.LEGS);

        if (itemStack.getItem() instanceof Pants pants) {
            EntityModel<T> entityModel = getParentModel();
            if (entityModel instanceof HumanoidModel<?> humanoidModel) {
                this.pantsModel.Body.copyFrom(humanoidModel.body);
                this.pantsModel.LeftLeg.copyFrom(humanoidModel.leftLeg);
                this.pantsModel.RightLeg.copyFrom(humanoidModel.rightLeg);
            } else {
                return;
            }

            PantsModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    pantsModel,
                    itemStack,
                    new RenderingData(
                            new Vector3f(1, 1, 1),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0),
                            new Vector3f(0, 0, 0)
                    ).asWorn(),
                    packedLight,
                    entity
            );
        }
    }
}
