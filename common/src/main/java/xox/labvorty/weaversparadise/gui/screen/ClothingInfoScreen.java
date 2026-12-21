package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import oshi.util.tuples.Pair;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeTooltipData;
import xox.labvorty.weaversparadise.renderers.utilities.RenderingUtilities;

import java.util.ArrayList;
import java.util.List;

public class ClothingInfoScreen extends Screen {
    private static final int HEADER_HEIGHT = 33;
    private static final int FOOTER_HEIGHT = 40;

    private static final int PATCH_SIZE = 32;
    private static final int ROW_SPACING = 8;
    private static final int PATCH_GAP = 12;
    private static final int TEXT_PADDING = 8;

    private static final ResourceLocation PATCH_TEXTURE = ResourceLocation.withDefaultNamespace("textures/misc/white.png");

    private static final String PATCH_CLOTHING_TYPE = "example_patch";

    private final Screen lastScreen;
    private final List<Row> rows;

    private HeaderAndFooterLayout layout =
            new HeaderAndFooterLayout(
                    this,
                    HEADER_HEIGHT,
                    FOOTER_HEIGHT
            );

    private ClothingInfoScreen(
            Screen lastScreen,
            Component title,
            List<Row> rows
    ) {
        super(title);
        this.lastScreen = lastScreen;
        this.rows = rows;
    }

