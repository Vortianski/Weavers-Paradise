package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xox.labvorty.weaversparadise.gui.menu.DyemakingMenu;

public class DyemakingScreen extends WorkstationScreen<DyemakingMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/screens/dyemaking_ui.png"
    );

    public DyemakingScreen(DyemakingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 187, 105, 8);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);

        RenderSystem.disableBlend();
        graphics.fill(leftPos + 17, topPos + 64, leftPos + 69, topPos + 71, menu.primaryColor());
        graphics.fill(leftPos + 107, topPos + 64, leftPos + 159, topPos + 71, menu.secondaryColor());
    }
}
