package xox.labvorty.weaversparadise.renderers.bewlr;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.DyedItemColor;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.model.BasicPlateModel;
import xox.labvorty.weaversparadise.data.model.BasicRingModel;
import xox.labvorty.weaversparadise.data.model.BellModel;
import xox.labvorty.weaversparadise.data.model.CatRingModel;
import xox.labvorty.weaversparadise.data.model.FishModel;
import xox.labvorty.weaversparadise.data.model.HeartModel;
import xox.labvorty.weaversparadise.renderers.utilities.ClothingBoneRendering;

public class ChokerAccessoryBEWLR extends BlockEntityWithoutLevelRenderer {

    private final BellModel<?> bell;
    private final BasicRingModel<?> ring;
    private final CatRingModel<?> catRing;
    private final HeartModel<?> heart;
    private final BasicPlateModel<?> plate;
    private final FishModel<?> fish;

    public ChokerAccessoryBEWLR(BlockEntityRenderDispatcher dispatcher, EntityModelSet models) {
        super(dispatcher, models);
        this.bell = new BellModel<>(models.bakeLayer(BellModel.LAYER_LOCATION));
        this.ring = new BasicRingModel<>(models.bakeLayer(BasicRingModel.LAYER_LOCATION));
        this.catRing = new CatRingModel<>(models.bakeLayer(CatRingModel.LAYER_LOCATION));
        this.heart = new HeartModel<>(models.bakeLayer(HeartModel.LAYER_LOCATION));
        this.plate = new BasicPlateModel<>(models.bakeLayer(BasicPlateModel.LAYER_LOCATION));
        this.fish = new FishModel<>(models.bakeLayer(FishModel.LAYER_LOCATION));
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack pose,
                             MultiBufferSource buffers, int packedLight, int packedOverlay) {
        AccessoryModel accessory = getModel(stack);
        if (accessory == null) {
            return;
        }

        accessory.body().resetPose();

        float scale = 1.0f;
        float x = -0.5f;
        float y = 0.85f;
        float xRotation = 0.0f;
        float yRotation = 0.0f;

        switch (context) {
            case GUI -> {
                scale = 2.5f;
                x = -0.25f;
                yRotation = -225.0f;
                xRotation = -22.5f;
            }
            case THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND -> {
                scale = 0.75f;
                y = 0.6f;
                yRotation = 180.0f;
            }
            case FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND -> {
                scale = 0.75f;
                y = 0.8f;
                yRotation = 180.0f;
            }
            case GROUND -> {
                scale = 0.7f;
                y = 0.5f;
            }
            default -> {
            }
        }

        pose.pushPose();
        pose.mulPose(Axis.XP.rotationDegrees(180));
        pose.mulPose(Axis.YP.rotationDegrees(180));
        pose.translate(x, -y, 0.5f);
        pose.scale(scale, scale, scale);
        pose.mulPose(Axis.XP.rotationDegrees(xRotation));
        pose.mulPose(Axis.YP.rotationDegrees(yRotation));

        renderModel(stack, accessory, pose, buffers, packedLight, packedOverlay, false);

        pose.popPose();
    }

    public void renderEquipped(ItemStack stack, HumanoidModel<?> parent, PoseStack pose,
                               MultiBufferSource buffers, int packedLight, LivingEntity entity) {
        AccessoryModel accessory = getModel(stack);
        if (accessory == null) {
            return;
        }

        accessory.body().copyFrom(parent.body);
        renderModel(stack, accessory, pose, buffers, packedLight, OverlayTexture.NO_OVERLAY, entity instanceof Player);
    }

    private AccessoryModel getModel(ItemStack stack) {
        EntityModel<?> model;
        String texture;
        ModelPart body;

        if (stack.is(WeaversParadiseItems.BELL.get())) {
            model = bell;
            body = bell.Body;
            texture = "bell";
        } else if (stack.is(WeaversParadiseItems.RING.get())) {
            model = ring;
            body = ring.Body;
            texture = "ring";
        } else if (stack.is(WeaversParadiseItems.CAT_RING.get())) {
            model = catRing;
            body = catRing.Body;
            texture = "cat_ring";
        } else if (stack.is(WeaversParadiseItems.HEART.get())) {
            model = heart;
            body = heart.Body;
            texture = "heart";
        } else if (stack.is(WeaversParadiseItems.PLATE.get())) {
            model = plate;
            body = plate.Body;
            texture = "plate";
        } else if (stack.is(WeaversParadiseItems.FISH.get())) {
            model = fish;
            body = fish.Body;
            texture = "fish";
        } else {
            return null;
        }

        return new AccessoryModel(model, body, texture);
    }

    private void renderModel(ItemStack stack, AccessoryModel accessory, PoseStack pose,
                             MultiBufferSource buffers, int packedLight, int packedOverlay, boolean wornPlayer) {
        var legacyData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        boolean gold = "minecraft:gold_ingot".equals(legacyData.getString("metalType"));
        int color = gold ? 0xFFFFFFFF : 0xFF000000 | (legacyData.contains("color", 99)
                ? legacyData.getInt("color") : DyedItemColor.getOrDefault(stack, 0xFFFFFF));
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(
                "weaversparadise", "textures/clothing/" + accessory.texture() + (gold ? "_golden" : "") + ".png"
        );
        ClothingBoneRendering.render(accessory.body(), pose, buffers.getBuffer(RenderType.entityTranslucent(location)),
                packedLight, packedOverlay, color, wornPlayer);

    }

    private record AccessoryModel(EntityModel<?> model, ModelPart body, String texture) {
    }
}
