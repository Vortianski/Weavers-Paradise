package xox.labvorty.weaversparadise.renderers.trinkets;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.client.TrinketRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.renderers.model.UpperwearModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

public class UpperwearTrinketRenderer implements TrinketRenderer {
    private UpperWearModel<?> model;
    private EntityModelSet modelSet;

    private UpperWearModel<?> getModel() {
        EntityModelSet currentModelSet = Minecraft.getInstance().getEntityModels();

        if (currentModelSet == null) {
            return null;
        }

        if (model == null || modelSet != currentModelSet) {
            model = new UpperWearModel<>(
                    currentModelSet.bakeLayer(UpperWearModel.LAYER_LOCATION)
            );
            modelSet = currentModelSet;
        }

        return model;
    }

    @Override
    public void render(
            ItemStack itemStack,
            SlotReference slotReference,
            EntityModel<? extends LivingEntity> parentModel,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int packedLight,
            LivingEntity livingEntity,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (!(itemStack.getItem() instanceof Upperwear)) {
            return;
        }

        if (!(parentModel instanceof HumanoidModel<?> humanoidModel)) {
            return;
        }

        UpperWearModel<?> model = getModel();

        if (model == null) {
            return;
        }

        model.Body.copyFrom(humanoidModel.body);
        model.LeftArm.copyFrom(humanoidModel.leftArm);
        model.RightArm.copyFrom(humanoidModel.rightArm);

        UpperwearModelRenderer.render(
                multiBufferSource,
                poseStack,
                model,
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