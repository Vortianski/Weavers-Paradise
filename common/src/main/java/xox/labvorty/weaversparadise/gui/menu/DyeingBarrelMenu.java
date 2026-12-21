package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.block.entities.DyeingBarrelBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;

public class DyeingBarrelMenu extends WorkstationMenu {

    public DyeingBarrelMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, new SimpleContainer(8));
    }

    public DyeingBarrelMenu(int id, Inventory playerInventory, Container inventory) {
        super(WeaversParadiseMenus.DYEING_BARREL.get(), id, inventory, 8);

        addMachineSlot(0, 58, 103, stack -> DyeingBarrelBlockEntity.accepts(inventory, 0, stack), 1);
        Container result = inventory instanceof DyeingBarrelBlockEntity entity
                ? entity.getResultInventory() : new SimpleContainer(1);

        addSlot(new Slot(result, 0, 102, 103) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                if (player.level().isClientSide) {
                    return hasItem();
                }
                return stillValid(player) && inventory instanceof DyeingBarrelBlockEntity entity
                        && entity.canTakeResult();
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (!player.level().isClientSide && inventory instanceof DyeingBarrelBlockEntity entity) {
                    entity.takeResult(stack);
                }

                super.onTake(player, stack);
            }
        });
        addMachineSlot(2, 21, 67, stack -> DyeingBarrelBlockEntity.accepts(inventory, 2, stack), 1);
        addMachineSlot(3, 137, 66, stack -> DyeingBarrelBlockEntity.accepts(inventory, 3, stack), 1);
        addMachineSlot(4, 10, 88, stack -> DyeingBarrelBlockEntity.accepts(inventory, 4, stack), 1);
        addMachineSlot(5, 32, 88, stack -> DyeingBarrelBlockEntity.accepts(inventory, 5, stack), 1);
        addMachineSlot(6, 126, 87, stack -> DyeingBarrelBlockEntity.accepts(inventory, 6, stack), 1);
        addMachineSlot(7, 148, 87, stack -> DyeingBarrelBlockEntity.accepts(inventory, 7, stack), 1);
        addPlayerSlots(playerInventory, 8, 138);
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot != slots.get(1) && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index != 1) {
            return super.quickMoveStack(player, index);
        }

        Slot result = slots.get(1);
        if (!result.hasItem() || !result.mayPickup(player)) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = result.getItem();
        ItemStack original = stack.copy();
        if (!moveItemStackTo(stack, 8, slots.size(), true)) {
            return ItemStack.EMPTY;
        }
        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) result.set(ItemStack.EMPTY);
        else result.setChanged();

        result.onTake(player, original.copyWithCount(original.getCount() - stack.getCount()));
        return original;
    }

    @Override
    public ItemStack getMachineItem(int slot) {
        return slot == 1 ? slots.get(1).getItem() : super.getMachineItem(slot);
    }
}
