package xox.labvorty.weaversparadise.renderers.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.items.defined.Cap;
import xox.labvorty.weaversparadise.items.defined.PomponHat;
import xox.labvorty.weaversparadise.items.defined.Ushanka;
import xox.labvorty.weaversparadise.renderers.model.WornClothingRenderer;

public class HatRenderLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final WornClothingRenderer renderer = new WornClothingRenderer();

    public HatRenderLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight, T entity,
                       float limbSwing, float limbSwingAmount, float partialTicks,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack stack = entity.getItemBySlot(EquipmentSlot.HEAD);

        if (stack.getItem() instanceof Cap || stack.getItem() instanceof PomponHat || stack.getItem() instanceof Ushanka) {
            renderer.render(stack, getParentModel(), poseStack, buffers, packedLight, entity);
        }
    }
}
