package xox.labvorty.weaversparadise.items.armor;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import xox.labvorty.weaversparadise.data.registries.ModelRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.CosplayProvider;
import xox.labvorty.weaversparadise.data.registries.utilities.ModelData;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderProvider;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;

import java.util.List;

public class RegistryCosmeticItem extends Item implements ModelReplacer {
    private final ResourceLocation modelId;

    public RegistryCosmeticItem(ResourceLocation modelId) {
        super(
                new Properties()
                        .stacksTo(1)
                        .rarity(Rarity.RARE)
        );
        this.modelId = modelId;
    }

    public ResourceLocation getModelId() {
        return modelId;
    }

    private CosplayProvider head() {
        return ModelRegistry.getHead(modelId);
    }

    private CosplayProvider body() {
        return ModelRegistry.getBody(modelId);
    }

    private CosplayProvider legs() {
        return ModelRegistry.getLegs(modelId);
    }

    private CosplayProvider boots() {
        return ModelRegistry.getBoots(modelId);
    }
    
    private ModelData modelData(LivingEntity entity, HumanoidModel<?> parent) {
        return new ModelData(entity, parent);
    }
    
    private RenderProvider renderProvider(ItemStack stack, int light, int overlay) {
        return new RenderProvider(stack, light, overlay);
    }
    
    @Override
    public HumanoidModel<?> headModel(LivingEntity entity, HumanoidModel<?> parent) {
        return head().modelFunction().apply(modelData(entity, parent));
    }
    
    @Override
    public HumanoidModel<?> bodyModel(LivingEntity entity, HumanoidModel<?> parent) {
        return body().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    public HumanoidModel<?> legModel(LivingEntity entity, HumanoidModel<?> parent) {
        return legs().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    public HumanoidModel<?> bootModel(LivingEntity entity, HumanoidModel<?> parent) {
        return boots().modelFunction().apply(modelData(entity, parent));
    }

    @Override
    public ResourceLocation headTexture() {
        return head().textureFunction().get();
    }

    @Override
    public ResourceLocation bodyTexture() {
        return body().textureFunction().get();
    }

    @Override
    public ResourceLocation legTexture() {
        return legs().textureFunction().get();
    }

    @Override
    public ResourceLocation bootTexture() {
        return boots().textureFunction().get();
    }

    @Override
    public RenderingData headData(ItemStack stack, int light, int overlay) {
        return head().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData bodyData(ItemStack stack, int light, int overlay) {
        return body().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData legData(ItemStack stack, int light, int overlay) {
        return legs().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData bootData(ItemStack stack, int light, int overlay) {
        return boots().renderingDataFunction().apply(renderProvider(stack, light, overlay));
    }
    
    @Override
    public RenderType headRenderType(ResourceLocation texture) {
        return head().renderTypeFunction().apply(texture);
    }
    
    @Override
    public RenderType bodyRenderType(ResourceLocation texture) {
        return body().renderTypeFunction().apply(texture);
    }

    @Override
    public RenderType legRenderType(ResourceLocation texture) {
        return legs().renderTypeFunction().apply(texture);
    }
    
    @Override
    public RenderType bootRenderType(ResourceLocation texture) {
        return boots().renderTypeFunction().apply(texture);
    }

    @Override
    public boolean renderAdditionalHead() {
        return head().shouldRenderAdditional();
    }

    @Override
    public boolean renderAdditionalBody() {
        return body().shouldRenderAdditional();
    }

    @Override
    public boolean renderAdditionalLegs() {
        return legs().shouldRenderAdditional();
    }

    @Override
    public boolean renderAdditionalBoots() {
        return boots().shouldRenderAdditional();
    }
    
    @Override
    public HumanoidModel<?> additionalHeadModel(LivingEntity entity, HumanoidModel<?> parent) {
        return head().additionalModelFunction().apply(modelData(entity, parent));
    }
    
    @Override
    public HumanoidModel<?> additionalBodyModel(LivingEntity entity, HumanoidModel<?> parent) {
        return body().additionalModelFunction().apply(modelData(entity, parent));
    }
    
    @Override
    public HumanoidModel<?> additionalLegModel(LivingEntity entity, HumanoidModel<?> parent) {
        return legs().additionalModelFunction().apply(modelData(entity, parent));
    }
    
    @Override
    public HumanoidModel<?> additionalBootModel(LivingEntity entity, HumanoidModel<?> parent) {
        return boots().additionalModelFunction().apply(modelData(entity, parent));
    }

    @Override
    public ResourceLocation additionalHeadTexture() {
        return head().additionalTextureFunction().get();
    }

    @Override
    public ResourceLocation additionalBodyTexture() {
        return body().additionalTextureFunction().get();
    }

    @Override
    public ResourceLocation additionalLegTexture() {
        return legs().additionalTextureFunction().get();
    }

    @Override
    public ResourceLocation additionalBootTexture() {
        return boots().additionalTextureFunction().get();
    }

    @Override
    public RenderingData additionalHeadData(ItemStack stack, int light, int overlay) {
        return head().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData additionalBodyData(ItemStack stack, int light, int overlay) {
        return body().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData additionalLegData(ItemStack stack, int light, int overlay) {
        return legs().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderingData additionalBootData(ItemStack stack, int light, int overlay) {
        return boots().additionalRenderingDataFunction().apply(renderProvider(stack, light, overlay));
    }

    @Override
    public RenderType additionalHeadRenderType(ResourceLocation texture) {
        return head().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    public RenderType additionalBodyRenderType(ResourceLocation texture) {
        return body().additionalRenderTypeFunction().apply(texture);
    }
    
    @Override
    public RenderType additionalLegRenderType(ResourceLocation texture) {
        return legs().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    public RenderType additionalBootRenderType(ResourceLocation texture) {
        return boots().additionalRenderTypeFunction().apply(texture);
    }

    @Override
    public ResourceLocation modelId() {
        return modelId;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, tooltipContext, list, tooltipFlag);
        list.add(Component.translatable("weaversparadise.tooltip.armor_cosmetics").withStyle(style -> style.withColor(ChatFormatting.GRAY)));
    }
}