package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xox.labvorty.weaversparadise.gui.menu.SpinningJennyMenu;

public class SpinningJennyScreen extends AbstractContainerScreen<SpinningJennyMenu> {

    private static final ResourceLocation BACKGROUND = ResourceLocation.parse("weaversparadise:textures/screens/string_ui.png");
    private static final ResourceLocation ARROW_FULL = ResourceLocation.parse("weaversparadise:textures/screens/arrow_full.png");
    private static final ResourceLocation ARROW_EMPTY = ResourceLocation.parse("weaversparadise:textures/screens/arrow_empty.png");

    public SpinningJennyScreen(SpinningJennyMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 240;
        this.imageHeight = 216;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        float progress = menu.duration() > 0
                ? Math.clamp((float) menu.progress() / menu.duration(), 0.0f, 1.0f)
                : 0.0f;
        int remaining = (int) (31 * (1.0f - progress));

        graphics.blit(BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight, 240, 216);
        graphics.blit(ARROW_FULL, leftPos + 152, topPos + 88, 0, 0, 31, 20, 31, 20);
        if (remaining > 0) {
            graphics.blit(ARROW_EMPTY, leftPos + 152, topPos + 88, 0, 0, remaining, 20, 31, 20);
        }

        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
    }
}
