package xox.labvorty.weaversparadise.items.materials;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingDataMigration;
import xox.labvorty.weaversparadise.data.tooltip_components.QualityTooltipComponent;

import java.util.Optional;

public class SimpleQualityItem extends Item {
    public SimpleQualityItem() {
        super(
                new Properties()
                        .component(WeaversParadiseComponents.QUALITY.get(), 0)
        );
    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(ItemStack itemStack) {
        return Optional.of(new QualityTooltipComponent(itemStack.getOrDefault(WeaversParadiseComponents.QUALITY.get(), 0)));
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int slotId, boolean selected) {
        if (!level.isClientSide) {
            ClothingDataMigration.migrateQuality(itemStack);
        }

        super.inventoryTick(itemStack, level, entity, slotId, selected);
    }
}
