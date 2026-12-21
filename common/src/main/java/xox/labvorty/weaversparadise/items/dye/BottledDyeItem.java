package xox.labvorty.weaversparadise.items.dye;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.DyeDataMigration;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.tooltip_components.DyeTooltipComponent;

import java.util.List;
import java.util.Optional;

public class BottledDyeItem extends Item {
    public static final int MAX_USES = 10;
    public BottledDyeItem() {
        super(new Properties()
                .rarity(Rarity.COMMON)
                .stacksTo(1)
                .component(WeaversParadiseComponents.DYE_USES.get(), MAX_USES)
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
                        false
                )
        );
    }

    public static DyeItemData getData(ItemStack stack) {
        return stack.getOrDefault(WeaversParadiseComponents.DYE_ITEM_DATA.get(), new DyeItemData("default", 0xFFFFFFFF, 0xFFFFFFFF, 15));
    }

    public static int remainingUses(ItemStack stack) {
        return Math.clamp(stack.getOrDefault(WeaversParadiseComponents.DYE_USES.get(), MAX_USES), 0, MAX_USES);
    }

    public static ItemStack consumeUse(ItemStack stack) {
        if (remainingUses(stack) <= 1) {
            return new ItemStack(Items.GLASS_BOTTLE);
        }
        ItemStack result = stack.copy();
        result.set(WeaversParadiseComponents.DYE_USES.get(), remainingUses(stack) - 1);
        return result;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(remainingUses(stack) * 13.0F / MAX_USES);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0xFFFFFF;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("weaversparadise.dye.uses", remainingUses(stack), MAX_USES));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!level.isClientSide) DyeDataMigration.migrate(stack);
        super.inventoryTick(stack, level, entity, slot, selected);
    }
}
