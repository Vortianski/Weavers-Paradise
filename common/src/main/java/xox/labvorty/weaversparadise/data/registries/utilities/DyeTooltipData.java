package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.tooltip_components.client.DyeTooltipEntry;

public class DyeTooltipData {
    public static MutableComponent parse(DyeTooltipEntry dyeTooltipEntry) {
        return parse(
                dyeTooltipEntry.dyeType(),
                dyeTooltipEntry.primaryColor(),
                dyeTooltipEntry.secondaryColor(),
                dyeTooltipEntry.lightValue()
        );
    }

    public static MutableComponent parse(String type, int primaryColor, int secondaryColor, int lightValue) {
        Component dyeText = DyeTypeRegistry.get(type).component();

        DyeType dyeType = DyeTypeRegistry.get(type);
        return dyeType.nameParser().apply(
                new DyeData(
                        dyeText,
                        primaryColor,
                        secondaryColor,
                        lightValue
                )
        );
    }
}
