package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.village.WandererTradesEvent;

@EventBusSubscriber
public final class WeaversParadiseTrades {
    @SubscribeEvent
    public static void register(WandererTradesEvent event) {
        event.getRareTrades().add((trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 32),
                new ItemStack(WeaversParadiseItems.ARMOR_LOOTBOX.get()), 1, 0, 0.0F));
    }
}
