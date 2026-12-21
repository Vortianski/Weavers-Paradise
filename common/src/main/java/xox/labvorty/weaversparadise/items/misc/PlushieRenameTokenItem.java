package xox.labvorty.weaversparadise.items.misc;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.gui.menu.PlushieSkinMenu;

import java.util.List;

public class PlushieRenameTokenItem extends Item {

    public PlushieRenameTokenItem() {
        super(new Properties().stacksTo(16));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();

        if (player == null || !(level.getBlockEntity(pos) instanceof PlushieBlockEntity plushie)) {
            return InteractionResult.PASS;
        }

        if (player.isSpectator() || !level.mayInteract(player, pos)) {
            return InteractionResult.FAIL;
        }

        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (id, inventory, owner) -> new PlushieSkinMenu(
                            id,
                            inventory,
                            plushie,
                            context.getHand()
                    ),
                    Component.translatable("weaversparadise.plushie.skin_title")
            ));
            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("weaversparadise.plushie.token_instructions")
                .withStyle(ChatFormatting.GRAY));
    }
}
