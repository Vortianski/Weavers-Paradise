package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.network.chat.Component;

public record DyeData(
        Component component,
        int colorOne,
        int colorTwo,
        int light
) {}