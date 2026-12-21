package xox.labvorty.weaversparadise.data.tooltip_components;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;

public record SingleSidedTooltipComponent(SingleSidedClothingData singleSidedClothingData, int quality) implements TooltipComponent {}
