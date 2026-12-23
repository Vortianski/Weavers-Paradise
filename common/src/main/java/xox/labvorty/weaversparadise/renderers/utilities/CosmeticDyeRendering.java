package xox.labvorty.weaversparadise.renderers.utilities;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderData;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderProvider;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;

import java.util.ArrayList;
import java.util.List;

public class CosmeticDyeRendering {
    public static List<ModelReplacer.RenderPass> singleSided(RenderProvider provider, String type, String material) {
        SingleSidedClothingData data = provider.itemStack().get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (data == null || data.side() == null) return List.of();
        ItemTexture texture = TextureRegistry.find(type, data.side().stencil(), material);
        return singleSided(provider, type, texture);
    }

    public static List<ModelReplacer.RenderPass> singleSided(RenderProvider provider, String type, ItemTexture texture) {
        SingleSidedClothingData data = provider.itemStack().get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (data == null || data.side() == null || texture == null) return List.of();

        ClothingSideData side = data.side();
        List<ModelReplacer.RenderPass> passes = new ArrayList<>();
        passes.add(pass(provider, type, texture.textureOne(), side.dyeTypeOne(),
                side.colorPrimaryOne(), side.colorSecondaryOne(), side.lightValueOne()));
        if (texture.renderType()) {
            passes.add(pass(provider, type, texture.textureTwo(), side.dyeTypeTwo(),
                    side.colorPrimaryTwo(), side.colorSecondaryTwo(), side.lightValueTwo()));
        }
        return passes;
    }

    public static ModelReplacer.RenderPass pass(RenderProvider provider, String type, ResourceLocation texture,
                                                 String dyeType, int primary, int secondary, int lightValue) {
        LivingEntity entity = provider.livingEntity();
        int ticks = entity == null ? 0 : (int) entity.level().getGameTime();
        Pair<Integer, Integer> color = entity == null
                ? new Pair<>(primary, provider.packedLight())
                : RenderingUtilities.handleColor(dyeType, primary, secondary, lightValue,
                        entity, provider.packedLight(), ticks);
        if (texture == null || texture.getPath().isBlank()) {
            texture = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png");
        }
        RenderType renderType = DyeTypeRegistry.get(dyeType).renderParser().apply(new RenderData(dyeType, type, texture));
        return new ModelReplacer.RenderPass(renderType,
                new ModelReplacer.RenderingData(color.getA(), color.getB(), provider.packedOverlay()));
    }
}
