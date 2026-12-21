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
import xox.labvorty.weaversparadise.data.model.HandWarmersModel;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.renderers.model.HandWarmersModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class HandWarmersRenderLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final HandWarmersModel<?> handWarmersModel;

    public HandWarmersRenderLayer(RenderLayerParent<T, M> renderLayerParent) {
        super(renderLayerParent);
        this.handWarmersModel = new HandWarmersModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(HandWarmersModel.LAYER_LOCATION));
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
        ItemStack itemStack = entity.getItemBySlot(EquipmentSlot.CHEST);

        if (itemStack.getItem() instanceof HandWarmers handWarmers) {
            EntityModel<T> entityModel = getParentModel();
            if (entityModel instanceof HumanoidModel<?> humanoidModel) {
                this.handWarmersModel.LeftArm.copyFrom(humanoidModel.leftArm);
                this.handWarmersModel.RightArm.copyFrom(humanoidModel.rightArm);
            } else {
                return;
            }

            HandWarmersModelRenderer.render(
                    multiBufferSource,
                    poseStack,
                    handWarmersModel,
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
