package xox.labvorty.weaversparadise.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipe;
import xox.labvorty.weaversparadise.data.recipes.SpinningJennyRecipeInput;
import xox.labvorty.weaversparadise.gui.menu.SpinningJennyMenu;

import java.util.Optional;

public class SpinningJennyBlockEntity extends WorkstationBlockEntity implements WorldlyContainer {
    public SpinningJennyBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.SPINNING_JENNY_BE.get(), pos, state, 7);
    }

    @Override
    public Component getDefaultName() {
        return Component.translatable("block.weaversparadise.spinning_jenny");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new SpinningJennyMenu(id, inventory, this);
    }

    private ResourceLocation activeRecipe;
    private int activeSlot = -1;
    private int progress;
    private int duration;

    public int getProgress() {
        return progress;
    }

    public int getDuration() {
        return duration;
    }

    public void serverTick() {
        if (!(level instanceof ServerLevel server)) {
            return;
        }
        ItemStack input = getItem(0);

        for (int slot = 1; slot < getContainerSize(); slot++) {
            ItemStack spool = getItem(slot);
            if (spool.getCount() != 1) {
                continue;
            }

            Optional<RecipeHolder<SpinningJennyRecipe>> found = server.getRecipeManager().getRecipeFor(
                    WeaversParadiseRecipes.SPINNING_JENNY_TYPE.get(),
                    new SpinningJennyRecipeInput(input, spool), server
            );

            if (found.isEmpty()) {
                continue;
            }
            RecipeHolder<SpinningJennyRecipe> holder = found.get();
            SpinningJennyRecipe recipe = holder.value();
            if (recipe.getCountRequired() <= 0 || input.getCount() < recipe.getCountRequired()
                    || recipe.getCraftTime() <= 0) continue;

            if (!holder.id().equals(activeRecipe) || activeSlot != slot || duration != recipe.getCraftTime()) {
                progress = 0;
                activeSlot = slot;
                activeRecipe = holder.id();
                duration = recipe.getCraftTime();
            }

            progress++;

            if (progress >= duration) {
                ItemStack result = recipe.assemble(new SpinningJennyRecipeInput(input, spool), server.registryAccess());
                if (!result.isEmpty()) {
                    removeItem(0, recipe.getCountRequired());
                    setItem(slot, result);
                }
                resetProgress();
            }

            setChanged();
            return;
        }

        if (progress != 0) {
            resetProgress();
            setChanged();
        }
    }

    private void resetProgress() {
        progress = 0;
        duration = 0;
        activeSlot = -1;
        activeRecipe = null;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot == 0) {
            return true;
        }
        if (!(level instanceof ServerLevel server)) {
            return false;
        }
        return server.getRecipeManager()
                .getAllRecipesFor(WeaversParadiseRecipes.SPINNING_JENNY_TYPE.get()).stream()
                .anyMatch(holder -> holder.value().getCatalyst().test(stack));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        if (activeRecipe != null) {
            tag.putString("activeRecipe", activeRecipe.toString());
            tag.putInt("activeSlot", activeSlot);
            tag.putInt("progress", progress);
            tag.putInt("duration", duration);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        resetProgress();
        if (tag.contains("activeRecipe", 8)) {
            activeRecipe = ResourceLocation.tryParse(tag.getString("activeRecipe"));
            activeSlot = tag.getInt("activeSlot");
            duration = Math.clamp(tag.getInt("duration"), 0, 32767);
            progress = Math.clamp(tag.getInt("progress"), 0, duration);
        }
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        if (side == Direction.UP) {
            return new int[]{0};
        }
        return new int[]{1, 2, 3, 4, 5, 6};
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) {
        return slot == 0 ? side == Direction.UP : side != Direction.DOWN && getItem(slot).isEmpty()
                && stack.getCount() == 1 && canPlaceItem(slot, stack);
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
        return side == Direction.DOWN && slot != 0 && !canPlaceItem(slot, stack);
    }

}
