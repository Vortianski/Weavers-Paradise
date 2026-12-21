package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.function.Predicate;

public abstract class WorkstationMenu extends AbstractContainerMenu {
    protected final Container inventory;
    private final int machineSlots;

    protected WorkstationMenu(MenuType<?> type, int id, Container inventory, int machineSlots) {
        super(type, id);
        checkContainerSize(inventory, machineSlots);
        this.inventory = inventory;
        this.machineSlots = machineSlots;
    }

    protected void addMachineSlot(int index, int x, int y, Predicate<ItemStack> validator, int limit) {
        addSlot(new Slot(inventory, index, x, y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return validator.test(stack);
            }

            @Override
            public int getMaxStackSize() {
                return limit;
            }
        });
    }

    protected void addPlayerSlots(Inventory playerInventory, int x, int y) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(playerInventory, column + (row + 1) * 9, x + column * 18, y + row * 18));
            }
        }

        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(playerInventory, column, x + column * 18, y + 58));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return inventory.stillValid(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (index < machineSlots) {
            if (!moveItemStackTo(stack, machineSlots, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(stack, 0, machineSlots, false)) {
            int hotbar = machineSlots + 27;
            if (index < hotbar) {
                if (!moveItemStackTo(stack, hotbar, slots.size(), false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack, machineSlots, hotbar, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(player, stack);
        return original;
    }

    public ItemStack getMachineItem(int slot) {
        return inventory.getItem(slot);
    }
}
