
package xox.labvorty.weaversparadise.data.tooltip_components.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public record QualityClientTooltipComponent(int quality) implements ClientTooltipComponent {
    private static final ResourceLocation STAR_FULL = ResourceLocation.parse("weaversparadise:textures/misc/star_full.png");
    private static final ResourceLocation STAR_HALF = ResourceLocation.parse("weaversparadise:textures/misc/star_half.png");
    private static final ResourceLocation STAR_EMPTY = ResourceLocation.parse("weaversparadise:textures/misc/star_empty.png");

    @Override
    public int getHeight() {
        return 10;
    }

    @Override
    public int getWidth(@NotNull Font font) {
        return 45;
    }

    @Override
    public void renderImage(@NotNull Font font, int x, int y, @NotNull GuiGraphics guiGraphics) {
        RenderSystem.enableBlend();

        for (int i = 0; i < 5; i++) {
            int requiredQuality = (i + 1) * 2;
            ResourceLocation texture = quality >= requiredQuality ? STAR_FULL : quality == requiredQuality - 1 ? STAR_HALF : STAR_EMPTY;
            guiGraphics.blit(texture, x + i * 9, y, 0, 0, 8, 8, 8, 8);
        }

        RenderSystem.disableBlend();
    }
}
