package xox.labvorty.weaversparadise.mixins.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.items.armor.CosmeticPartItem;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {
    @WrapMethod(method = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V")
    private void weaversparadise$renderCosmeticPart(
            ItemStack stack,
            ItemDisplayContext context,
            boolean leftHand,
            PoseStack poseStack,
            MultiBufferSource buffers,
            int light,
            int overlay,
            BakedModel model,
            Operation<Void> original
    ) {
        if (context != ItemDisplayContext.GUI
                && stack.getItem() instanceof CosmeticPartItem part
                && stack.is(CosmeticRegistry.partItem(part.slot()))) {
            Item parent = weaversparadise$getParentItem(stack, part);
            ItemRenderer renderer = (ItemRenderer) (Object) this;
            model = renderer.getModel(parent.getDefaultInstance(), null, null, 0);
        }

        original.call(stack, context, leftHand, poseStack, buffers, light, overlay, model);
    }

    @Unique
    private Item weaversparadise$getParentItem(ItemStack stack, CosmeticPartItem part) {
        ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());

        if (CosmeticRegistry.hasPart(source, part.slot()) && CosmeticRegistry.iconIndex(source) <= 13) {
            Item parent = BuiltInRegistries.ITEM.get(CosmeticRegistry.itemId(source));
            if (parent instanceof RegistryCosmeticItem cosmetic && source.equals(cosmetic.getModelId())) {
                return parent;
            }
        }

        return WeaversParadiseItems.CUSTOM_ARMOR_COSMETICS.get();
    }
}
