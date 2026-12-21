package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifiers;

public class ClothcraftingMenu extends AbstractContainerMenu {
    private final Container inventory;
    private final ContainerLevelAccess access;
    private final BlockPos pos;
    private final boolean temporary;

    public ClothcraftingMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, BlockPos.ZERO);
    }

    public ClothcraftingMenu(int id, Inventory playerInventory, FriendlyByteBuf buffer) {
        this(id, playerInventory, buffer != null && buffer.readableBytes() >= 8 ? buffer.readBlockPos() : BlockPos.ZERO);
    }

    public ClothcraftingMenu(int id, Inventory playerInventory, BlockPos pos) {
        super(WeaversParadiseMenus.CLOTHCRAFTING.get(), id);
        this.pos = pos;
        BlockEntity blockEntity = playerInventory.player.level().isClientSide ? null : playerInventory.player.level().getBlockEntity(pos);
        this.temporary = !(blockEntity instanceof ClothcraftingBlockEntity);
        this.inventory = temporary ? new SimpleContainer(2) : (ClothcraftingBlockEntity) blockEntity;
        this.access = ContainerLevelAccess.create(playerInventory.player.level(), pos);

        this.addSlot(new Slot(inventory, 0, 47, 1) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return getBlockEntity() == null || !getBlockEntity().getGameOn();
            }

            @Override
            public boolean mayPickup(Player player) {
                return !(getBlockEntity() instanceof ClothcraftingBlockEntity be) || !be.getGameOn();
            }
        });
        this.addSlot(new Slot(inventory, 1, 66, 1) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return ClothcraftingModifiers.isModifier(stack) && (getBlockEntity() == null || !getBlockEntity().getGameOn());
            }

            @Override
            public boolean mayPickup(Player player) {
                return getBlockEntity() == null || !getBlockEntity().getGameOn();
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                this.addSlot(new Slot(playerInventory, column + (row + 1) * 9,
                        8 + column * 18, 127 + row * 18));
            }
        }

        for (int column = 0; column < 9; column++) {
            this.addSlot(new Slot(playerInventory, column, 8 + column * 18, 185));
        }
    }

    public BlockPos getBlockPos() {
        return pos;
    }

    public ClothcraftingBlockEntity getBlockEntity() {
        return inventory instanceof ClothcraftingBlockEntity entity ? entity : null;
    }

    public Container getContainer() {
        return inventory;
    }

    @Override
    public boolean stillValid(Player player) {
        if (player.level().isClientSide) {
            return true;
        }
        return getBlockEntity() != null && player.level().getBlockEntity(pos) == getBlockEntity() && player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 64;
    }

    @Override
    public @NotNull ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (index < 2) {
            if (!moveItemStackTo(stack, 2, 38, true)) {
                return ItemStack.EMPTY;
            }
        } else if (ClothcraftingModifiers.isModifier(stack)) {
            if (!moveItemStackTo(stack, 1, 2, false)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(stack, 0, 1, false)) {
            if (index < 29) {
                if (!moveItemStackTo(stack, 29, 38, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack, 2, 29, false)) return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(player, stack);
        return original;
    }

    @Override public void removed(Player player) {
        super.removed(player);

        if (temporary && !player.level().isClientSide) {
            for (int slot = 0; slot < 2; slot++) {
                player.getInventory().placeItemBackInInventory(inventory.removeItemNoUpdate(slot));
            }
        }
    }
}
