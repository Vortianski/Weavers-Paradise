package xox.labvorty.weaversparadise.gui.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticPreview;
import xox.labvorty.weaversparadise.gui.menu.CosmeticStitchingMenu;

public class CosmeticStitchingScreen extends AbstractContainerScreen<CosmeticStitchingMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.parse("weaversparadise:textures/screens/cosmetic_stitching.png");
    private static final int PREVIEW_X = 62;
    private static final int PREVIEW_Y = 22;
    private static final int PREVIEW_SIZE = 100;

    private float yaw;
    private boolean rotating;

    public CosmeticStitchingScreen(CosmeticStitchingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 224;
        imageHeight = 226;
        inventoryLabelX = 31;
        inventoryLabelY = 132;
        titleLabelX = 8;
        titleLabelY = 6;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
        renderPreview(graphics);
    }

    private void renderPreview(GuiGraphics graphics) {
        if (minecraft == null || minecraft.player == null) return;

        LocalPlayer player = minecraft.player;
        float oldBody = player.yBodyRot;
        float oldBodyO = player.yBodyRotO;
        float oldYaw = player.getYRot();
        float oldYawO = player.yRotO;
        float oldPitch = player.getXRot();
        float oldPitchO = player.xRotO;
        float oldHead = player.yHeadRot;
        float oldHeadO = player.yHeadRotO;

        graphics.enableScissor(leftPos + PREVIEW_X, topPos + PREVIEW_Y,
                leftPos + PREVIEW_X + PREVIEW_SIZE, topPos + PREVIEW_Y + PREVIEW_SIZE);
        try {
            player.yBodyRot = 180.0F;
            player.yBodyRotO = 180.0F;
            player.setYRot(180.0F);
            player.yRotO = 180.0F;
            player.yHeadRot = 180.0F;
            player.yHeadRotO = 180.0F;
            player.setXRot(0.0F);
            player.xRotO = 0.0F;

            Quaternionf rotation = new Quaternionf().rotationZ((float) Math.PI).rotateY(yaw);
            CosmeticPreview.render(player, menu.preview(), () ->
                    InventoryScreen.renderEntityInInventory(
                            graphics, leftPos + PREVIEW_X + PREVIEW_SIZE / 2.0F,
                            topPos + PREVIEW_Y + PREVIEW_SIZE - 6, 43.0F,
                            new Vector3f(), rotation, new Quaternionf(), player));
        } finally {
            player.yBodyRot = oldBody;
            player.yBodyRotO = oldBodyO;
            player.setYRot(oldYaw);
            player.yRotO = oldYawO;
            player.yHeadRot = oldHead;
            player.yHeadRotO = oldHeadO;
            player.setXRot(oldPitch);
            player.xRotO = oldPitchO;
            graphics.disableScissor();
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= leftPos + PREVIEW_X
                && mouseX < leftPos + PREVIEW_X + PREVIEW_SIZE
                && mouseY >= topPos + PREVIEW_Y
                && mouseY < topPos + PREVIEW_Y + PREVIEW_SIZE) {
            rotating = true;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (button == 0 && rotating) {
            yaw += (float) dragX * 0.035F;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && rotating) {
            rotating = false;
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int i, int j) {
    }
}
