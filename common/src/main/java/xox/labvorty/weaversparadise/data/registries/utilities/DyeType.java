package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.function.Function;

public record DyeType(
    DyeIcon dyeIcon,
    Component component,
    Function<DyeData, MutableComponent> nameParser,
    Function<DyeDataColor, Integer> colorParser,
    Function<RenderData, RenderType> renderParser
) {}