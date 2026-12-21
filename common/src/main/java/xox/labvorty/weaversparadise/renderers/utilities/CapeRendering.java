package xox.labvorty.weaversparadise.renderers.utilities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.items.defined.Cape;

import java.util.function.Function;

public final class CapeRendering {
    private static Function<LivingEntity, ItemStack> capeFinder = entity -> ItemStack.EMPTY;

    public static void setCapeFinder(Function<LivingEntity, ItemStack> finder) {
        capeFinder = finder;
    }

    public static ItemStack findCape(LivingEntity entity) {
        ItemStack chest = entity.getItemBySlot(EquipmentSlot.CHEST);
        return chest.getItem() instanceof Cape ? chest : capeFinder.apply(entity);
    }

    public static boolean render(ItemStack stack, LivingEntity entity, PoseStack pose,
                                 MultiBufferSource buffers, int packedLight, boolean glint, CapeModel model) {
        if (!(stack.getItem() instanceof Cape cape)) {
            return false;
        }

        SingleSidedClothingData clothing = stack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (clothing == null || clothing.side() == null) {
            return false;
        }

        ClothingSideData side = clothing.side();
        ItemTexture texture = TextureRegistry.find("cape", side.stencil(), cape.getMaterial());
        if (texture == null) {
            return false;
        }

        int ticks = (int) entity.level().getGameTime();
        Pair<Integer, Integer> first = RenderingUtilities.handleColor(
                side.dyeTypeOne(), side.colorPrimaryOne(), side.colorSecondaryOne(),
                side.lightValueOne(), entity, packedLight, ticks
        );

        VertexConsumer consumer = RenderingUtilities.parseVC(buffers, side.dyeTypeOne(), texture.textureOne(), "cape", glint);
        model.render(pose, consumer, first.getB(), OverlayTexture.NO_OVERLAY, first.getA());

        if (texture.renderType()) {
            Pair<Integer, Integer> second = RenderingUtilities.handleColor(
                    side.dyeTypeTwo(), side.colorPrimaryTwo(), side.colorSecondaryTwo(),
                    side.lightValueTwo(), entity, packedLight, ticks
            );

            consumer = RenderingUtilities.parseVC(buffers, side.dyeTypeTwo(), texture.textureTwo(), "cape", glint);
            model.render(pose, consumer, second.getB(), OverlayTexture.NO_OVERLAY, second.getA());
        }

        return true;
    }

    @FunctionalInterface
    public interface CapeModel {
        void render(PoseStack pose, VertexConsumer consumer, int light, int overlay, int color);
    }
}
