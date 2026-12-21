package xox.labvorty.weaversparadise.renderers.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;
import xox.labvorty.weaversparadise.data.model.CapModel;
import xox.labvorty.weaversparadise.data.model.ChokerModel;
import xox.labvorty.weaversparadise.data.model.HandWarmersModel;
import xox.labvorty.weaversparadise.data.model.PantsModel;
import xox.labvorty.weaversparadise.data.model.PomponHatModel;
import xox.labvorty.weaversparadise.data.model.SkirtModel;
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.data.model.UshankaModel;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;
import xox.labvorty.weaversparadise.items.clothing.misc.LeatherGlovesItem;
import xox.labvorty.weaversparadise.items.defined.Cap;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.PomponHat;
import xox.labvorty.weaversparadise.items.defined.Skirt;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.items.defined.Ushanka;
import xox.labvorty.weaversparadise.renderers.bewlr.ChokerAccessoryBEWLR;
import xox.labvorty.weaversparadise.renderers.utilities.ClothingBoneRendering;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;

import java.util.IdentityHashMap;
import java.util.Map;

public class WornClothingRenderer {

    private static final ResourceLocation LEATHER_GLOVES = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/clothing/leather_gloves_clothing.png"
    );

    private static final RenderingData TRANSFORM = new RenderingData(
            new Vector3f(1, 1, 1), new Vector3f(), new Vector3f(), new Vector3f()
    ).asWorn();

    private static final RenderingData SKIRT_TRANSFORM = new RenderingData(
            new Vector3f(1.1f, 1.1f, 1.1f), new Vector3f(), new Vector3f(), new Vector3f()
    ).asWorn();

    private EntityModelSet modelSet;
    private ChokerAccessoryBEWLR accessories;
    private CapModel<?> cap;
    private UshankaModel<?> ushanka;
    private PomponHatModel<?> pomponHat;
    private ChokerModel<?> choker;
    private HandWarmersModel<?> handWarmers;
    private ThighHighsModel<?> thighHighs;
    private PantsModel<?> pants;
    private SkirtModel<?> skirt;
    private UpperWearModel<?> upperwear;

    private void ensureModels() {
        EntityModelSet current = Minecraft.getInstance().getEntityModels();
        if (modelSet == current) {
            return;
        }

        modelSet = current;
        accessories = new ChokerAccessoryBEWLR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), current);
        cap = new CapModel<>(current.bakeLayer(CapModel.LAYER_LOCATION));
        ushanka = new UshankaModel<>(current.bakeLayer(UshankaModel.LAYER_LOCATION));
        pomponHat = new PomponHatModel<>(current.bakeLayer(PomponHatModel.LAYER_LOCATION));
        choker = new ChokerModel<>(current.bakeLayer(ChokerModel.LAYER_LOCATION));
        handWarmers = new HandWarmersModel<>(current.bakeLayer(HandWarmersModel.LAYER_LOCATION));
        thighHighs = new ThighHighsModel<>(current.bakeLayer(ThighHighsModel.LAYER_LOCATION));
        pants = new PantsModel<>(current.bakeLayer(PantsModel.LAYER_LOCATION));
        skirt = new SkirtModel<>(current.bakeLayer(SkirtModel.LAYER_LOCATION));
        upperwear = new UpperWearModel<>(current.bakeLayer(UpperWearModel.LAYER_LOCATION));
    }

    public void render(ItemStack stack, EntityModel<?> parentModel, PoseStack pose,
                       MultiBufferSource buffers, int light, LivingEntity entity) {
        if (!(parentModel instanceof HumanoidModel<?> parent)) {
            return;
        }
        ensureModels();

        if (stack.getItem() instanceof Cap) {
            cap.Head.copyFrom(parent.head);
            CapModelRenderer.render(buffers, pose, cap, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof Ushanka) {
            ushanka.Head.copyFrom(parent.head);
            UshankaModelRenderer.render(buffers, pose, ushanka, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof PomponHat) {
            pomponHat.Head.copyFrom(parent.head);
            PomponHatModelRenderer.render(buffers, pose, pomponHat, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof ChokerItem) {
            choker.Body.copyFrom(parent.body);
            ChokerModelRenderer.render(buffers, pose, choker, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof HandWarmers) {
            handWarmers.LeftArm.copyFrom(parent.leftArm);
            handWarmers.RightArm.copyFrom(parent.rightArm);
            HandWarmersModelRenderer.render(buffers, pose, handWarmers, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof ThighHighs) {
            thighHighs.LeftLeg.copyFrom(parent.leftLeg);
            thighHighs.RightLeg.copyFrom(parent.rightLeg);
            ThighHighsModelRenderer.render(buffers, pose, thighHighs, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof Pants) {
            pants.Body.copyFrom(parent.body);
            pants.LeftLeg.copyFrom(parent.leftLeg);
            pants.RightLeg.copyFrom(parent.rightLeg);
            PantsModelRenderer.render(buffers, pose, pants, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof Skirt) {
            skirt.setupLegAnimation(parent.leftLeg, parent.rightLeg);
            SkirtModelRenderer.render(buffers, pose, skirt, stack, SKIRT_TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof Upperwear) {
            upperwear.Body.copyFrom(parent.body);
            upperwear.LeftArm.copyFrom(parent.leftArm);
            upperwear.RightArm.copyFrom(parent.rightArm);
            UpperwearModelRenderer.render(buffers, pose, upperwear, stack, TRANSFORM, light, entity);
        } else if (stack.getItem() instanceof ChokerAccessoryItem) {
            if (!WeaversConfig.restricted(entity, "choker", EquipmentSlot.CHEST)) {
                accessories.renderEquipped(stack, parent, pose, buffers, light, entity);
            }
        } else if (stack.getItem() instanceof LeatherGlovesItem) {
            handWarmers.LeftArm.copyFrom(parent.leftArm);
            handWarmers.RightArm.copyFrom(parent.rightArm);
            if (WeaversConfig.restricted(entity, "hand_warmers", EquipmentSlot.CHEST)) {
                return;
            }
            VertexConsumer consumer = ItemRenderer.getArmorFoilBuffer(buffers,
                    RenderType.armorCutoutNoCull(LEATHER_GLOVES), stack.hasFoil());
            ClothingBoneRendering.render(handWarmers.LeftArm, pose, consumer, light, OverlayTexture.NO_OVERLAY,
                    0xFFFFFFFF, TRANSFORM, entity);
            ClothingBoneRendering.render(handWarmers.RightArm, pose, consumer, light, OverlayTexture.NO_OVERLAY,
                    0xFFFFFFFF, TRANSFORM, entity);
        }
    }

    /**
     * Render over the arm that the animation mod actually drew.
     * The supplied pose stack is already in the animation mod's render space.
     */
    public void renderArm(ItemStack stack, ModelPart source, HumanoidArm arm, boolean slim,
                          PoseStack pose, MultiBufferSource buffers, int light, LivingEntity entity) {
        if (!isArmClothing(stack)) {
            return;
        }
        ensureModels();

        boolean left = arm == HumanoidArm.LEFT;
        ModelPart target;
        ModelPart other;
        ModelPart body = null;
        if (stack.getItem() instanceof Upperwear) {
            target = left ? upperwear.LeftArm : upperwear.RightArm;
            other = left ? upperwear.RightArm : upperwear.LeftArm;
            body = upperwear.Body;
        } else {
            target = left ? handWarmers.LeftArm : handWarmers.RightArm;
            other = left ? handWarmers.RightArm : handWarmers.LeftArm;
        }

        var previousPose = target.storePose();
        float previousScaleX = target.xScale;
        float previousScaleY = target.yScale;
        float previousScaleZ = target.zScale;
        boolean targetVisible = target.visible;
        boolean otherVisible = other.visible;
        boolean bodyVisible = body != null && body.visible;

        pose.pushPose();
        try {
            // Use the animated source bone's actual transform exactly once.
            // No armor-space offsets or copied animation matrices are needed.
            source.translateAndRotate(pose);

            // Our garment cubes are four pixels wide with their centers at
            // +1 (left) and -1 (right). Slim arms have centers at +/-0.5.
            // Correct the width difference along the rotating local X axis.
            if (slim) {
                pose.translate((left ? -0.5F : 0.5F) / 16.0F, 0.0F, 0.0F);
            }

            // Give thin garments a small clearance over the player's second skin
            // layer. Expand around the cube center, not the shoulder or origin.
            float centerX = (left ? 1.0F : -1.0F) / 16.0F;
            float centerY = 4.0F / 16.0F;
            pose.translate(centerX, centerY, 0.0F);
            pose.scale(1.02F, 1.02F, 1.02F);
            pose.translate(-centerX, -centerY, 0.0F);

            // The pose stack now contains the animated arm transform. The garment
            // part must remain in local arm space, or that transform is doubled.
            target.setPos(0.0F, 0.0F, 0.0F);
            target.xRot = 0.0F;
            target.yRot = 0.0F;
            target.zRot = 0.0F;
            target.xScale = 1.0F;
            target.yScale = 1.0F;
            target.zScale = 1.0F;
            target.visible = true;
            other.visible = false;
            if (body != null) body.visible = false;

            if (stack.getItem() instanceof Upperwear) {
                UpperwearModelRenderer.render(buffers, pose, upperwear, stack, TRANSFORM, light, entity);
            } else if (stack.getItem() instanceof HandWarmers) {
                HandWarmersModelRenderer.render(buffers, pose, handWarmers, stack, TRANSFORM, light, entity);
            } else if (!WeaversConfig.restricted(entity, "hand_warmers", EquipmentSlot.CHEST)) {
                VertexConsumer consumer = ItemRenderer.getArmorFoilBuffer(buffers,
                        RenderType.armorCutoutNoCull(LEATHER_GLOVES), stack.hasFoil());
                ClothingBoneRendering.render(target, pose, consumer, light, OverlayTexture.NO_OVERLAY,
                        0xFFFFFFFF, TRANSFORM, entity);
            }
        } finally {
            target.loadPose(previousPose);
            target.xScale = previousScaleX;
            target.yScale = previousScaleY;
            target.zScale = previousScaleZ;
            target.visible = targetVisible;
            other.visible = otherVisible;
            if (body != null) body.visible = bodyVisible;
            pose.popPose();
        }
    }

    public static boolean isArmClothing(ItemStack stack) {
        return stack.getItem() instanceof Upperwear || stack.getItem() instanceof HandWarmers
                || stack.getItem() instanceof LeatherGlovesItem;
    }

    public static boolean isClothing(ItemStack stack) {
        return isArmClothing(stack) || stack.getItem() instanceof Cap || stack.getItem() instanceof Ushanka
                || stack.getItem() instanceof PomponHat || stack.getItem() instanceof ChokerItem
                || stack.getItem() instanceof ThighHighs || stack.getItem() instanceof Pants
                || stack.getItem() instanceof Skirt || stack.getItem() instanceof ChokerAccessoryItem;
    }

    /**
     * Map the actual garment roots to the conventional humanoid mesh part names.
     * The skirt is a single waist bone, and choker accessories attach to the body.
     */
    public Map<ModelPart, String> animationParts() {
        ensureModels();
        Map<ModelPart, String> parts = new IdentityHashMap<>();
        parts.put(cap.Head, "head");
        parts.put(ushanka.Head, "head");
        parts.put(pomponHat.Head, "head");
        parts.put(choker.Body, "body");
        parts.put(upperwear.Body, "body");
        parts.put(upperwear.LeftArm, "left_arm");
        parts.put(upperwear.RightArm, "right_arm");
        parts.put(handWarmers.LeftArm, "left_arm");
        parts.put(handWarmers.RightArm, "right_arm");
        parts.put(pants.Body, "body");
        parts.put(pants.LeftLeg, "left_leg");
        parts.put(pants.RightLeg, "right_leg");
        parts.put(thighHighs.LeftLeg, "left_leg");
        parts.put(thighHighs.RightLeg, "right_leg");
        parts.put(skirt.main, "body");
        return parts;
    }
}
