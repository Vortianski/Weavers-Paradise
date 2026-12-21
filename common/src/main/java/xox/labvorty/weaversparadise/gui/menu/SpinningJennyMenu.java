package xox.labvorty.weaversparadise.gui.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.block.entities.SpinningJennyBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;

public class SpinningJennyMenu extends WorkstationMenu {

    private final ContainerData data;

    private static boolean isCatalyst(ItemStack stack, Inventory playerInventory) {
        return playerInventory.player.level().getRecipeManager()
                .getAllRecipesFor(WeaversParadiseRecipes.SPINNING_JENNY_TYPE.get()).stream()
                .anyMatch(holder -> holder.value().getCatalyst().test(stack));
    }

    public int progress() {
        return data.get(0);
    }

    public int duration() {
        return data.get(1);
    }

    public SpinningJennyMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, new SimpleContainer(7), new SimpleContainerData(2));
    }

    public SpinningJennyMenu(int id, Inventory playerInventory, SpinningJennyBlockEntity entity) {
        this(id, playerInventory, entity, new ContainerData() {
            @Override
            public int get(int index) {
                return index == 0 ? entity.getProgress() : entity.getDuration();
            }

            @Override
            public void set(int index, int value) {}

            @Override
            public int getCount() { return 2; }
        });
    }

    private SpinningJennyMenu(int id, Inventory playerInventory, Container inventory, ContainerData data) {
        super(WeaversParadiseMenus.SPINNING_JENNY.get(), id, inventory, 7);
        this.data = data;

        addMachineSlot(0, 191, 90, stack -> true, 64);

        int[] spoolPositions = {131, 114, 97, 79, 61, 44};
        for (int slot = 1; slot <= 6; slot++) {
            addMachineSlot(slot, spoolPositions[slot - 1], 89, stack -> isCatalyst(stack, playerInventory), 1);
        }

        addDataSlots(data);
        addPlayerSlots(playerInventory, 16, 134);
    }

}
