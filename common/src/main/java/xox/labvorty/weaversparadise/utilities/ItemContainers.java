package xox.labvorty.weaversparadise.utilities;

import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemContainers {
    public static ItemContainer sized(int size) {
        return sized(size, () -> {});
    }

    public static ItemContainer sized(int size, Runnable onChange) {
        return new ItemContainer(NonNullList.withSize(size, ItemStack.EMPTY), onChange);
    }

    public static class ItemContainer implements Container {
        private final NonNullList<ItemStack> stacks;
        private final Runnable onChanged;
        private int maxStackSize = 99;

        public ItemContainer(NonNullList<ItemStack> stacks, Runnable onChanged) {
            this.stacks = stacks;
            this.onChanged = onChanged;
        }

        public void setMaxStackSize(int maxStackSize) {
            this.maxStackSize = maxStackSize;
        }

        @Override
        public int getContainerSize() {
            return this.stacks.size();
        }

        @Override
        public boolean isEmpty() {
            for (ItemStack stack : this.stacks) {
                if (!stack.isEmpty()) {
                    return false;
                }
            }

            return true;
        }

        @Override
        public @NotNull ItemStack getItem(int index) {
            return this.stacks.get(index);
        }

        @Override
        public @NotNull ItemStack removeItem(int index, int count) {
            ItemStack removed = ContainerHelper.removeItem(this.stacks, index, count);
            if (!removed.isEmpty()) this.setChanged();
            return removed;
        }

        @Override
        public @NotNull ItemStack removeItemNoUpdate(int index) {
            ItemStack removed = this.stacks.set(index, ItemStack.EMPTY);
            this.setChanged();
            return removed;
        }

        @Override
        public void setItem(int index, ItemStack itemStack) {
            this.stacks.set(index, itemStack);
            if (itemStack.getCount() > this.maxStackSize) {
                itemStack.setCount(this.maxStackSize);
            }

            this.setChanged();
        }

        @Override
        public void setChanged() {
            if (this.onChanged != null) this.onChanged.run();
        }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void clearContent() {
            this.stacks.clear();
            this.setChanged();
        }
    }
}
