package xox.labvorty.weaversparadise.items.dye;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import xox.labvorty.weaversparadise.data.registries.StencilRegistry;

import java.util.List;

public class StencilItem extends Item {
    private static final int MAX_ITEMS_PER_PAGE = 6;
    private static final long MILLIS_PER_PAGE = 2000L;

    private final String stencil;

    public StencilItem(String stencil) {
        super(new Properties().stacksTo(1));
        this.stencil = stencil;
    }

    public String getStencil() {
        return stencil;
    }

    @Override
    public void appendHoverText(
            ItemStack itemStack,
            TooltipContext tooltipContext,
            List<Component> tooltipComponents,
            TooltipFlag tooltipFlag
    ) {
        super.appendHoverText(
                itemStack,
                tooltipContext,
                tooltipComponents,
                tooltipFlag
        );

        List<Item> items = StencilRegistry.getApplicableItems(stencil);

        if (items.isEmpty()) {
            return;
        }

        int pages = (items.size() + MAX_ITEMS_PER_PAGE - 1) / MAX_ITEMS_PER_PAGE;
        int page = (int) ((Util.getMillis() / MILLIS_PER_PAGE) % pages);

        int startIndex = page * MAX_ITEMS_PER_PAGE;
        int endIndex = Math.min(startIndex + MAX_ITEMS_PER_PAGE, items.size());

        tooltipComponents.add(
                Component.translatable("weaversparadise.tooltip.applicable_to")
                        .withStyle(ChatFormatting.GRAY)
        );

        for (int i = startIndex; i < endIndex; i++) {
            Item item = items.get(i);

            tooltipComponents.add(
                    Component.literal(" - ")
                            .append(item.getName(item.getDefaultInstance()))
            );
        }

        if (pages > 1) {
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(
                    Component.translatable(
                            "weaversparadise.tooltip.page",
                            page + 1,
                            pages
                    ).withStyle(ChatFormatting.GRAY)
            );
        }
    }
}