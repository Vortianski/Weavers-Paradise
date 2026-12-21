package xox.labvorty.weaversparadise.block;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import xox.labvorty.weaversparadise.items.clothing.misc.LeatherGlovesItem;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

final class CottonHarvest {
    static void protectOrDamage(Level level, Player player) {
        if (level.isClientSide || player.isCreative() || player.isSpectator()) {
            return;
        }
        ItemStack gloves = EquipmentItems.find(player, "gloves");
        if (!(gloves.getItem() instanceof LeatherGlovesItem)) {
            player.hurt(level.damageSources().cactus(), 1);
            return;
        }
        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
            gloves.hurtAndBreak(1, serverLevel, serverPlayer, item -> {});
        }
    }
}
