package xox.labvorty.weaversparadise.data.tooltip_components;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;

public record DoubleSidedTooltipComponent(DoubleSidedClothingData doubleSidedClothingData, int quality) implements TooltipComponent {}
