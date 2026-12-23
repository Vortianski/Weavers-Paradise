package xox.labvorty.weaversparadise.items.defined;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface ModelReplacer {
    static HumanoidModel<?> emptyModel() {
        return EmptyModelHolder.EMPTY;
    }

    HumanoidModel<?> headModel(LivingEntity livingEntity, HumanoidModel<?> parentModel);
    HumanoidModel<?> bodyModel(LivingEntity livingEntity, HumanoidModel<?> parentModel);
    HumanoidModel<?> legModel(LivingEntity livingEntity, HumanoidModel<?> parentModel);
    HumanoidModel<?> bootModel(LivingEntity livingEntity, HumanoidModel<?> parentModel);
    ResourceLocation headTexture();
    ResourceLocation bodyTexture();
    ResourceLocation legTexture();
    ResourceLocation bootTexture();
    RenderingData headData(ItemStack itemStack, int packedLight, int packedOverlay);
    RenderingData bodyData(ItemStack itemStack, int packedLight, int packedOverlay);
    RenderingData legData(ItemStack itemStack, int packedLight, int packedOverlay);
    RenderingData bootData(ItemStack itemStack, int packedLight, int packedOverlay);
    RenderType headRenderType(ResourceLocation resourceLocation);
    RenderType bodyRenderType(ResourceLocation resourceLocation);
    RenderType legRenderType(ResourceLocation resourceLocation);
    RenderType bootRenderType(ResourceLocation resourceLocation);

    default boolean renderAdditionalHead() {
        return false;
    }
    default boolean renderAdditionalBody() {
        return false;
    }
    default boolean renderAdditionalLegs() {
        return false;
    }
    default boolean renderAdditionalBoots() {
        return false;
    }
    default HumanoidModel<?> additionalHeadModel(LivingEntity livingEntity, HumanoidModel<?> parentModel){
        return emptyModel();
    };
    default HumanoidModel<?> additionalBodyModel(LivingEntity livingEntity, HumanoidModel<?> parentModel) {
        return emptyModel();
    };
    default HumanoidModel<?> additionalLegModel(LivingEntity livingEntity, HumanoidModel<?> parentModel) {
        return emptyModel();
    };
    default HumanoidModel<?> additionalBootModel(LivingEntity livingEntity, HumanoidModel<?> parentModel) {
        return emptyModel();
    };
    default ResourceLocation additionalHeadTexture() {
        return ResourceLocation.parse("");
    };
    default ResourceLocation additionalBodyTexture() {
        return ResourceLocation.parse("");
    };
    default ResourceLocation additionalLegTexture() {
        return ResourceLocation.parse("");
    };
    default ResourceLocation additionalBootTexture() {
        return ResourceLocation.parse("");
    };
    default RenderingData additionalHeadData(ItemStack itemStack, int packedLight, int packedOverlay) {
        return new RenderingData(-1, packedLight, packedOverlay);
    };
    default RenderingData additionalBodyData(ItemStack itemStack, int packedLight, int packedOverlay) {
        return new RenderingData(-1, packedLight, packedOverlay);
    };
    default RenderingData additionalLegData(ItemStack itemStack, int packedLight, int packedOverlay) {
        return new RenderingData(-1, packedLight, packedOverlay);
    };
    default RenderingData additionalBootData(ItemStack itemStack, int packedLight, int packedOverlay) {
        return new RenderingData(-1, packedLight, packedOverlay);
    };
    default RenderType additionalHeadRenderType(ResourceLocation resourceLocation) {
        return RenderType.entityTranslucent(resourceLocation);
    };
    default RenderType additionalBodyRenderType(ResourceLocation resourceLocation) {
        return RenderType.entityTranslucent(resourceLocation);
    };
    default RenderType additionalLegRenderType(ResourceLocation resourceLocation) {
        return RenderType.entityTranslucent(resourceLocation);
    };
    default RenderType additionalBootRenderType(ResourceLocation resourceLocation) {
        return RenderType.entityTranslucent(resourceLocation);
    };

    default HumanoidModel<?> modelForSlot(EquipmentSlot equipmentSlot, LivingEntity livingEntity, HumanoidModel<?> parentModel) {
        return switch (equipmentSlot) {
            case HEAD -> headModel(livingEntity, parentModel);
            case CHEST -> bodyModel(livingEntity, parentModel);
            case LEGS -> legModel(livingEntity, parentModel);
            case FEET -> bootModel(livingEntity, parentModel);
            default -> emptyModel();
        };
    }
    default ResourceLocation textureForSlot(EquipmentSlot equipmentSlot) {
        return switch (equipmentSlot) {
            case HEAD -> headTexture();
            case CHEST -> bodyTexture();
            case LEGS -> legTexture();
            case FEET -> bootTexture();
            default -> ResourceLocation.parse("");
        };
    }
    default RenderingData renderingDataForSlot(EquipmentSlot equipmentSlot, ItemStack itemStack, int packedLight, int packedOverlay) {
        return switch (equipmentSlot) {
            case HEAD -> headData(itemStack, packedLight, packedOverlay);
            case CHEST -> bodyData(itemStack, packedLight, packedOverlay);
            case LEGS -> legData(itemStack, packedLight, packedOverlay);
            case FEET -> bootData(itemStack, packedLight, packedOverlay);
            default -> new RenderingData(-1, packedLight, packedOverlay);
        };
    }
    default RenderType renderTypeForSlot(EquipmentSlot equipmentSlot, ResourceLocation resourceLocation) {
        return switch (equipmentSlot) {
            case HEAD -> headRenderType(resourceLocation);
            case CHEST -> bodyRenderType(resourceLocation);
            case LEGS -> legRenderType(resourceLocation);
            case FEET -> bootRenderType(resourceLocation);
            default -> RenderType.entityTranslucent(resourceLocation);
        };
    }
    default boolean shouldRenderAdditionalSlot(EquipmentSlot equipmentSlot) {
        return switch (equipmentSlot) {
            case HEAD -> renderAdditionalHead();
            case CHEST -> renderAdditionalBody();
            case LEGS -> renderAdditionalLegs();
            case FEET -> renderAdditionalBoots();
            default -> false;
        };
    }
    default HumanoidModel<?> additionalModelForSlot(EquipmentSlot equipmentSlot, LivingEntity livingEntity, HumanoidModel<?> parentModel) {
        return switch (equipmentSlot) {
            case HEAD -> additionalHeadModel(livingEntity, parentModel);
            case CHEST -> additionalBodyModel(livingEntity, parentModel);
            case LEGS -> additionalLegModel(livingEntity, parentModel);
            case FEET -> additionalBootModel(livingEntity, parentModel);
            default -> emptyModel();
        };
    }
    default ResourceLocation additionalTextureForSlot(EquipmentSlot equipmentSlot) {
        return switch (equipmentSlot) {
            case HEAD -> additionalHeadTexture();
            case CHEST -> additionalBodyTexture();
            case LEGS -> additionalLegTexture();
            case FEET -> additionalBootTexture();
            default -> ResourceLocation.parse("");
        };
    }
    default RenderingData additionalRenderingDataForSlot(EquipmentSlot equipmentSlot, ItemStack itemStack, int packedLight, int packedOverlay) {
        return switch (equipmentSlot) {
            case HEAD -> additionalHeadData(itemStack, packedLight, packedOverlay);
            case CHEST -> additionalBodyData(itemStack, packedLight, packedOverlay);
            case LEGS -> additionalLegData(itemStack, packedLight, packedOverlay);
            case FEET -> additionalBootData(itemStack, packedLight, packedOverlay);
            default -> new RenderingData(-1, packedLight, packedOverlay);
        };
    }
    
    default RenderType additionalRenderTypeForSlot(EquipmentSlot equipmentSlot, ResourceLocation resourceLocation) {
        return switch (equipmentSlot) {
            case HEAD -> additionalHeadRenderType(resourceLocation);
            case CHEST -> additionalBodyRenderType(resourceLocation);
            case LEGS -> additionalLegRenderType(resourceLocation);
            case FEET -> additionalBootRenderType(resourceLocation);
            default -> RenderType.entityTranslucent(resourceLocation);
        };
    }
    /**
     * Resolve all passes for a single part. The part is the cosmetic's own stack;
     * armor is the underlying armor stack, retained for legacy providers.
     */
    default List<RenderPass> renderPasses(EquipmentSlot slot, boolean additional, ItemStack part,
                                          ItemStack armor, LivingEntity entity, int light, int overlay) {
        ResourceLocation texture = additional ? additionalTextureForSlot(slot) : textureForSlot(slot);
        RenderType type = additional ? additionalRenderTypeForSlot(slot, texture) : renderTypeForSlot(slot, texture);
        RenderingData data = additional ? additionalRenderingDataForSlot(slot, armor, light, overlay)
                : renderingDataForSlot(slot, armor, light, overlay);
        return type == null || data == null ? List.of() : List.of(new RenderPass(type, data));
    }

    default ResourceLocation modelId() {
        return null;
    }

    class EmptyModelHolder {
        private static final HumanoidModel<?> EMPTY = new HumanoidModel<>(
                new ModelPart(
                        Collections.emptyList(),
                        Map.of(
                                "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())
                        )
                )
        );
    }

    record RenderingData(int color, int light, int overlay) {}

    record RenderPass(RenderType renderType, RenderingData data) {}
}