    public static ClothingInfoScreen forItem(Screen lastScreen, ItemStack stack) {
        List<Row> rows = new ArrayList<>();

        SingleSidedClothingData singleSided = stack.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());
        DoubleSidedClothingData doubleSided = stack.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());

        if (singleSided != null) {
            addSide(rows, null, singleSided.side());
        } else if (doubleSided != null) {
            addSide(rows, Component.translatable("weaversparadise.clothing_info.side_left"), doubleSided.left());
            addSide(rows, Component.translatable("weaversparadise.clothing_info.side_right"), doubleSided.right());
        }

        return new ClothingInfoScreen(
                lastScreen,
                Component.translatable("weaversparadise.clothing_info.title"),
                rows
        );
    }

    private static void addSide(List<Row> rows, @Nullable Component sideLabel, ClothingSideData side) {
        if (side == null) {
            return;
        }

        rows.add(Row.stencil(sideLabel, side.stencil()));

        DyeEntry partOne = new DyeEntry(
                side.dyeTypeOne(),
                side.colorPrimaryOne(),
                side.colorSecondaryOne(),
                side.lightValueOne()
        );

        DyeEntry partTwo = null;
        if (!"default".equals(side.stencil())) {
            partTwo = new DyeEntry(
                    side.dyeTypeTwo(),
                    side.colorPrimaryTwo(),
                    side.colorSecondaryTwo(),
                    side.lightValueTwo()
            );
        }

        rows.add(Row.dyes(null, partOne, partTwo));
    }

    @Override
    protected void init() {
        HeaderAndFooterLayout headerAndFooterLayout =
                new HeaderAndFooterLayout(
                        this,
                        HEADER_HEIGHT,
                        FOOTER_HEIGHT
                );

        headerAndFooterLayout.addTitleHeader(
                this.title,
                this.font
        );

        LinearLayout footer =
                headerAndFooterLayout.addToFooter(
                        LinearLayout.vertical()
                );

        footer.defaultCellSetting()
                .alignHorizontallyCenter();

        footer.addChild(
                Button.builder(
                                CommonComponents.GUI_DONE,
                                button -> this.onClose()
                        )
                        .width(200)
                        .build()
        );

        this.layout = headerAndFooterLayout;

        this.layout.visitWidgets(
                this::addRenderableWidget
        );

        this.repositionElements();
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
    }

    @Override
    public void render(
            @NotNull GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        super.render(
                guiGraphics,
                mouseX,
                mouseY,
                partialTick
        );

        this.renderRows(guiGraphics);
    }

    private void renderRows(GuiGraphics guiGraphics) {
        if (minecraft == null || minecraft.player == null || rows.isEmpty()) {
            return;
        }

        int contentWidth = 300;
        int contentHeight = 0;
        for (Row row : rows) {
            if (row.isStencil()) {
                contentWidth = Math.max(contentWidth, font.width(stencilLabel(row)));
                contentHeight += font.lineHeight + ROW_SPACING;
            } else if (row.isDyes()) {
                int rowWidth = dyeEntryWidth(row.partOne());
                if (row.partTwo() != null) {
                    rowWidth += PATCH_GAP + dyeEntryWidth(row.partTwo());
                }
                contentWidth = Math.max(contentWidth, rowWidth);
                contentHeight += PATCH_SIZE + ROW_SPACING;
            }
        }

        float scale = Math.min(1.0F, Math.min(
                Math.max(1, width - 16) / (float) contentWidth,
                Math.max(1, height - HEADER_HEIGHT - FOOTER_HEIGHT - 12) / (float) contentHeight
        ));

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate((width - contentWidth * scale) / 2.0F, HEADER_HEIGHT + 12, 0);
        guiGraphics.pose().scale(scale, scale, 1.0F);

        MultiBufferSource.BufferSource bufferSource = minecraft.renderBuffers().bufferSource();
        List<int[]> patchPositions = new ArrayList<>();
        int y = 0;

        for (Row row : rows) {
            if (row.isStencil()) {
                guiGraphics.drawString(font, stencilLabel(row), 0, y, 0xFFFFFF);
                y += font.lineHeight + ROW_SPACING;
            } else if (row.isDyes()) {
                renderDyeRow(guiGraphics, bufferSource, row, 0, y, patchPositions);
                y += PATCH_SIZE + ROW_SPACING;
            }
        }

        bufferSource.endBatch();

        for (int[] position : patchPositions) {
            renderPatchOutline(guiGraphics, position[0], position[1], PATCH_SIZE);
        }

        guiGraphics.pose().popPose();
    }

    private Component stencilLabel(Row row) {
        Component text = Component.translatableWithFallback(
                "weaversparadise.stencil." + row.stencilType(),
                "Stencil: " + row.stencilType()
        );

        return row.sideLabel() != null
                ? row.sideLabel().copy().append(" - ").append(text)
                : text;
    }

    private Component dyeName(DyeEntry entry) {
        return DyeTooltipData.parse(entry.dyeType(), entry.mainColor(), entry.secondaryColor(), entry.lightValue());
    }

    private int dyeEntryWidth(DyeEntry entry) {
        int textWidth = Math.max(
                font.width(dyeName(entry)),
                Math.max(
                        font.width(mainColorLabel(entry)),
                        font.width(secondaryColorLabel(entry))
                )
        );

        return PATCH_SIZE + TEXT_PADDING + textWidth;
    }

    private Component mainColorLabel(DyeEntry entry) {
        return Component.translatable("weaversparadise.clothing_info.main", hexOf(entry.mainColor()));
    }

    private Component secondaryColorLabel(DyeEntry entry) {
        return Component.translatable("weaversparadise.clothing_info.secondary", hexOf(entry.secondaryColor()));
    }

    private void renderDyeRow(
            GuiGraphics guiGraphics,
            MultiBufferSource.BufferSource bufferSource,
            Row row,
            int x,
            int y,
            List<int[]> patchPositions
    ) {
        int currentX = x;

        currentX = this.renderDyeEntry(
                guiGraphics,
                bufferSource,
                row.partOne(),
                currentX,
                y,
                patchPositions
        );

        if (row.partTwo() != null) {
            this.renderDyeEntry(
                    guiGraphics,
                    bufferSource,
                    row.partTwo(),
                    currentX + PATCH_GAP,
                    y,
                    patchPositions
            );
        }
    }

    private int renderDyeEntry(
            GuiGraphics guiGraphics,
            MultiBufferSource.BufferSource bufferSource,
            DyeEntry entry,
            int x,
            int y,
            List<int[]> patchPositions
    ) {
        int packedLight = LightTexture.pack(
                entry.lightValue(),
                entry.lightValue()
        );

        int ticks = minecraft != null && minecraft.level != null
                ? (int)minecraft.level.getGameTime()
                : 0;

        Pair<Integer, Integer> resolved = RenderingUtilities.handleColor(
                entry.dyeType(),
                entry.mainColor(),
                entry.secondaryColor(),
                entry.lightValue(),
                minecraft.player,
                packedLight,
                ticks
        );

        int finalColor = resolved.getA();
        int finalLight = resolved.getB();

        this.renderDyePatch(
                guiGraphics,
                bufferSource,
                entry.dyeType(),
                finalColor,
                finalLight,
                x,
                y,
                PATCH_SIZE
        );

        patchPositions.add(new int[]{x, y});

        int textX = x + PATCH_SIZE + TEXT_PADDING;

        Component dyeName = dyeName(entry);
        Component mainColor = mainColorLabel(entry);
        Component secondaryColor = secondaryColorLabel(entry);

        guiGraphics.drawString(font, dyeName, textX, y, 0xFFFFFF);
        guiGraphics.drawString(font, mainColor, textX, y + font.lineHeight + 2, entry.mainColor() | 0xFF000000);
        guiGraphics.drawString(font, secondaryColor, textX, y + (font.lineHeight + 2) * 2, entry.secondaryColor() | 0xFF000000);

        int textWidth = Math.max(font.width(dyeName), Math.max(font.width(mainColor), font.width(secondaryColor)));
        return textX + textWidth;
    }

    private void renderDyePatch(
            GuiGraphics guiGraphics,
            MultiBufferSource.BufferSource bufferSource,
            String dyeType,
            int color,
            int packedLight,
            int x,
            int y,
            int width
    ) {
        VertexConsumer vertexConsumer =
                RenderingUtilities.parseVC(
                        bufferSource,
                        dyeType,
                        PATCH_TEXTURE,
                        PATCH_CLOTHING_TYPE
                );

        Matrix4f matrix =
                guiGraphics.pose()
                        .last()
                        .pose();

        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;

        vertexConsumer.addVertex(
                        matrix,
                        x,
                        y + PATCH_SIZE,
                        0
                )
                .setColor(red, green, blue, alpha)
                .setUv(0.0F, 1.0F)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(0.0F, 0.0F, 1.0F);

        vertexConsumer.addVertex(
                        matrix,
                        x + width,
                        y + PATCH_SIZE,
                        0
                )
                .setColor(red, green, blue, alpha)
                .setUv(1.0F, 1.0F)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(0.0F, 0.0F, 1.0F);

        vertexConsumer.addVertex(
                        matrix,
                        x + width,
                        y,
                        0
                )
                .setColor(red, green, blue, alpha)
                .setUv(1.0F, 0.0F)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(0.0F, 0.0F, 1.0F);

        vertexConsumer.addVertex(
                        matrix,
                        x,
                        y,
                        0
                )
                .setColor(red, green, blue, alpha)
                .setUv(0.0F, 0.0F)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(0.0F, 0.0F, 1.0F);
    }

    private void renderPatchOutline(
            GuiGraphics guiGraphics,
            int x,
            int y,
            int size
    ) {
        int outlineColor = 0xFF555555;

        guiGraphics.fill(
                x,
                y,
                x + size,
                y + 1,
                outlineColor
        );

        guiGraphics.fill(
                x,
                y + size - 1,
                x + size,
                y + size,
                outlineColor
        );

        guiGraphics.fill(
                x,
                y,
                x + 1,
                y + size,
                outlineColor
        );

        guiGraphics.fill(
                x + size - 1,
                y,
                x + size,
                y + size,
                outlineColor
        );
    }

    private static String hexOf(int color) {
        return String.format(
                "%06X",
                color & 0xFFFFFF
        );
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.setScreen(
                    this.lastScreen
            );
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private record Row(
            @Nullable Component sideLabel,
            @Nullable String stencilType,
            @Nullable DyeEntry partOne,
            @Nullable DyeEntry partTwo
    ) {
        static Row stencil(
                @Nullable Component sideLabel,
                String stencilType
        ) {
            return new Row(
                    sideLabel,
                    stencilType,
                    null,
                    null
            );
        }

        static Row dyes(
                @Nullable Component sideLabel,
                DyeEntry partOne,
                @Nullable DyeEntry partTwo
        ) {
            return new Row(
                    sideLabel,
                    null,
                    partOne,
                    partTwo
            );
        }

        boolean isStencil() {
            return stencilType != null;
        }

        boolean isDyes() {
            return partOne != null;
        }
    }

    private record DyeEntry(
            String dyeType,
            int mainColor,
            int secondaryColor,
            int lightValue
    ) {
    }
}