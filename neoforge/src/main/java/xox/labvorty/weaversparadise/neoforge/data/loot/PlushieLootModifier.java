package xox.labvorty.weaversparadise.neoforge.data.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import xox.labvorty.weaversparadise.data.loot.PlushieLoot;

public class PlushieLootModifier extends LootModifier {

    public static final MapCodec<PlushieLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, PlushieLootModifier::new));

    public PlushieLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (PlushieLoot.isChest(context.getQueriedLootTableId())) {
            LootTable table = context.getLevel().getServer().reloadableRegistries().getLootTable(PlushieLoot.TABLE);

            // Roll the nested table directly, without invoking global modifiers again.
            table.getRandomItemsRaw(context, generatedLoot::add);
        }

        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
