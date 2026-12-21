package xox.labvorty.weaversparadise.neoforge.compat.epic_fight;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.renderers.model.WornClothingRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.AnimatedClothingEquipment;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.api.client.model.transformer.HumanoidModelBaker;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.math.OpenMatrix4f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class EpicFightClothingRenderer {
    private static final WornClothingRenderer CLOTHING = new WornClothingRenderer();
    private static final Map<ModelPart, Map<Scale, SkinnedMesh>> MESHES = new IdentityHashMap<>();
    private static final ThreadLocal<Frame> FRAME = new ThreadLocal<>();
    private static final ThreadLocal<LivingEntity> FIRST_PERSON = new ThreadLocal<>();
    private static final ThreadLocal<LayerPass> LAYER_PASS = new ThreadLocal<>();

    private static EntityModelSet modelSet;
    private static PlayerModel<?> bindModel;

    public static void firstPerson(LivingEntity entity, Runnable action) {
        LivingEntity previous = FIRST_PERSON.get();
        FIRST_PERSON.set(entity);
        try {
            action.run();
        } finally {
            if (previous == null) FIRST_PERSON.remove();
            else FIRST_PERSON.set(previous);
        }
    }

    public static boolean isLayerPass(LivingEntity entity) {
        LayerPass pass = LAYER_PASS.get();
        return pass != null && pass.entity() == entity;
    }

    /**
     * Render armor once and route the actual Curios callbacks to the animated mesh.
     * The Curios callback may already be inside Epic Fight's rigid root transform,
     * so keep a copy of the original animated layer pose.
     */
    public static void renderLayers(LivingEntity entity, PoseStack pose, MultiBufferSource buffers,
                                    int light, Armature armature, OpenMatrix4f[] matrices, Runnable action) {
        if (FIRST_PERSON.get() == entity || !(entity instanceof Player) || entity.isSpectator()
                || armature == null || matrices == null || matrices.length == 0) {
            action.run();
            return;
        }

        PoseStack animatedPose = new PoseStack();
        animatedPose.last().pose().set(pose.last().pose());
        animatedPose.last().normal().set(pose.last().normal());

        LayerPass previous = LAYER_PASS.get();
        LayerPass pass = new LayerPass(entity, animatedPose, buffers, light, armature, matrices);
        LAYER_PASS.set(pass);
        try {
            List<ItemStack> armor = new ArrayList<>();
            for (ItemStack stack : entity.getArmorSlots()) {
                if (WornClothingRenderer.isClothing(stack)) armor.add(stack);
            }
            renderStacks(entity, animatedPose, buffers, light, armature, matrices, armor, false);
            action.run();
        } finally {
            if (previous == null) LAYER_PASS.remove();
            else LAYER_PASS.set(previous);
        }
    }

    public static boolean renderCurio(ItemStack stack, LivingEntity entity) {
        if (!WornClothingRenderer.isClothing(stack)) {
            return false;
        }

        // First person is already handled by the wearable layer's arms-only pass.
        if (FIRST_PERSON.get() == entity) {
            return true;
        }

        LayerPass pass = LAYER_PASS.get();
        if (pass == null || pass.entity() != entity) {
            return false;
        }

        // Curios decides which cosmetic or functional stack is actually visible.
        // Draw only that stack, rather than collecting every equipped accessory.
        renderStacks(entity, pass.pose(), pass.buffers(), pass.light(), pass.armature(),
                pass.matrices(), List.of(stack), false);
        return true;
    }

    private record LayerPass(LivingEntity entity, PoseStack pose, MultiBufferSource buffers,
                             int light, Armature armature, OpenMatrix4f[] matrices) {}

    private static void ensureModels() {
        EntityModelSet current = Minecraft.getInstance().getEntityModels();
        if (modelSet == current) {
            return;
        }
        modelSet = current;
        bindModel = new PlayerModel<>(current.bakeLayer(ModelLayers.PLAYER), false);
        // Old parts no longer belong to the current resource-reloaded model set.
        MESHES.clear();
    }

    /**
     * Run the existing clothing renderer in the bind pose. It chooses all original
     * material/stencil/dye passes; ModelPartMixin replaces just the geometry draw.
     */
    public static void render(LivingEntity entity, PoseStack pose, MultiBufferSource buffers,
                              int light, Armature armature, OpenMatrix4f[] matrices) {
        if (!(entity instanceof Player) || entity.isSpectator() || armature == null
                || matrices == null || matrices.length == 0 || FRAME.get() != null || isLayerPass(entity)) return;

        boolean armsOnly = FIRST_PERSON.get() == entity;
        List<ItemStack> stacks = AnimatedClothingEquipment.collect(entity, armsOnly);
        renderStacks(entity, pose, buffers, light, armature, matrices, stacks, armsOnly);
    }

    private static void renderStacks(LivingEntity entity, PoseStack pose, MultiBufferSource buffers,
                                     int light, Armature armature, OpenMatrix4f[] matrices,
                                     List<ItemStack> stacks, boolean armsOnly) {
        if (stacks.isEmpty() || FRAME.get() != null) {
            return;
        }
        ensureModels();

        Frame frame = new Frame(pose, buffers, armature, matrices, CLOTHING.animationParts(), armsOnly);
        FRAME.set(frame);
        try {
            for (ItemStack stack : stacks) {
                frame.accessory = stack.getItem() instanceof ChokerAccessoryItem;
                frame.capture.reset();

                // Separate vanilla-local pose: Epic Fight's armature already contains
                // the animated transform. Never apply the vanilla Euler pose a second time.
                CLOTHING.render(stack, bindModel, new PoseStack(), frame.capture, light, entity);
            }
        } finally {
            FRAME.remove();
        }
    }

    /**
     * Called only while a clothing pass is being collected. Rendering other mod/model
     * parts outside the scope is not intercepted.
     */
    public static boolean drawBone(ModelPart part, PoseStack localPose, int light, int overlay, int color) {
        Frame frame = FRAME.get();
        if (frame == null || frame.drawing) {
            return false;
        }

        String name = frame.parts.get(part);
        if (name == null && frame.accessory) name = "body";
        if (name == null) {
            return false;
        }

        List<RenderType> renderTypes = frame.capture.finishPass();
        if (!part.visible || (frame.armsOnly && !name.equals("left_arm") && !name.equals("right_arm"))) {
            return true;
        }

        final String boneName = name;
        frame.drawing = true;
        try {
            // The common renderer scales around the individual bone pivot. Bake
            // that scale into the bone mesh rather than scaling the animated player.
            Vector3f scale = localPose.last().pose().getScale(new Vector3f());
            Scale key = new Scale(scale.x, scale.y, scale.z);
            SkinnedMesh mesh = MESHES.computeIfAbsent(part, ignored -> new HashMap<>())
                    .computeIfAbsent(key, value -> bake(part, boneName, value));
            float alpha = (color >>> 24 & 255) / 255.0F;
            float red = (color >>> 16 & 255) / 255.0F;
            float green = (color >>> 8 & 255) / 255.0F;
            float blue = (color & 255) / 255.0F;
            for (RenderType renderType : renderTypes) {
                mesh.draw(frame.pose, frame.buffers, renderType, Mesh.DrawingFunction.NEW_ENTITY,
                        light, red, green, blue, alpha, overlay, frame.armature, frame.matrices);
            }
        } finally {
            frame.drawing = false;
        }
        return true;
    }

    /*
     * Reuse Epic Fight's armor transformer. Each mesh contains just one real garment
     * root, attached to its matching humanoid part; the other parts are empty. This
     * gives its arm/leg cubes the same elbow/knee skinning as Epic Fight armor.
     */
    private static SkinnedMesh bake(ModelPart part, String boneName, Scale scale) {
        Map<String, ModelPart> children = new HashMap<>();
        for (String name : List.of("head", "hat", "body", "left_arm", "right_arm", "left_leg", "right_leg")) {
            children.put(name, name.equals(boneName) ? part : new ModelPart(List.of(), Map.of()));
        }
        var originalPose = part.storePose();
        float sx = part.xScale;
        float sy = part.yScale;
        float sz = part.zScale;
        boolean visible = part.visible;

        try {
            part.xScale *= scale.x();
            part.yScale *= scale.y();
            part.zScale *= scale.z();
            HumanoidModel<?> input = new HumanoidModel<>(new ModelPart(List.of(), children));
            return HumanoidModelBaker.VANILLA_TRANSFORMER.transformArmorModel(input);
        } finally {
            part.loadPose(originalPose);
            part.xScale = sx;
            part.yScale = sy;
            part.zScale = sz;
            part.visible = visible;
        }
    }

    private record Scale(float x, float y, float z) {}

    private static final class Frame {
        private final PoseStack pose;
        private final MultiBufferSource buffers;
        private final Armature armature;
        private final OpenMatrix4f[] matrices;
        private final Map<ModelPart, String> parts;
        private final boolean armsOnly;
        private final CaptureBuffers capture = new CaptureBuffers();
        private boolean accessory;
        private boolean drawing;

        private Frame(PoseStack pose, MultiBufferSource buffers, Armature armature,
                      OpenMatrix4f[] matrices, Map<ModelPart, String> parts, boolean armsOnly) {
            this.pose = pose;
            this.buffers = buffers;
            this.armature = armature;
            this.matrices = matrices;
            this.parts = parts;
            this.armsOnly = armsOnly;
        }
    }

    /**
     * The vanilla garment renderers request each texture/shader and (if enchanted)
     * the glint buffer before rendering a bone. Record the render types without
     * sending the original unskinned vertices to the real buffer source.
     * Multiple bones may deliberately reuse the same material pass.
     */
    private static final class CaptureBuffers implements MultiBufferSource {
        private final Set<RenderType> types = new LinkedHashSet<>();
        private boolean consumed;

        @Override
        public VertexConsumer getBuffer(RenderType type) {
            if (consumed) {
                types.clear();
                consumed = false;
            }
            types.add(type);
            return new EmptyConsumer();
        }

        private List<RenderType> finishPass() {
            consumed = true;
            return new ArrayList<>(types);
        }

        private void reset() {
            consumed = false;
            types.clear();
        }
    }

    private static final class EmptyConsumer implements VertexConsumer {
        @Override public VertexConsumer addVertex(float x, float y, float z) { return this; }
        @Override public VertexConsumer setColor(int r, int g, int b, int a) { return this; }
        @Override public VertexConsumer setUv(float u, float v) { return this; }
        @Override public VertexConsumer setUv1(int u, int v) { return this; }
        @Override public VertexConsumer setUv2(int u, int v) { return this; }
        @Override public VertexConsumer setNormal(float x, float y, float z) { return this; }
    }
}
