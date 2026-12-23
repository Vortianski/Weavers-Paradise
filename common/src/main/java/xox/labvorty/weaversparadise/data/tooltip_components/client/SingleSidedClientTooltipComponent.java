package xox.labvorty.weaversparadise.data.tooltip_components.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeTooltipData;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeType;

import java.util.ArrayList;
import java.util.List;

public class SingleSidedClientTooltipComponent implements ClientTooltipComponent {
    private static final ResourceLocation STAR_FULL = ResourceLocation.parse("weaversparadise:textures/misc/star_full.png");
    private static final ResourceLocation STAR_HALF = ResourceLocation.parse("weaversparadise:textures/misc/star_half.png");
    private static final ResourceLocation STAR_EMPTY = ResourceLocation.parse("weaversparadise:textures/misc/star_empty.png");
    private static final int STAR_ROW_HEIGHT = 9;
    private static final int STAR_ROW_WIDTH = 45;
    private static final int DYE_ROW_HEIGHT = 10;
    private static final int ICON_SIZE = 8;
    private static final int TEXT_OFFSET = ICON_SIZE + 2;
    private static final int SHADOW_PADDING = 1;

    private final List<DyeTooltipEntry> entries = new ArrayList<>();
    private final int quality;

    public SingleSidedClientTooltipComponent(SingleSidedClothingData data, int quality) {
        this.quality = quality;
        ClothingSideData sideData = data.side();
        this.entries.add(
                new DyeTooltipEntry(
                        sideData.dyeTypeOne(),
                        sideData.colorPrimaryOne(),
                        sideData.colorSecondaryOne(),
                        sideData.lightValueOne()
                )
        );

        if (!sideData.stencil().equals("default")) {
            this.entries.add(
                    new DyeTooltipEntry(
                            sideData.dyeTypeTwo(),
                            sideData.colorPrimaryTwo(),
                            sideData.colorSecondaryTwo(),
                            sideData.lightValueTwo()
                    )
            );
        }
    }

    @Override
    public int getHeight() {
        return (quality >= 0 ? STAR_ROW_HEIGHT : 0) + entries.size() * DYE_ROW_HEIGHT;
    }

    @Override
    public int getWidth(Font font) {
        int max = quality >= 0 ? STAR_ROW_WIDTH : 0;
        for (DyeTooltipEntry entry : entries) {
            max = Math.max(max, TEXT_OFFSET + font.width(DyeTooltipData.parse(entry)) + SHADOW_PADDING);
        }

        return max;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        RenderSystem.enableBlend();

        if (quality >= 0) {
            for (int i = 0; i < 5; i++) {
                int requiredQuality = (i + 1) * 2;
                ResourceLocation texture = quality >= requiredQuality ? STAR_FULL : quality == requiredQuality - 1 ? STAR_HALF : STAR_EMPTY;
                guiGraphics.blit(texture, x + i * 9, y, 0, 0, 8, 8, 8, 8);
            }
        }

        int offset = quality >= 0 ? STAR_ROW_HEIGHT : 0;
        for (DyeTooltipEntry entry : entries) {
            DyeType dyeType = DyeTypeRegistry.get(entry.dyeType());
            dyeType.dyeIcon().renderScaled(guiGraphics, x, y + offset, ICON_SIZE, ICON_SIZE);
            guiGraphics.drawString(
                    font,
                    DyeTooltipData.parse(entry),
                    x + TEXT_OFFSET,
                    y + offset,
                    0xFFFFFF
            );

            offset += DYE_ROW_HEIGHT;
        }

        RenderSystem.disableBlend();
    }
}
