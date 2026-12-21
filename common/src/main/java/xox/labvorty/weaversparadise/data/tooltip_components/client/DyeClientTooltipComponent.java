package xox.labvorty.weaversparadise.data.tooltip_components.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeTooltipData;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemstackDyeIcon;

import java.util.Set;

public record DyeClientTooltipComponent(
        DyeItemData dyeItemData,
        boolean isCore
) implements ClientTooltipComponent {
    private static final Set<String> POWERED_CORES = Set.of(
            "redstone",
            "lamp"
    );

    private static final int WIDTH = 8;

    private String type() {
        return dyeItemData.dyeType();
    }

    private int height() {
        return !isCore ? (POWERED_CORES.contains(type()) ? 36 : 27) : POWERED_CORES.contains(type()) ? 20 : 10;
    }

    @Override
    public int getHeight() {
        return height() + 2;
    }

    @Override
    public int getWidth(Font font) {
        int width = WIDTH + 2 + font.width(
                DyeTypeRegistry.get(dyeItemData.dyeType()).component()
        );

        if (!isCore) {
            width = Math.max(
                    width,
                    WIDTH + 2 + Math.max(font.width(colorLabel("primary", dyeItemData.primaryColor())), font.width(colorLabel("secondary", dyeItemData.secondaryColor())))
            );
        }
        if (POWERED_CORES.contains(type())) {
            width = Math.max(
                    width,
                    font.width(powerLabel(dyeItemData.lightValue()))
            );
        }

        return width;
    }

    @Override
    public void renderImage(
            @NotNull Font font,
            int x,
            int y,
            @NotNull GuiGraphics guiGraphics
    ) {
        int primaryColor = dyeItemData.primaryColor();
        int secondaryColor = dyeItemData.secondaryColor();
        int lightValue = dyeItemData.lightValue();

        DyeTypeRegistry.get(dyeItemData.dyeType()).dyeIcon().render(guiGraphics, x, y);

        guiGraphics.drawString(
                font,
                DyeTooltipData.parse(type(), primaryColor, secondaryColor, lightValue),
                x + WIDTH + 2,
                y + 1,
                0xFFFFFF
        );

        if (!isCore) {
            renderPigment(guiGraphics, x, y + 9, primaryColor);
            renderPigment(guiGraphics, x, y + 17, secondaryColor);

            guiGraphics.drawString(
                    font,
                    colorLabel("primary", primaryColor),
                    x + WIDTH + 2,
                    y + 9,
                    0xFFFFFF
            );

            guiGraphics.drawString(
                    font,
                    colorLabel("secondary", secondaryColor),
                    x + WIDTH + 2,
                    y + 17,
                    0xFFFFFF
            );
        }
        if (POWERED_CORES.contains(type())) {
            guiGraphics.drawString(
                    font,
                    powerLabel(lightValue),
                    x,
                    y + (isCore ? 10 : 27),
                    0xFFFFFF
            );
        }
    }

    private static Component powerLabel(int power) {
        return Component.translatable("weaversparadise.dye.power")
                .append(Component.literal(power + "/15 ").withStyle(ChatFormatting.GRAY))
                .append(createHoldBar(power, 15));
    }

    private static Component colorLabel(String key, int color) {
        return Component.translatable("weaversparadise.dye." + key + "_hex", hexOf(color));
    }

    private static void renderPigment(GuiGraphics graphics, int x, int y, int color) {
        ItemStack pigment = WeaversParadiseItems.PURE_DYE.get().getDefaultInstance();
        pigment.set(DataComponents.DYED_COLOR, new DyedItemColor(color & 0xFFFFFF, false));
        new ItemstackDyeIcon(pigment).render(graphics, x, y);
    }

    public static Component createHoldBar(int ticks, int maxTicks) {
        int bars = 40;
        int filled = maxTicks > 0
                ? Math.clamp(ticks * bars / maxTicks, 0, bars)
                : 0;

        MutableComponent component = Component.empty();

        component.append(
                Component.literal("[").withStyle(ChatFormatting.DARK_GRAY)
        );

        for (int i = 0; i < bars; i++) {
            component.append(
                    Component.literal("|").withStyle(
                            i < filled ? ChatFormatting.GRAY : ChatFormatting.DARK_GRAY
                    )
            );
        }

        component.append(
                Component.literal("]").withStyle(ChatFormatting.DARK_GRAY)
        );

        return component;
    }

    private static String hexOf(int color) {
        return String.format("%06X", color & 0xFFFFFF);
    }
}
