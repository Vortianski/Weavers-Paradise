package xox.labvorty.weaversparadise.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingDataMigration;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeDataMigration;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.StencilRegistry;
import xox.labvorty.weaversparadise.gui.menu.DyeingBarrelMenu;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;
import xox.labvorty.weaversparadise.items.dye.StencilItem;

public class DyeingBarrelBlockEntity extends WorkstationBlockEntity {
    private final SimpleContainer resultInventory = new SimpleContainer(1);

    private record DyeingResult(ItemStack stack, boolean[] used) {}

    public Container getResultInventory() {
        return resultInventory;
    }

    public void serverTick() {
        if (level == null || level.isClientSide) {
            return;
        }
        // An actual result already produced by the previous button-based implementation
        // is preserved, but never treated as another preview.
        ItemStack existing = getItem(1);
        ItemStack result = existing.isEmpty() ? createResult().stack() : existing.copy();
        if (!ItemStack.matches(resultInventory.getItem(0), result)) {
            resultInventory.setItem(0, result);
        }
    }

    public boolean canTakeResult() {
        if (level == null || level.isClientSide) {
            return false;
        }
        ItemStack displayed = resultInventory.getItem(0);
        if (displayed.isEmpty()) {
            return false;
        }
        ItemStack pending = getItem(1);
        return ItemStack.matches(displayed, pending.isEmpty() ? createResult().stack() : pending);
    }

    public void takeResult(ItemStack taken) {
        if (level == null || level.isClientSide || taken.isEmpty()) {
            return;
        }
        ItemStack pending = getItem(1);
        if (!pending.isEmpty()) {
            if (ItemStack.matches(pending, taken)) removeItem(1, 1);
            serverTick();
            return;
        }

        DyeingResult result = createResult();
        if (!ItemStack.matches(result.stack(), taken)) {
            serverTick();
            return;
        }

        for (int slot = 4; slot < 8; slot++) {
            if (result.used()[slot]) {
                ItemStack dye = getItem(slot).copy();
                DyeDataMigration.migrate(dye);
                setItem(slot, BottledDyeItem.consumeUse(dye));
            }
        }

        removeItem(0, 1);
        resultInventory.setItem(0, ItemStack.EMPTY);
        setChanged();
        serverTick();
    }

    private static DyeingResult emptyResult() {
        return new DyeingResult(ItemStack.EMPTY, new boolean[8]);
    }

