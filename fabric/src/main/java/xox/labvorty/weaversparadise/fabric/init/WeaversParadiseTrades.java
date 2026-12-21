package xox.labvorty.weaversparadise.fabric.init;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

public final class WeaversParadiseTrades {
    public static void register() {
        TradeOfferHelper.registerWanderingTraderOffers(
                2,
                trades -> trades.add((trader, random) -> {
                    return new MerchantOffer(
                            new ItemCost(Items.EMERALD, 32),
                            new ItemStack(WeaversParadiseItems.ARMOR_LOOTBOX),
                            1,
                            0,
                            0.0F
                    );
                })
        );
    }
}
