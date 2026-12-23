package xox.labvorty.weaversparadise.compat.guided;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.guided.data.page.PageTypes;
import xox.labvorty.guided.init.GuidedDataComponents;
import xox.labvorty.guided.init.GuidedItems;

public class GuidedCompat {
    public static void register() {
        PageTypes.register(
                ResourceLocation.fromNamespaceAndPath(
                        "weaversparadise",
                        "single_sided_clothing_list"
                ),
                SingleSidedClothingListPage::new
        );

        PageTypes.register(
                ResourceLocation.fromNamespaceAndPath(
                        "weaversparadise",
                        "double_sided_clothing_list"
                ),
                DoubleSidedClothingListPage::new
        );
    }

    public static void giveGuidebook(ServerPlayer player) {
        ItemStack stack = new ItemStack(GuidedItems.GUIDE_BOOK.get());

        stack.set(
                GuidedDataComponents.BOOK_ID.get(),
                ResourceLocation.fromNamespaceAndPath(
                        "weaversparadise",
                        "weavers_manual"
                )
        );

        player.getInventory().add(stack);

        if (!stack.isEmpty()) {
            player.drop(stack, false);
        }
    }
}
