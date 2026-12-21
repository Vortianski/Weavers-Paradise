package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.block.entities.DyemakingBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.data.components.DyeDataMigration;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.DyeMixing;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;

public class DyemakingMenu extends WorkstationMenu {
    private final SimpleContainer result = new SimpleContainer(1);

    public DyemakingMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, new SimpleContainer(21));
    }

    public DyemakingMenu(int id, Inventory playerInventory, Container inventory) {
        super(WeaversParadiseMenus.DYEMAKING.get(), id, inventory, 21);

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                addMachineSlot(row * 3 + column, 17 + column * 18, 8 + row * 18, DyeMixing::isDye, 64);
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                addMachineSlot(9 + row * 3 + column, 107 + column * 18, 8 + row * 18, DyeMixing::isDye, 64);
            }
        }

        addMachineSlot(18, 44, 80, stack -> DyemakingBlockEntity.accepts(18, stack), 1);
        addMachineSlot(19, 80, 80, stack -> DyemakingBlockEntity.accepts(19, stack), 1);
        addSlot(new Slot(result, 0, 134, 80) {
            @Override
            public boolean mayPlace(ItemStack stack) { return false; }

            @Override
            public boolean mayPickup(Player player) {
                if (inventory instanceof DyemakingBlockEntity entity) {
                    return !getItem().isEmpty() && ItemStack.matches(getItem(), entity.preview());
                }
                return super.mayPickup(player);
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (!player.level().isClientSide && inventory instanceof DyemakingBlockEntity entity) {
                    entity.takePreview();
                    refreshResult();
                }
                super.onTake(player, stack);
            }
        });
        addPlayerSlots(playerInventory, 8, 105);
        refreshResult();
    }

    private void refreshResult() {
        if (inventory instanceof DyemakingBlockEntity entity) {
            ItemStack preview = entity.preview();
            if (!ItemStack.matches(result.getItem(0), preview)) result.setItem(0, preview);
        }
    }

    @Override
    public void broadcastChanges() {
        refreshResult();
        super.broadcastChanges();
    }

    @Override
    public void clicked(int slotId, int button, ClickType click, Player player) {
        refreshResult();
        // Vanilla clone/throw shortcuts are not valid ways to craft a preview.
        if (slotId == 20 && (click == ClickType.CLONE || click == ClickType.THROW)) {
            return;
        }
        super.clicked(slotId, button, click, player);
        refreshResult();
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != result && super.canTakeItemForPickAll(stack, slot);
    }

    private DyeItemData coreData() {
        ItemStack core = inventory.getItem(DyemakingBlockEntity.CORE_SLOT).copy();
        if (!core.isEmpty()) DyeDataMigration.migrate(core);
        return BottledDyeItem.getData(core);
    }

    public int primaryColor() {
        DyeItemData core = coreData();
        return "redstone".equals(core.dyeType())
                ? DyeItemData.redstoneColor(core.lightValue())
                : DyeMixing.mix(inventory, 0, 9);
    }

    public int secondaryColor() {
        return "redstone".equals(coreData().dyeType())
                ? 0xFFFFFFFF
                : DyeMixing.mix(inventory, 9, 18);
    }
}
