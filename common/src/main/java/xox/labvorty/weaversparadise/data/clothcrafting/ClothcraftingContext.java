package xox.labvorty.weaversparadise.data.clothcrafting;

import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;

public record ClothcraftingContext(
        ClothcraftingBlockEntity station,
        ItemStack modifier,
        int score,
        int remainingTicks,
        int streak
) {}
