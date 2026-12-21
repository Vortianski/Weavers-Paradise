package xox.labvorty.weaversparadise.data.registries.initializers;

import net.minecraft.world.item.Item;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifier;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifiers;

public final class BuiltInClothcraftingModifiers {
    public static void register(Item comboItem, Item speedItem, Item precisionItem) {
        ClothcraftingModifiers.register(comboItem, new ClothcraftingModifier() {
            @Override public int modifyPoints(int points, int streak) {
                return points * Math.min(3, 1 + Math.max(0, streak - 1) / 3);
            }
        });
        ClothcraftingModifiers.register(speedItem, new ClothcraftingModifier() {
            @Override public int modifyDuration(int ticks) { return Math.max(1, ticks / 2); }
            @Override public int modifyPoints(int points, int streak) { return points * 2; }
        });
        ClothcraftingModifiers.register(precisionItem, new ClothcraftingModifier() {
            @Override public boolean forgiveMistake(int mistakesInSequence) {
                return mistakesInSequence == 1;
            }
        });
    }
}
