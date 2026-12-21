package xox.labvorty.weaversparadise.items.armor;

import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;

import java.util.List;
import java.util.Locale;

public class ArmorLootboxItem extends Item {
    private static final int MAX_ITEMS_PER_PAGE = 6;
    private static final int TICKS_PER_PAGE = 40;

    public ArmorLootboxItem() {
        super(
                new Properties()
                        .rarity(Rarity.EPIC)
                        .stacksTo(4)
        );
    }

    private static List<Item> getItems() {
        return List.of(
                WeaversParadiseItems.ASTOLFO_COSMETICS.get(),
                WeaversParadiseItems.BRIDGET_COSMETICS.get(),
                WeaversParadiseItems.FELIX_COSMETICS.get(),
                WeaversParadiseItems.GRIFFITH_COSMETICS.get(),
                WeaversParadiseItems.NIKO_COSMETICS.get(),
                WeaversParadiseItems.GABRIEL_COSMETICS.get(),
                WeaversParadiseItems.GISELLE_COSMETICS.get(),
                WeaversParadiseItems.MIKKELA_COSMETICS.get(),
                WeaversParadiseItems.EXPIE_COSMETICS.get(),
                WeaversParadiseItems.GASTER_COSMETICS.get(),
                WeaversParadiseItems.RALSEI_COSMETICS.get(),
                WeaversParadiseItems.MINOS_PRIME_COSMETICS.get(),
                WeaversParadiseItems.JAYA_UTOMO_COSMETICS.get()
        );
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack lootboxStack = player.getItemInHand(usedHand);

        if (!level.isClientSide) {
            List<Item> items = getItems();
            RandomSource random = level.random;
            Item randomItem = items.get(random.nextInt(items.size()));
            ItemStack rewardStack = new ItemStack(randomItem);

            if (!player.getInventory().add(rewardStack)) player.drop(rewardStack, false);

            if (!player.getAbilities().instabuild) {
                lootboxStack.shrink(1);
            }
        }

        return InteractionResultHolder.sidedSuccess(lootboxStack, level.isClientSide());
    }

    protected void appendDropPreview(List<Component> tooltipComponents, long ticks) {
        List<Item> items = getItems();
        int pages = (items.size() + MAX_ITEMS_PER_PAGE - 1) / MAX_ITEMS_PER_PAGE;
        int page = (int) Math.floorMod(ticks / TICKS_PER_PAGE, pages);
        int startIndex = page * MAX_ITEMS_PER_PAGE;
        int endIndex = Math.min(startIndex + MAX_ITEMS_PER_PAGE, items.size());
        String chance = String.format(Locale.ROOT, "%.2f%%", 100.0 / items.size());

        tooltipComponents.add(Component.translatable("tooltip.weaversparadise.armor_lootbox.drops"));
        for (int i = startIndex; i < endIndex; i++) {
            Item item = items.get(i);
            tooltipComponents.add(Component.literal(" - [").append(item.getName(item.getDefaultInstance()))
                    .append(Component.literal("] " + chance)));
        }
        tooltipComponents.add(Component.translatable("tooltip.weaversparadise.armor_lootbox.page", page + 1, pages));
    }
}
