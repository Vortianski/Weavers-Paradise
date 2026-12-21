package xox.labvorty.weaversparadise.neoforge.compat.punchy;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import punchy.api.PunchyApi;
import punchy.config.PunchyConfig;
import xox.labvorty.weaversparadise.renderers.model.WornClothingRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.AnimatedClothingEquipment;

public final class PunchyClothingCompat {
    private static final WornClothingRenderer CLOTHING = new WornClothingRenderer();

    public static void register() {
        // The API is optional and drawOnArm requires Punchy 3.2.
        try {
            if (PunchyApi.version() < 3 || !PunchyApi.supports("draw_on_arm")) {
                return;
            }
        } catch (NoSuchMethodError | NoClassDefFoundError ignored) {
            // Older Punchy releases do not expose this callback.
            return;
        }

        PunchyApi.drawOnArm("weaversparadise/clothing", context -> {
            if (!PunchyConfig.renderArmorArmsFP()) {
                return;
            }
            if (!(context.player() instanceof AbstractClientPlayer player)
                    || !(context.armPart() instanceof ModelPart armPart)
                    || !(context.poseStack() instanceof PoseStack pose)
                    || !(context.sink() instanceof MultiBufferSource buffers)) return;

            HumanoidArm arm = context.leftArm() ? HumanoidArm.LEFT : HumanoidArm.RIGHT;

            for (ItemStack stack : AnimatedClothingEquipment.collect(player, true)) {
                CLOTHING.renderArm(stack, armPart, arm, context.slim(), pose, buffers, context.light(), player);
            }
        });
    }
}
