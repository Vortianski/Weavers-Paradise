package xox.labvorty.weaversparadise.data.tooltip_components;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import xox.labvorty.weaversparadise.data.components.DyeItemData;

public record DyeTooltipComponent(DyeItemData dyeItemData, boolean isCore) implements TooltipComponent {}