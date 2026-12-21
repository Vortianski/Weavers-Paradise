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
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;
import xox.labvorty.weaversparadise.renderers.model.ThighHighsModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class ThighHighsRenderLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final ThighHighsModel<?> thighHighsModel;

    public ThighHighsRenderLayer(RenderLayerParent<T, M> renderLayerParent) {
        super(renderLayerParent);
        this.thighHighsModel = new ThighHighsModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(ThighHighsModel.LAYER_LOCATION));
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
        ItemStack itemStack = entity.getItemBySlot(EquipmentSlot.FEET);

        if (itemStack.getItem() instanceof ThighHighs thighHighs) {
            EntityModel<T> entityModel = getParentModel();
            if (entityModel instanceof HumanoidModel<?> humanoidModel) {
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
                    entity
            );
        }
    }
}
