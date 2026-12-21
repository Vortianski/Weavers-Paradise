package xox.labvorty.weaversparadise.compat.guided;

import net.minecraft.resources.ResourceLocation;
import xox.labvorty.guided.data.page.PageTypes;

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
}
