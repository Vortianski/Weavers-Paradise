package xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import top.theillusivec4.curios.api.SlotContext;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.EpicFightClothingRenderer;
import xox.labvorty.weaversparadise.renderers.curio.ClothingCurioRenderer;
import xox.labvorty.weaversparadise.renderers.curio.HandWarmersCurioRenderer;
import xox.labvorty.weaversparadise.renderers.curio.PantsCurioRenderer;
import xox.labvorty.weaversparadise.renderers.curio.SkirtCurioRenderer;
import xox.labvorty.weaversparadise.renderers.curio.ThighHighsCurioRenderer;
import xox.labvorty.weaversparadise.renderers.curio.UpperwearCurioRenderer;

@Mixin(value = {
        ClothingCurioRenderer.class,
        HandWarmersCurioRenderer.class,
        PantsCurioRenderer.class,
        SkirtCurioRenderer.class,
        ThighHighsCurioRenderer.class,
        UpperwearCurioRenderer.class
}, remap = false)
public abstract class CurioClothingRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$renderAnimatedCurio(
            ItemStack stack, SlotContext slotContext, PoseStack pose, RenderLayerParent<?, ?> parent,
            MultiBufferSource buffers, int light, float limbSwing, float limbSwingAmount,
            float partialTick, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci
    ) {
        if (EpicFightClothingRenderer.renderCurio(stack, slotContext.entity())) {
            ci.cancel();
        }
    }
}
