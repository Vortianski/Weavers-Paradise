package xox.labvorty.weaversparadise.data.loot;

import com.mojang.authlib.properties.PropertyMap;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.utilities.WeaversUtilities;
import xox.labvorty.weaversparadise.items.misc.BlahajBlockItem;
import xox.labvorty.weaversparadise.items.misc.PlushieItem;

import java.util.List;
import java.util.Optional;

public class RandomizePlushieLootFunction implements LootItemFunction {

    public static final MapCodec<RandomizePlushieLootFunction> CODEC =
            MapCodec.unit(new RandomizePlushieLootFunction());

    public static final LootItemFunctionType<RandomizePlushieLootFunction> TYPE =
            new LootItemFunctionType<>(CODEC);

    private static final List<String> PLAYER_NAMES = List.of(
            "Vortianski", "Pelemeshek", "Steve", "Notch", "Herobrine",
            "Elifian", "_Alazi_", "IRON_carat", "FIT_FOX"
    );

    @Override
    public LootItemFunctionType<RandomizePlushieLootFunction> getType() {
        return TYPE;
    }

    @Override
    public ItemStack apply(ItemStack stack, LootContext context) {
        RandomSource random = context.getRandom();

        if (stack.getItem() instanceof PlushieItem) {
            String name = PLAYER_NAMES.get(random.nextInt(PLAYER_NAMES.size()));
            ResolvableProfile profile = new ResolvableProfile(
                    Optional.of(name), Optional.empty(), new PropertyMap()
            );
            stack.set(DataComponents.PROFILE, profile);
            profile.resolve().thenAcceptAsync(resolved -> {
                if (stack.get(DataComponents.PROFILE) == profile) {
                    stack.set(DataComponents.PROFILE, resolved);
                }
            }, context.getLevel().getServer());
        } else if (stack.getItem() instanceof BlahajBlockItem) {
            stack.set(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                    new DoubleSidedClothingData(randomSide(random), randomSide(random), false, new CompoundTag()));
            stack.set(WeaversParadiseComponents.QUALITY.get(), random.nextInt(11));
        }

        return stack;
    }

    private static ClothingSideData randomSide(RandomSource random) {
        List<String> dyeTypes = WeaversUtilities.dyeTypes;

        return new ClothingSideData(
                "default",
                dyeTypes.get(random.nextInt(dyeTypes.size())),
                dyeTypes.get(random.nextInt(dyeTypes.size())),
                randomColor(random),
                randomColor(random),
                randomColor(random),
                randomColor(random),
                random.nextInt(16),
                random.nextInt(16)
        );
    }

    private static int randomColor(RandomSource random) {
        return 0xFF000000 | random.nextInt(0x1000000);
    }
}
