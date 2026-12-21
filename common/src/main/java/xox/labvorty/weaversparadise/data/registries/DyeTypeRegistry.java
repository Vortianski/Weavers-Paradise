package xox.labvorty.weaversparadise.data.registries;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeData;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeDataColor;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeIcon;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeType;
import xox.labvorty.weaversparadise.data.registries.utilities.RenderData;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class DyeTypeRegistry {
    private static final Map<String, DyeType> registry = new HashMap<>();
    private static final DyeType DEFAULT = new DyeType(
            new DyeIcon(ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/item/flags/flag_empty.png")),
            Component.translatable("weaversparadise.dye_text.default"),
            (dyeData) -> {
                int colorOne = dyeData.colorOne();

                return dyeData.component().copy().withColor(colorOne);
            },
            (dyeDataColor) -> {
                if (dyeDataColor.layer() == 1) {
                    return dyeDataColor.colorOne();
                }

                return -1;
            },
            (renderData) -> RenderType.entityTranslucent(renderData.resourceLocation())
    );

    public static void register(
            String string,
            DyeIcon dyeIcon,
            Component component,
            Function<DyeData, MutableComponent> nameParser,
            Function<DyeDataColor, Integer> colorParser
    ) {
        register(
                string,
                dyeIcon,
                component,
                nameParser,
                colorParser,
                renderData -> RenderType.entityTranslucent(renderData.resourceLocation())
        );
    }

    public static void register(
            String string,
            DyeIcon dyeIcon,
            Component component,
            Function<DyeData, MutableComponent> nameParser,
            Function<DyeDataColor, Integer> colorParser,
            Function<RenderData, RenderType> renderParser
    ) {
        register(
                string,
                new DyeType(
                        dyeIcon,
                        component,
                        nameParser,
                        colorParser,
                        renderParser
                )
        );
    }

    public static void register(
            String string,
            DyeType dyeType
    ) {
        registry.put(string, dyeType);
    }

    public static DyeType get(String string) {
        return registry.getOrDefault(string, DEFAULT);
    }

    public static void clear() {
        registry.clear();
    }
}
