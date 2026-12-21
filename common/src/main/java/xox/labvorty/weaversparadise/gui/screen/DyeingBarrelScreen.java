package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.model.BlahajModel;
import xox.labvorty.weaversparadise.data.model.CapModel;
import xox.labvorty.weaversparadise.data.model.ChokerModel;
import xox.labvorty.weaversparadise.data.model.PantsModel;
import xox.labvorty.weaversparadise.data.model.PomponHatModel;
import xox.labvorty.weaversparadise.data.model.SkirtModel;
import xox.labvorty.weaversparadise.data.model.ThighHighsModel;
import xox.labvorty.weaversparadise.data.model.UpperWearModel;
import xox.labvorty.weaversparadise.data.model.UshankaModel;
import xox.labvorty.weaversparadise.data.registries.TextureRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemTexture;
import xox.labvorty.weaversparadise.gui.menu.DyeingBarrelMenu;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;
import xox.labvorty.weaversparadise.items.defined.Cap;
import xox.labvorty.weaversparadise.items.defined.Cape;
import xox.labvorty.weaversparadise.items.defined.HandWarmers;
import xox.labvorty.weaversparadise.items.defined.Pants;
import xox.labvorty.weaversparadise.items.defined.PomponHat;
import xox.labvorty.weaversparadise.items.defined.Skirt;
import xox.labvorty.weaversparadise.items.defined.ThighHighs;
import xox.labvorty.weaversparadise.items.defined.Upperwear;
import xox.labvorty.weaversparadise.items.defined.Ushanka;
import xox.labvorty.weaversparadise.items.misc.BlahajBlockItem;
import xox.labvorty.weaversparadise.mixin_helpers.PlayerModelAccessor;
import xox.labvorty.weaversparadise.renderers.model.BlahajModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.CapModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.ChokerModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.HandWarmersModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.PantsModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.PomponHatModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.SkirtModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.ThighHighsModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.UpperwearModelRenderer;
import xox.labvorty.weaversparadise.renderers.model.UshankaModelRenderer;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingData;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

public class DyeingBarrelScreen extends AbstractContainerScreen<DyeingBarrelMenu> {

    private static final ResourceLocation BACKGROUND = ResourceLocation.parse("weaversparadise:textures/screens/dyeing_screen.png");
    private static final ResourceLocation DISABLED_SLOT = ResourceLocation.parse("weaversparadise:textures/screens/nope.png");

    private final ThighHighsModel<?> thighHighsModel;
    private final UpperWearModel<?> upperWearModel;
    private final PantsModel<?> pantsModel;
    private final ChokerModel<?> chokerModel;
    private final SkirtModel<?> skirtModel;
    private final CapModel<?> capModel;
    private final UshankaModel<?> ushankaModel;
    private final PomponHatModel<?> pomponHatModel;
    private final BlahajModel<?> blahajModel;
    private final PlayerModel<?> playerModel;

    private float modelYaw = 180.0f;
    private boolean rotatingPreview;

