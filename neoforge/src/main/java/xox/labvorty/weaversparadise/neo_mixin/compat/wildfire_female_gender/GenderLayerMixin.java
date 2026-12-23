package xox.labvorty.weaversparadise.neo_mixin.compat.wildfire_female_gender;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.wildfire.render.GenderLayer;
import com.wildfire.render.WildfireModelRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import oshi.util.tuples.Pair;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

import java.util.Locale;

@Mixin(GenderLayer.class)
public class GenderLayerMixin<T extends LivingEntity, M extends HumanoidModel<T>> {
    @Unique
    private WildfireModelRenderer.BreastModelBox weaversparadise$leftClothingBox, weaversparadise$rightClothingBox;

    @Shadow
    private static void renderBox(WildfireModelRenderer.ModelBox model, PoseStack matrixStack, VertexConsumer bufferIn, int light, int overlay, int color) {}

    @Inject(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("HEAD")
    )
    private void weaversparadise$render(
            @NotNull PoseStack matrixStack,
            @NotNull MultiBufferSource bufferSource,
            int light,
            @NotNull T entity,
            float limbAngle,
            float limbDistance,
            float partialTicks,
            float animationProgress,
            float headYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        weaversparadise$leftClothingBox = new WildfireModelRenderer.BreastModelBox(32, 32, 0, 1, -4.0F, 0.0F, 0.0F, 4, 5, 4, 0.0F, false);
        weaversparadise$rightClothingBox = new WildfireModelRenderer.BreastModelBox(32, 32, 0, 1, 0.0F, 0.0F, 0.0F, 4, 5, 4, 0.0F, true);
    }

    @Inject(
            method = "renderBreast",
            at = @At("HEAD")
    )
    private void weaversparadise$renderBreast(
            T entity,
            ItemStack armorStack,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            @Nullable RenderType renderType,
            int light,
            int overlay,
            float alpha,
            boolean left,
            boolean hasJacketLayer,
            CallbackInfo ci
    ) {
        VortyLibCurioUtilities.CurioMatch<Upperwear> match = VortyLibCurioUtilities.findFirstCurioOfType(entity, Upperwear.class);
        if (match != null) {
            if (match.stack().getItem() instanceof Upperwear) {
                weaversparadise$renderBreastModel(
                        left,
                        multiBufferSource,
                        poseStack,
                        match.stack(),
                        entity,
                        light
                );
            }
        }

        if (armorStack.getItem() instanceof Upperwear) {
            weaversparadise$renderBreastModel(
                    left,
                    multiBufferSource,
                    poseStack,
                    armorStack,
                    entity,
                    light
            );
        }
    }

    @Unique
    private void weaversparadise$renderBreastModel(
            boolean left,
            MultiBufferSource multiBufferSource,
            PoseStack poseStack,
            ItemStack itemStack,
            T livingEntity,
            int packedLight
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        int ticks = 0;
        if (minecraft.level != null) {
            ticks = (int)minecraft.level.getGameTime();
        }

        if (!(itemStack.getItem() instanceof Upperwear upperwear)) {
            return;
        }
        Upperwear.Type type = upperwear.getType();
        SingleSidedClothingData singleSidedClothingData = itemStack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (singleSidedClothingData == null) {
            return;
        }
        ClothingSideData sideData = singleSidedClothingData.side();
        if (sideData == null) {
            return;
        }

        Pair<Integer, Integer> fCO = RenderingUtilities.handleColor(
                sideData.dyeTypeOne(),
                sideData.colorPrimaryOne(),
                sideData.colorSecondaryOne(),
                sideData.lightValueOne(),
                livingEntity,
                packedLight,
                ticks
        );
        Pair<Integer, Integer> fCT = RenderingUtilities.handleColor(
                sideData.dyeTypeTwo(),
                sideData.colorPrimaryTwo(),
                sideData.colorSecondaryTwo(),
                sideData.lightValueTwo(),
                livingEntity,
                packedLight,
                ticks
        );

        String identifier;
        if (type.equals(Upperwear.Type.CROP_TOP_LONG_SLEEVED) || type.equals(Upperwear.Type.HOODIE)) {
            identifier = type.name().toLowerCase(Locale.ROOT) + (singleSidedClothingData.flag() ? "_sag" : "");
        } else if (type.equals(Upperwear.Type.SHIRT)) {
            identifier = type.name().toLowerCase(Locale.ROOT) + (singleSidedClothingData.flag() ? "_open" : "");
        } else {
            identifier = type.name().toLowerCase(Locale.ROOT);
        }
        ItemTexture itemTexture = TextureRegistry.find(
                identifier,
                sideData.stencil(),
                upperwear.getMaterial()
        );
        WildfireModelRenderer.BreastModelBox armor = left ? weaversparadise$leftClothingBox : weaversparadise$rightClothingBox;

        poseStack.pushPose();

        if (livingEntity instanceof AbstractClientPlayer player && player.isModelPartShown(PlayerModelPart.JACKET)) {
            poseStack.translate(0.0F, 0.0F, -0.015F);
            poseStack.scale(1.05F, 1.05F, 1.05F);
        }

        poseStack.translate(left ? 0.001F : -0.001F, 0.015F, -0.015F);
        poseStack.scale(1.05F, 1.0F, 1.0F);

        VertexConsumer vc1 = RenderingUtilities.parseVC(
                multiBufferSource,
                sideData.dyeTypeOne(),
                itemTexture.textureOne(),
                type.name().toLowerCase(Locale.ROOT),
                itemStack.isEnchanted()
        );
        renderBox(armor, poseStack, vc1, fCO.getB(), OverlayTexture.NO_OVERLAY, fCO.getA());

        if (itemTexture.renderType()) {
            VertexConsumer vc2 = RenderingUtilities.parseVC(
                    multiBufferSource,
                    sideData.dyeTypeTwo(),
                    itemTexture.textureTwo(),
                    type.name().toLowerCase(Locale.ROOT),
                    itemStack.isEnchanted()
            );
            renderBox(armor, poseStack, vc2, fCT.getB(), OverlayTexture.NO_OVERLAY, fCT.getA());
        }

        poseStack.popPose();
    }
}
