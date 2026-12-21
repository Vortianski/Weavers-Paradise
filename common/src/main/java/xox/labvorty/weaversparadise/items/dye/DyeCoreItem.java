package xox.labvorty.weaversparadise.items.dye;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import xox.labvorty.weaversparadise.data.components.DyeDataMigration;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.tooltip_components.DyeTooltipComponent;
import java.util.Optional;

public class DyeCoreItem extends Item {
    public DyeCoreItem() {
        super(new Properties()
                .rarity(Rarity.COMMON)
                .stacksTo(1)
                .component(
                        WeaversParadiseComponents.DYE_ITEM_DATA.get(),
                        new DyeItemData(
                                "default",
                                0xFFFFFFFF,
                                0xFFFFFFFF,
                                15
                        )
                )
        );
    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        DyeItemData dyeItemData = stack.getOrDefault(
                WeaversParadiseComponents.DYE_ITEM_DATA.get(),
                new DyeItemData(
                        "default",
                        0xFFFFFFFF,
                        0xFFFFFFFF,
                        15
                )
        );

        return Optional.of(
                new DyeTooltipComponent(
                        dyeItemData,
                        true
                )
        );
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!level.isClientSide) DyeDataMigration.migrate(stack);
        super.inventoryTick(stack, level, entity, slot, selected);
    }

}