    public DyeingBarrelScreen(DyeingBarrelMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 220;

        EntityModelSet models = Minecraft.getInstance().getEntityModels();
        this.thighHighsModel = new ThighHighsModel<>(models.bakeLayer(ThighHighsModel.LAYER_LOCATION));
        this.upperWearModel = new UpperWearModel<>(models.bakeLayer(UpperWearModel.LAYER_LOCATION));
        this.pantsModel = new PantsModel<>(models.bakeLayer(PantsModel.LAYER_LOCATION));
        this.chokerModel = new ChokerModel<>(models.bakeLayer(ChokerModel.LAYER_LOCATION));
        this.skirtModel = new SkirtModel<>(models.bakeLayer(SkirtModel.LAYER_LOCATION));
        this.capModel = new CapModel<>(models.bakeLayer(CapModel.LAYER_LOCATION));
        this.ushankaModel = new UshankaModel<>(models.bakeLayer(UshankaModel.LAYER_LOCATION));
        this.pomponHatModel = new PomponHatModel<>(models.bakeLayer(PomponHatModel.LAYER_LOCATION));
        this.blahajModel = new BlahajModel<>(models.bakeLayer(BlahajModel.LAYER_LOCATION));
        this.playerModel = new PlayerModel<>(models.bakeLayer(ModelLayers.PLAYER), false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderPreview(graphics);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        graphics.blit(BACKGROUND, leftPos - 1, topPos - 7, 0, 0, 178, 227, 178, 227);

        ItemStack input = menu.getMachineItem(0);
        if (input.has(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get())) {
            graphics.blit(DISABLED_SLOT, leftPos + 126, topPos + 87, 0, 0, 16, 16, 16, 16);
            graphics.blit(DISABLED_SLOT, leftPos + 148, topPos + 87, 0, 0, 16, 16, 16, 16);
            graphics.blit(DISABLED_SLOT, leftPos + 137, topPos + 66, 0, 0, 16, 16, 16, 16);
        }

        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
    }

    private ItemStack getPreviewStack() {
        ItemStack result = menu.getMachineItem(1);
        return result.isEmpty() ? menu.getMachineItem(0) : result;
    }

    private void renderPreview(GuiGraphics graphics) {
        if (minecraft == null || minecraft.player == null || minecraft.level == null) {
            return;
        }

        ItemStack stack = getPreviewStack();
        if (stack.isEmpty()) {
            return;
        }

        graphics.flush();
        PoseStack pose = graphics.pose();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();

        if (stack.getItem() instanceof ThighHighs) {
            ThighHighsModelRenderer.render(buffers, pose, thighHighsModel, stack,
                    previewTransform(48, 87, 0), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof HandWarmers) {
            HandWarmersModelRenderer.renderGUI(buffers, pose, thighHighsModel, stack,
                    previewTransform(48, 87, 0), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Upperwear) {
            UpperwearModelRenderer.render(buffers, pose, upperWearModel, stack,
                    previewTransform(36, 88, 30), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Pants) {
            PantsModelRenderer.render(buffers, pose, pantsModel, stack,
                    previewTransform(36, 88, 20), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof ChokerItem) {
            ChokerModelRenderer.render(buffers, pose, chokerModel, stack,
                    previewTransform(48, 87, 30), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Skirt) {
            SkirtModelRenderer.render(buffers, pose, skirtModel, stack,
                    previewTransform(36, 88, 20), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Cap) {
            CapModelRenderer.render(buffers, pose, capModel, stack,
                    previewTransform(36, 87, 50), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Ushanka) {
            UshankaModelRenderer.render(buffers, pose, ushankaModel, stack,
                    previewTransform(36, 87, 50), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof PomponHat) {
            PomponHatModelRenderer.render(buffers, pose, pomponHatModel, stack,
                    previewTransform(36, 87, 50), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof BlahajBlockItem) {
            BlahajModelRenderer.render(buffers, pose, blahajModel, stack,
                    previewTransform(32, 87, 0), LightTexture.FULL_BRIGHT, minecraft.player);
        } else if (stack.getItem() instanceof Cape cape) {
            renderCape(pose, buffers, stack, cape);
        }

        buffers.endBatch();
    }

    private RenderingData previewTransform(float scale, int x, int y) {
        return new RenderingData(
                new Vector3f(-scale, scale, scale),
                new Vector3f(0, 0, 0),
                new Vector3f(leftPos + x, topPos + y, 50),
                new Vector3f(0, -modelYaw, 0)
        );
    }

    private void renderCape(PoseStack pose, MultiBufferSource buffers, ItemStack stack, Cape cape) {
        SingleSidedClothingData clothing = stack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        if (clothing == null || clothing.side() == null) {
            return;
        }

        ClothingSideData side = clothing.side();
        int ticks = (int) minecraft.level.getGameTime();
        Pair<Integer, Integer> first = RenderingUtilities.handleColor(
                side.dyeTypeOne(), side.colorPrimaryOne(), side.colorSecondaryOne(),
                side.lightValueOne(), minecraft.player, LightTexture.FULL_BRIGHT, ticks
        );
        Pair<Integer, Integer> second = RenderingUtilities.handleColor(
                side.dyeTypeTwo(), side.colorPrimaryTwo(), side.colorSecondaryTwo(),
                side.lightValueTwo(), minecraft.player, LightTexture.FULL_BRIGHT, ticks
        );

        ItemTexture texture = TextureRegistry.find("cape", side.stencil(), cape.getMaterial());

        pose.pushPose();
        pose.translate(leftPos + 88, topPos + 30, 50);
        pose.scale(36, 36, 36);
        pose.mulPose(Axis.YP.rotationDegrees(modelYaw));

        VertexConsumer firstLayer = RenderingUtilities.parseVC(buffers, side.dyeTypeOne(), texture.textureOne(), "cape");
        ((PlayerModelAccessor) playerModel).weaversparadise$getCloak().render(
                pose, firstLayer, first.getB(), OverlayTexture.NO_OVERLAY, first.getA()
        );

        if (texture.renderType()) {
            VertexConsumer secondLayer = RenderingUtilities.parseVC(buffers, side.dyeTypeTwo(), texture.textureTwo(), "cape");
            ((PlayerModelAccessor) playerModel).weaversparadise$getCloak().render(
                    pose, secondLayer, second.getB(), OverlayTexture.NO_OVERLAY, second.getA()
            );
        }

        pose.popPose();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && !getPreviewStack().isEmpty()
                && mouseX >= leftPos + 48 && mouseX < leftPos + 126
                && mouseY >= topPos - 7 && mouseY < topPos + 103) {
            rotatingPreview = true;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (button == 0 && rotatingPreview) {
            modelYaw += (float) dragX * 0.8f;
            return true;
        }

        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && rotatingPreview) {
            rotatingPreview = false;
            return true;
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }
}
