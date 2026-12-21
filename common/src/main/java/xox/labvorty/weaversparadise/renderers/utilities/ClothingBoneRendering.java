package xox.labvorty.weaversparadise.renderers.utilities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import xox.labvorty.weaversparadise.data.config.WeaversConfig;

public final class ClothingBoneRendering {
    private static final float SKIN_LAYER_SCALE = 1.05F;

    private static float compatibilityScale(boolean wornPlayer) {
        return wornPlayer && WeaversConfig.skinLayers.getAsBoolean() ? SKIN_LAYER_SCALE : 1.0F;
    }

    public static void scaleAroundPivot(ModelPart bone, PoseStack pose, RenderingData data, LivingEntity entity) {
        float compatibility = compatibilityScale(data.worn() && entity instanceof Player);

        scaleAroundPivot(
                bone,
                pose,
                data.scale().x * compatibility,
                data.scale().y * compatibility,
                data.scale().z * compatibility
        );
    }

    private static void scaleAroundPivot(ModelPart bone, PoseStack pose, float scaleX, float scaleY, float scaleZ) {
        float pivotX = bone.x / 16.0F;
        float pivotY = bone.y / 16.0F;
        float pivotZ = bone.z / 16.0F;

        pose.translate(pivotX, pivotY, pivotZ);
        pose.scale(scaleX, scaleY, scaleZ);
        pose.translate(-pivotX, -pivotY, -pivotZ);
    }

    public static void render(ModelPart bone, PoseStack pose, VertexConsumer consumer,
                              int light, int overlay, int color, RenderingData data, LivingEntity entity) {
        render(bone, pose, consumer, light, overlay, color, data.worn() && entity instanceof Player);
    }

    public static void render(ModelPart bone, PoseStack pose, VertexConsumer consumer,
                              int light, int overlay, int color, boolean wornPlayer) {
        float scale = compatibilityScale(wornPlayer);
        if (scale == 1.0F) {
            bone.render(pose, consumer, light, overlay, color);
            return;
        }

        pose.pushPose();
        try {
            scaleAroundPivot(bone, pose, scale, scale, scale);
            bone.render(pose, consumer, light, overlay, color);
        } finally {
            pose.popPose();
        }
    }
}
