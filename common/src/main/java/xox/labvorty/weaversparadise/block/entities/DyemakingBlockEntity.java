package xox.labvorty.weaversparadise.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.state.BlockState;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.DyeDataMigration;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.DyeMixing;
import xox.labvorty.weaversparadise.gui.menu.DyemakingMenu;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;
import xox.labvorty.weaversparadise.items.dye.DyeCoreItem;

public class DyemakingBlockEntity extends WorkstationBlockEntity {
    public DyemakingBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.DYEMAKING_BE.get(), pos, state, 21);
    }

    @Override
    public Component getDefaultName() {
        return Component.translatable("block.weaversparadise.dyemaking_block");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new DyemakingMenu(id, inventory, this);
    }

    public static final int PRIMARY_START = 0;
    public static final int SECONDARY_START = 9;
    public static final int BOTTLE_SLOT = 18;
    public static final int CORE_SLOT = 19;
    public static final int RESULT_SLOT = 20;

    public static boolean accepts(int slot, ItemStack stack) {
        if (slot < BOTTLE_SLOT) {
            return DyeMixing.isDye(stack);
        }
        if (slot == BOTTLE_SLOT) return stack.is(Items.POTION)
                && stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER);
        if (slot == CORE_SLOT) {
            return stack.getItem() instanceof DyeCoreItem;
        }
        return false;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return accepts(slot, stack);
    }

    public ItemStack preview() {
        // Preserve any finished bottle left by the former button-based implementation.
        if (!getItem(RESULT_SLOT).isEmpty()) {
            return getItem(RESULT_SLOT).copy();
        }
        if (!accepts(BOTTLE_SLOT, getItem(BOTTLE_SLOT))) {
            return ItemStack.EMPTY;
        }

        for (int slot = PRIMARY_START; slot < BOTTLE_SLOT; slot++) {
            if (!getItem(slot).isEmpty() && !accepts(slot, getItem(slot))) {
                return ItemStack.EMPTY;
            }
        }

        ItemStack core = getItem(CORE_SLOT).copy();
        if (!core.isEmpty() && !accepts(CORE_SLOT, core)) {
            return ItemStack.EMPTY;
        }
        if (!core.isEmpty()) DyeDataMigration.migrate(core);
        DyeItemData coreData = BottledDyeItem.getData(core);
        ItemStack result = WeaversParadiseItems.BOTTLED_DYE.get().getDefaultInstance();
        boolean redstone = "redstone".equals(coreData.dyeType());
        int primaryColor = redstone ? DyeItemData.redstoneColor(coreData.lightValue())
                : DyeMixing.mix(this, PRIMARY_START, SECONDARY_START);
        int secondaryColor = redstone ? 0xFFFFFFFF
                : DyeMixing.mix(this, SECONDARY_START, BOTTLE_SLOT);

        result.set(WeaversParadiseComponents.DYE_ITEM_DATA.get(), new DyeItemData(
                coreData.dyeType(), primaryColor, secondaryColor, coreData.lightValue()
        ));
        return result;
    }

    public void takePreview() {
        if (level == null || level.isClientSide) {
            return;
        }

        ItemStack result = preview();
        if (result.isEmpty()) {
            return;
        }
        if (!getItem(RESULT_SLOT).isEmpty()) {
            removeItem(RESULT_SLOT, 1);
        } else {
            // Redstone does not use either pigment channel. Leave those inputs intact.
            boolean redstone = "redstone".equals(BottledDyeItem.getData(result).dyeType());
            for (int slot = redstone ? BOTTLE_SLOT : PRIMARY_START; slot <= CORE_SLOT; slot++) {
                if (!getItem(slot).isEmpty()) removeItem(slot, 1);
            }
        }
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.putInt("dyemakingLayout", 1);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        if (tag.contains("dyemakingLayout", 99)) {
            return;
        }

        // The 1.6.4 output slot was only a preview, not a crafted item.
        ItemStack[] dyes = new ItemStack[9];
        for (int i = 0; i < dyes.length; i++) dyes[i] = getItem(i + 1).copy();
        ItemStack emptyBottle = getItem(10).copy();
        ItemStack water = getItem(11).copy();
        ItemStack core = getItem(12).copy();
        clearContent();
        for (int i = 0; i < dyes.length; i++) setItem(i, dyes[i]);

        // Preserve the extra bottle in an otherwise unused dye slot so it can be retrieved.
        setItem(SECONDARY_START, emptyBottle);
        setItem(BOTTLE_SLOT, water);
        setItem(CORE_SLOT, core);
    }

}
