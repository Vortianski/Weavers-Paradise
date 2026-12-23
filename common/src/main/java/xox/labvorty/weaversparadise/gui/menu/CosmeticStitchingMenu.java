package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.items.armor.CosmeticPartItem;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;

import java.util.EnumMap;
import java.util.Map;

public class CosmeticStitchingMenu extends AbstractContainerMenu {
    public static final int INPUT = 8;
    public static final int OUTPUT = 9;
    public static final int PLAYER_START = 10;

    private final Player player;
    private final ContainerLevelAccess access;
    private final Block table;
    private final SimpleContainer inputs = new SimpleContainer(9);
    private final SimpleContainer result = new SimpleContainer(1);

    private boolean updating;
    private ItemStack original = ItemStack.EMPTY;
    private CosmeticPartsData originalParts = CosmeticPartsData.EMPTY;

    public CosmeticStitchingMenu(int id, Inventory inventory) {
        this(id, inventory, ContainerLevelAccess.NULL, null);
    }

    public CosmeticStitchingMenu(int id, Inventory inventory, ContainerLevelAccess access, Block table) {
        super(WeaversParadiseMenus.COSMETIC_STITCHING.get(), id);
        this.player = inventory.player;
        this.access = access;
        this.table = table;

        CosmeticSlot[] parts = CosmeticSlot.values();
        for (int i = 0; i < parts.length; i++) {
            CosmeticSlot part = parts[i];
            int x = part.additional() ? 177 + (i % 4) : 30 - (i % 4);
            int y = 31 + (i % 4) * 22;
            addSlot(new Slot(inputs, i, x, y) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return inputs.getItem(INPUT).isEmpty() && CosmeticRegistry.validPart(stack, part);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }
            });
        }

        addSlot(new Slot(inputs, INPUT, 24, 5) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return partsEmpty() && stack.getItem() instanceof RegistryCosmeticItem
                        && CosmeticRegistry.valid(CosmeticRegistry.definition(stack));
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        addSlot(new Slot(result, 0, 184, 5) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                if (player.level().isClientSide) return hasItem();
                ItemStack expected = assemble();
                return stillValid(player) && !expected.isEmpty() && ItemStack.matches(expected, getItem());
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (!player.level().isClientSide) {
                    updating = true;
                    try {
                        for (int i = 0; i < INPUT; i++) {
                            inputs.setItem(i, ItemStack.EMPTY);
                        }
                        result.setItem(0, ItemStack.EMPTY);
                        original = ItemStack.EMPTY;
                        originalParts = CosmeticPartsData.EMPTY;
                    } finally {
                        updating = false;
                    }
                    access.execute((level, pos) -> level.playSound(null, pos, SoundEvents.UI_LOOM_TAKE_RESULT, SoundSource.BLOCKS, 0.6F, 1.0F));
                }
                super.onTake(player, stack);
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inventory, col + (row + 1) * 9, 31 + col * 18, 144 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inventory, col, 31 + col * 18, 202));
        }

        inputs.addListener(this::slotsChanged);
    }

    private boolean partsEmpty() {
        for (int i = 0; i < INPUT; i++) {
            if (!inputs.getItem(i).isEmpty()) return false;
        }
        return true;
    }

    private CosmeticPartsData currentParts() {
        Map<CosmeticSlot, ItemStack> parts = new EnumMap<>(CosmeticSlot.class);
        for (CosmeticSlot part : CosmeticSlot.values()) {
            ItemStack stack = inputs.getItem(part.ordinal());
            if (stack.isEmpty()) continue;
            if (!CosmeticRegistry.validPart(stack, part) || stack.getCount() != 1) return CosmeticPartsData.EMPTY;
            parts.put(part, stack);
        }
        return CosmeticPartsData.fromStacks(parts);
    }

    private ItemStack assemble() {
        if (!inputs.getItem(INPUT).isEmpty()) return ItemStack.EMPTY;

        CosmeticPartsData parts = currentParts();
        if (!CosmeticRegistry.valid(parts)) return ItemStack.EMPTY;
        ItemStack assembled = CosmeticRegistry.assemble(parts);

        // A named original is preserved when restitched without any changes.
        if (!original.isEmpty() && parts.equals(originalParts) && assembled.is(original.getItem())) {
            return original.copyWithCount(1);
        }

        if (!original.isEmpty() && original.has(DataComponents.CUSTOM_NAME)) {
            assembled.set(DataComponents.CUSTOM_NAME, original.get(DataComponents.CUSTOM_NAME));
        }
        return assembled;
    }

    @Override
    public void slotsChanged(Container container) {
        if (!updating && !player.level().isClientSide) {
            if (partsEmpty() && inputs.getItem(INPUT).isEmpty()) {
                original = ItemStack.EMPTY;
                originalParts = CosmeticPartsData.EMPTY;
            }
            result.setItem(0, assemble());
        }
    }

    // Process after the inventory click transaction, not inside Slot.set.
    @Override
    public void broadcastChanges() {
        if (!player.level().isClientSide && !updating && stillValid(player)) {
            ItemStack source = inputs.getItem(INPUT);
            if (source.getCount() == 1 && partsEmpty()) {
                CosmeticPartsData parts = CosmeticRegistry.definition(source);
                if (CosmeticRegistry.valid(parts)) {
                    updating = true;
                    try {
                        original = source.copyWithCount(1);
                        originalParts = parts;
                        inputs.setItem(INPUT, ItemStack.EMPTY);
                        parts.parts().forEach((part, model) ->
                                inputs.setItem(part.ordinal(), parts.partStack(part)));
                    } finally {
                        updating = false;
                    }
                    slotsChanged(inputs);
                }
            }
        }
        super.broadcastChanges();
    }

    public ItemStack preview() {
        return result.getItem(0);
    }

    @Override
    public boolean stillValid(Player player) {
        return table == null || stillValid(access, player, table);
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot != slots.get(OUTPUT) && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index < PLAYER_START) {
            if (!moveItemStackTo(stack, PLAYER_START, slots.size(), true)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof CosmeticPartItem part) {
            int target = part.slot().ordinal();
            if (!moveItemStackTo(stack, target, target + 1, false)) return ItemStack.EMPTY;
        } else if (stack.getItem() instanceof RegistryCosmeticItem) {
            if (!moveItemStackTo(stack, INPUT, INPUT + 1, false)) return ItemStack.EMPTY;
        } else if (index < PLAYER_START + 27) {
            if (!moveItemStackTo(stack, PLAYER_START + 27, slots.size(), false)) return ItemStack.EMPTY;
        } else if (!moveItemStackTo(stack, PLAYER_START, PLAYER_START + 27, false)) {
            return ItemStack.EMPTY;
        }

        if (stack.getCount() == copy.getCount()) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, index == OUTPUT ? copy : stack);
        return copy;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide) {
            updating = true;
            try {
                clearContainer(player, inputs);
                result.clearContent();
            } finally {
                updating = false;
            }
        }
    }
}
