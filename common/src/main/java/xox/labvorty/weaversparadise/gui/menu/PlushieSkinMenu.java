package xox.labvorty.weaversparadise.gui.menu;

import com.mojang.authlib.properties.PropertyMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseMenus;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class PlushieSkinMenu extends AbstractContainerMenu {
    private final PlushieBlockEntity plushie;
    private final InteractionHand hand;
    private final DataSlot status = DataSlot.standalone();

    public PlushieSkinMenu(int id, Inventory inventory) {
        this(id, inventory, null, InteractionHand.MAIN_HAND);
    }

    public PlushieSkinMenu(int id, Inventory inventory, PlushieBlockEntity plushie, InteractionHand hand) {
        super(WeaversParadiseMenus.PLUSHIE_SKIN.get(), id);
        this.plushie = plushie;
        this.hand = hand;
        addDataSlot(status);
    }

    public int status() { return status.get(); }

    @Override
    public boolean stillValid(Player player) {
        if (plushie == null) {
            return player.level().isClientSide;
        }
        return plushie.getLevel() == player.level() && !plushie.isRemoved()
                && player.level().getBlockEntity(plushie.getBlockPos()) == plushie
                && player.distanceToSqr(plushie.getBlockPos().getCenter()) <= 64
                && player.level().mayInteract(player, plushie.getBlockPos())
                && !player.isSpectator()
                && player.getItemInHand(hand).is(WeaversParadiseItems.PLAYER_PLUSHIE_RENAME_TOKEN.get());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) { return ItemStack.EMPTY; }

    public void submit(ServerPlayer player, String username) {
        if (player.containerMenu != this || !stillValid(player) || status.get() == 1) {
            return;
        }
        if (!username.matches("[A-Za-z0-9_]{3,16}")) {
            status.set(2);
            return;
        }
        status.set(1);
        broadcastChanges();
        ResolvableProfile requested = new ResolvableProfile(Optional.of(username), Optional.empty(), new PropertyMap());
        long previous = plushie.getProfileRevision();
        requested.resolve().copy().orTimeout(15, TimeUnit.SECONDS).whenComplete((resolved, failure) ->
                player.getServer().execute(() -> {
                    if (player.containerMenu != this || !stillValid(player)) {
                        return;
                    }
                    if (failure != null || resolved == null || resolved.id().isEmpty()
                            || !resolved.isResolved() || plushie.getProfileRevision() != previous) {
                        status.set(2);
                        broadcastChanges();
                        return;
                    }
                    plushie.setProfile(resolved);
                    if (!player.getAbilities().instabuild) player.getItemInHand(hand).shrink(1);
                    player.closeContainer();
                }));
    }
}