    public DyeingBarrelBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.DYEING_BARREL_BE.get(), pos, state, 8);
    }

    @Override
    public Component getDefaultName() {
        return Component.translatable("block.weaversparadise.dyeing_barrel");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new DyeingBarrelMenu(id, inventory, this);
    }

    public static boolean accepts(int slot, ItemStack stack) {
        if (slot == 0) return stack.has(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get())
                || stack.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        if (slot == 2 || slot == 3) {
            return stack.getItem() instanceof StencilItem;
        }
        if (slot >= 4 && slot <= 7) {
            return stack.getItem() instanceof BottledDyeItem;
        }
        return false;
    }

    public static boolean accepts(Container inventory, int slot, ItemStack stack) {
        if (!accepts(slot, stack)) {
            return false;
        }

        ItemStack clothing = inventory.getItem(0);
        DoubleSidedClothingData doubleData = clothing.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        SingleSidedClothingData singleData = clothing.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());

        if (slot == 0) {
            return stack.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get())
                    || (inventory.getItem(3).isEmpty() && inventory.getItem(6).isEmpty()
                    && inventory.getItem(7).isEmpty());
        }

        boolean right = slot == 3 || slot == 6 || slot == 7;
        if (right && doubleData == null) {
            return false;
        }

        if (slot == 2 || slot == 3) {
            return !clothing.isEmpty() && stack.getItem() instanceof StencilItem stencil
                    && StencilRegistry.accepts(stencil.getStencil(), clothing.getItem());
        }

        if (slot == 5 || slot == 7) {
            ItemStack stencilStack = inventory.getItem(right ? 3 : 2);
            if (stencilStack.getItem() instanceof StencilItem stencil) {
                return !"default".equals(stencil.getStencil())
                        && StencilRegistry.accepts(stencil.getStencil(), clothing.getItem());
            }

            ClothingSideData side = doubleData != null
                    ? (right ? doubleData.right() : doubleData.left())
                    : singleData != null ? singleData.side() : null;
            return side != null && !"default".equals(side.stencil());
        }

        return true;
    }

    @Override
    public boolean canTakeItem(Container destination, int slot, ItemStack stack) {
        return slot != 1;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return accepts(this, slot, stack);
    }

    private DyeingResult createResult() {
        if (level == null || level.isClientSide || !accepts(0, getItem(0))) {
            return emptyResult();
        }
        ItemStack result = getItem(0).copyWithCount(1);

        ClothingDataMigration.migrateQuality(result);
        if (result.has(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get())) {
            ClothingDataMigration.migrateDouble(result);
        } else {
            ClothingDataMigration.migrateSingle(result);
        }

        boolean[] used = new boolean[8];
        DoubleSidedClothingData doubleData = result.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        SingleSidedClothingData singleData = result.get(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get());

        if (doubleData != null) {
            ClothingSideData left = changeSide(doubleData.left(), result, 2, 4, used);
            ClothingSideData right = changeSide(doubleData.right(), result, 3, 6, used);
            if (left == null || right == null) {
                return emptyResult();
            }
            result.set(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                    new DoubleSidedClothingData(left, right, doubleData.flag(), doubleData.additionalData()));
        } else if (singleData != null) {
            if (!getItem(3).isEmpty() || !getItem(6).isEmpty() || !getItem(7).isEmpty()) {
                return emptyResult();
            }
            ClothingSideData side = changeSide(singleData.side(), result, 2, 4, used);
            if (side == null) {
                return emptyResult();
            }
            result.set(WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                    new SingleSidedClothingData(side, singleData.flag(), singleData.additionalData()));
        } else {
            return emptyResult();
        }

        boolean changed = false;
        for (int slot = 2; slot < 8; slot++) changed |= used[slot];
        if (!changed) {
            return emptyResult();
        }

        return new DyeingResult(result, used);
    }

    private ClothingSideData changeSide(ClothingSideData side, ItemStack clothing, int stencilSlot, int dyeSlot, boolean[] used) {
        String stencil = side.stencil();
        ItemStack stencilStack = getItem(stencilSlot);

        if (!stencilStack.isEmpty()) {
            if (!(stencilStack.getItem() instanceof StencilItem item)
                    || !StencilRegistry.accepts(item.getStencil(), clothing.getItem())) return null;
            stencil = item.getStencil();
            used[stencilSlot] = !stencil.equals(side.stencil());
        }

        DyeItemData first = readDye(dyeSlot);
        DyeItemData second = readDye(dyeSlot + 1);

        if (first == null && !getItem(dyeSlot).isEmpty() && !getItem(dyeSlot).is(Items.GLASS_BOTTLE)) {
            return null;
        }
        if (second == null && !getItem(dyeSlot + 1).isEmpty() && !getItem(dyeSlot + 1).is(Items.GLASS_BOTTLE)) {
            return null;
        }
        if (second != null && "default".equals(stencil)) {
            return null;
        }

        used[dyeSlot] = first != null;
        used[dyeSlot + 1] = second != null;

        return new ClothingSideData(
                stencil,
                first == null ? side.dyeTypeOne() : first.dyeType(),
                second == null ? side.dyeTypeTwo() : second.dyeType(),
                first == null ? side.colorPrimaryOne() : first.primaryColor(),
                second == null ? side.colorPrimaryTwo() : second.primaryColor(),
                first == null ? side.colorSecondaryOne() : first.secondaryColor(),
                second == null ? side.colorSecondaryTwo() : second.secondaryColor(),
                first == null ? side.lightValueOne() : first.lightValue(),
                second == null ? side.lightValueTwo() : second.lightValue()
        );
    }

    private DyeItemData readDye(int slot) {
        ItemStack stack = getItem(slot).copy();
        if (!(stack.getItem() instanceof BottledDyeItem)) {
            return null;
        }
        DyeDataMigration.migrate(stack);
        return BottledDyeItem.remainingUses(stack) > 0 ? BottledDyeItem.getData(stack) : null;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.putInt("dyeingLayout", 1);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        // Old result slot was populated before ingredients were consumed.
        if (!tag.contains("dyeingLayout", 99)) setItem(1, ItemStack.EMPTY);
    }

}
