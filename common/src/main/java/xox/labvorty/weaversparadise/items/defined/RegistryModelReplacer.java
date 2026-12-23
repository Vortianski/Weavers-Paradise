package xox.labvorty.weaversparadise.items.defined;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.data.registries.ModelRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.CosplayProvider;
import xox.labvorty.weaversparadise.data.registries.utilities.ModelData;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderProvider;
import xox.labvorty.weaversparadise.items.armor.CosmeticPartItem;

import java.util.List;

public interface RegistryModelReplacer extends ModelReplacer {
    @Override
    ResourceLocation modelId();

    private CosplayProvider head() {
        return ModelRegistry.getHead(modelId());
    }

    private CosplayProvider body() {
        return ModelRegistry.getBody(modelId());
    }

    private CosplayProvider legs() {
        return ModelRegistry.getLegs(modelId());
    }

    private CosplayProvider boots() {
        return ModelRegistry.getBoots(modelId());
    }

    private ModelData modelData(LivingEntity entity, HumanoidModel<?> parent) {
        return new ModelData(entity, parent);
    }

    private RenderProvider renderProvider(ItemStack stack, int light, int overlay) {
        return new RenderProvider(stack, light, overlay);
    }

    @Override
    default HumanoidModel<?> headModel(LivingEntity entity, HumanoidModel<?> parent) {
        return head().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> bodyModel(LivingEntity entity, HumanoidModel<?> parent) {
        return body().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> legModel(LivingEntity entity, HumanoidModel<?> parent) {
        return legs().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> bootModel(LivingEntity entity, HumanoidModel<?> parent) {
        return boots().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    default ResourceLocation headTexture() {
        return head().textureFunction().get();
    }

    @Override
    default ResourceLocation bodyTexture() {
        return body().textureFunction().get();
    }

    @Override
    default ResourceLocation legTexture() {
        return legs().textureFunction().get();
    }

    @Override
    default ResourceLocation bootTexture() {
        return boots().textureFunction().get();
    }

    @Override
    default RenderingData headData(ItemStack stack, int light, int overlay) {
        return head().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData bodyData(ItemStack stack, int light, int overlay) {
        return body().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData legData(ItemStack stack, int light, int overlay) {
        return legs().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData bootData(ItemStack stack, int light, int overlay) {
        return boots().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderType headRenderType(ResourceLocation texture) {
        return head().renderTypeFunction().apply(texture);
    }

    @Override
    default RenderType bodyRenderType(ResourceLocation texture) {
        return body().renderTypeFunction().apply(texture);
    }

    @Override
    default RenderType legRenderType(ResourceLocation texture) {
        return legs().renderTypeFunction().apply(texture);
    }

    @Override
    default RenderType bootRenderType(ResourceLocation texture) {
        return boots().renderTypeFunction().apply(texture);
    }

    @Override
    default boolean renderAdditionalHead() {
        return head().shouldRenderAdditional();
    }

    @Override
    default boolean renderAdditionalBody() {
        return body().shouldRenderAdditional();
    }

    @Override
    default boolean renderAdditionalLegs() {
        return legs().shouldRenderAdditional();
    }

    @Override
    default boolean renderAdditionalBoots() {
        return boots().shouldRenderAdditional();
    }

    @Override
    default HumanoidModel<?> additionalHeadModel(LivingEntity entity, HumanoidModel<?> parent) {
        return head().additionalModelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> additionalBodyModel(LivingEntity entity, HumanoidModel<?> parent) {
        return body().additionalModelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> additionalLegModel(LivingEntity entity, HumanoidModel<?> parent) {
        return legs().additionalModelFunction().apply(modelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> additionalBootModel(LivingEntity entity, HumanoidModel<?> parent) {
        return boots().additionalModelFunction().apply(modelData(entity, parent));
    }

    @Override
    default ResourceLocation additionalHeadTexture() {
        return head().additionalTextureFunction().get();
    }

    @Override
    default ResourceLocation additionalBodyTexture() {
        return body().additionalTextureFunction().get();
    }

    @Override
    default ResourceLocation additionalLegTexture() {
        return legs().additionalTextureFunction().get();
    }

    @Override
    default ResourceLocation additionalBootTexture() {
        return boots().additionalTextureFunction().get();
    }

    @Override
    default RenderingData additionalHeadData(ItemStack stack, int light, int overlay) {
        return head().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData additionalBodyData(ItemStack stack, int light, int overlay) {
        return body().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData additionalLegData(ItemStack stack, int light, int overlay) {
        return legs().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderingData additionalBootData(ItemStack stack, int light, int overlay) {
        return boots().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    default RenderType additionalHeadRenderType(ResourceLocation texture) {
        return head().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    default RenderType additionalBodyRenderType(ResourceLocation texture) {
        return body().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    default RenderType additionalLegRenderType(ResourceLocation texture) {
        return legs().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    default RenderType additionalBootRenderType(ResourceLocation texture) {
        return boots().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    default HumanoidModel<?> modelForSlot(EquipmentSlot slot, LivingEntity entity, HumanoidModel<?> parent) {
        var model = ModelRegistry.getPartModel(modelId(), CosmeticSlot.of(slot, false));
        return model == null ? ModelReplacer.super.modelForSlot(slot, entity, parent)
                : model.apply(new ModelData(entity, parent));
    }

    @Override
    default HumanoidModel<?> additionalModelForSlot(EquipmentSlot slot, LivingEntity entity, HumanoidModel<?> parent) {
        var model = ModelRegistry.getPartModel(modelId(), CosmeticSlot.of(slot, true));
        return model == null ? ModelReplacer.super.additionalModelForSlot(slot, entity, parent)
                : model.apply(new ModelData(entity, parent));
    }

    @Override
    default boolean shouldRenderAdditionalSlot(EquipmentSlot slot) {
        return ModelRegistry.getPartModel(modelId(), CosmeticSlot.of(slot, true)) != null
                || ModelReplacer.super.shouldRenderAdditionalSlot(slot);
    }

    @Override
    default List<RenderPass> renderPasses(EquipmentSlot slot, boolean additional, ItemStack part,
                                          ItemStack armor, LivingEntity entity, int light, int overlay) {
        var provider = ModelRegistry.getRenderPasses(modelId(), CosmeticSlot.of(slot, additional));
        if (provider != null) {
            return List.copyOf(provider.apply(new RenderProvider(part, light, overlay, entity)));
        }
        // Per-part providers receive the selected part. Existing full-set providers still receive armor.
        ItemStack input = part.getItem() instanceof CosmeticPartItem ? part : armor;
        return ModelReplacer.super.renderPasses(slot, additional, part, input, entity, light, overlay);
    }

    record Source(ResourceLocation modelId) implements RegistryModelReplacer {}
}
