package xox.labvorty.weaversparadise.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingContext;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifier;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifiers;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipe;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipeInput;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClothcraftingBlockEntity extends RandomizableContainerBlockEntity {
    private NonNullList<ItemStack> stacks = NonNullList.withSize(2, ItemStack.EMPTY);
    private final List<ItemStack> rewards = new ArrayList<>();
    private ItemStack clothType = ItemStack.EMPTY;
    private ResourceLocation activeRecipe;
    private int gameTime;
    private int gameScore;
    private int streak;
    private ItemStack activeModifier = ItemStack.EMPTY;
    private boolean gameOn;

    public ClothcraftingBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.CLOTHCRAFTING_BE.get(), pos, state);
    }

    public int getGameTime() {
        return gameTime;
    }

    public int getGameScore() {
        return gameScore;
    }

    public boolean getGameOn() {
        return gameOn;
    }

    public int getStreak() {
        return streak;
    }

    public ItemStack getActiveModifier() {
        return activeModifier.copy();
    }

    public boolean canStart() {
        if (gameOn || !rewards.isEmpty() || !(level instanceof ServerLevel server)) {
            return false;
        }
        ItemStack stack = getItem(0);
        return server.getRecipeManager().getRecipeFor(WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE.get(),
                new ClothcraftingRecipeInput(stack.copy()), server)
                .map(holder -> stack.getCount() >= holder.value().getSpoolCost() && holder.value().getSpoolCost() > 0).orElse(false);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return !gameOn && (slot == 0 || slot == 1 && ClothcraftingModifiers.isModifier(stack));
    }

    @Override
    public boolean canTakeItem(Container destination, int slot, ItemStack stack) {
        return !gameOn;
    }

    public ItemStack getClothType() {
        return clothType.copy();
    }

    public List<ItemStack> getItemsList() {
        return rewards.stream().map(ItemStack::copy).toList();
    }

    private void sync() {
        setChanged();

        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public boolean startGame() {
        if (!(level instanceof ServerLevel server) || gameOn || !rewards.isEmpty()) {
            return false;
        }

        ItemStack stack = getItem(0);
        Optional<RecipeHolder<ClothcraftingRecipe>> found = server.getRecipeManager().getRecipeFor(
                WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE.get(),
                new ClothcraftingRecipeInput(stack.copy()),
                server
        );
        if (found.isEmpty()) {
            return false;
        }

        ClothcraftingRecipe recipe = found.get().value();
        if (stack.getCount() < recipe.getSpoolCost() || recipe.getSpoolCost() <= 0 || recipe.getGameDuration() <= 0) {
            return false;
        }

        clothType = stack.copyWithCount(1);
        activeRecipe = found.get().id();
        stack.shrink(recipe.getSpoolCost());
        setItem(0, stack);
        activeModifier = getItem(1).isEmpty() ? ItemStack.EMPTY : getItem(1).copyWithCount(1);
        ClothcraftingModifier modifier = ClothcraftingModifiers.get(activeModifier);
        gameTime = Math.max(1, modifier.modifyDuration(recipe.getGameDuration()));
        gameScore = 0;
        streak = 0;
        gameOn = true;
        modifier.onStart(new ClothcraftingContext(this, activeModifier.copy(), gameScore, gameTime, streak));
        sync();

        return true;
    }

    public void incrementScore() {
        if (!gameOn || gameTime <= 0) {
            return;
        }
        streak = Math.min(100000, streak + 1);
        int points = ClothcraftingModifiers.get(activeModifier).modifyPoints(1, streak);
        gameScore = Math.min(100000, gameScore + Math.max(0, points));
        sync();
    }

    public void resetStreak() {
        if (!gameOn) {
            return;
        }
        streak = 0;
        sync();
    }

    public void serverTick() {
        if (!gameOn || level == null || level.isClientSide) {
            return;
        }
        if (gameTime > 0) gameTime--;
        if (gameTime == 0) finishGame();
        else if (gameTime % 20 == 0) sync();
        else setChanged();
    }

    public void finishGame() {
        if (!gameOn || !(level instanceof ServerLevel server)) {
            return;
        }
        gameOn = false;
        ClothcraftingModifiers.get(activeModifier).onFinish(
                new ClothcraftingContext(this, activeModifier.copy(), gameScore, gameTime, streak));
        if (activeRecipe != null) {
            server.getRecipeManager().byKey(activeRecipe).ifPresent(holder -> {
                if (holder.value() instanceof ClothcraftingRecipe recipe) {
                    recipe.resolve(gameScore).ifPresent(tier -> {
                        ItemStack result = tier.result().copy();
                        addReward(result, Math.max(0, tier.count()));
                    });
                    addReward(recipe.getSpoolReturn(), Math.max(0, recipe.getSpoolReturnCount()));
                }
            });
        }
        activeRecipe = null;
        activeModifier = ItemStack.EMPTY;
        sync();
    }

    private void addReward(ItemStack template, int count) {
        if (template.isEmpty() || count <= 0) {
            return;
        }
        int remaining = count;
        while (remaining > 0) {
            int amount = Math.min(template.getMaxStackSize(), remaining);
            rewards.add(template.copyWithCount(amount));
            remaining -= amount;
        }
    }

    public List<ItemStack> claimRewards() {
        if (gameOn) {
            return List.of();
        }
        List<ItemStack> claimed = getItemsList();
        rewards.clear();
        sync();
        return claimed;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, stacks, provider);
        tag.putInt("gameTime", gameTime);
        tag.putInt("gameScore", gameScore);
        tag.putInt("streak", streak);
        if (!activeModifier.isEmpty()) tag.put("activeModifier", activeModifier.save(provider, new CompoundTag()));
        tag.putBoolean("isGameOn", gameOn);
        if (activeRecipe != null) tag.putString("activeRecipe", activeRecipe.toString());
        if (!clothType.isEmpty()) tag.put("clothType", clothType.save(provider, new CompoundTag()));
        tag.putInt("amountOfItems", rewards.size());
        for (int i = 0; i < rewards.size(); i++) {
            tag.put("item" + i, rewards.get(i).save(provider, new CompoundTag()));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        stacks = NonNullList.withSize(2, ItemStack.EMPTY);
        if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, stacks, provider);
        gameTime = tag.getInt("gameTime");
        gameScore = tag.getInt("gameScore");
        streak = tag.getInt("streak");
        activeModifier = tag.contains("activeModifier") ? ItemStack.parseOptional(provider, tag.getCompound("activeModifier")) : ItemStack.EMPTY;
        gameOn = tag.getBoolean("isGameOn");
        activeRecipe = tag.contains("activeRecipe") ? ResourceLocation.tryParse(tag.getString("activeRecipe")) : null;
        clothType = tag.contains("clothType") ? ItemStack.parseOptional(provider, tag.getCompound("clothType")) : ItemStack.EMPTY;
        rewards.clear();
        int count = Math.min(tag.getInt("amountOfItems"), 256);
        for (int i = 0; i < count; i++) {
            ItemStack stack = ItemStack.parseOptional(provider, tag.getCompound("item" + i));
            if (!stack.isEmpty()) {
                rewards.add(stack);
            }
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        return saveWithoutMetadata(provider);
    }

    @Override
    protected @NotNull NonNullList<ItemStack> getItems() {
        return stacks;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        stacks = items;
    }

    @Override
    public int getContainerSize() {
        return 2;
    }

    @Override
    public @NotNull Component getDefaultName() {
        return Component.translatable("block.weaversparadise.clothcrafting_station");
    }

    @Override
    protected @NotNull AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new ClothcraftingMenu(id, inventory, worldPosition);
    }
}
