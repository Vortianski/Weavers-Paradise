package xox.labvorty.weaversparadise.data.clothcrafting;

public interface ClothcraftingModifier {
    default int modifyDuration(int ticks) {
        return ticks;
    }

    default int modifyPoints(int points, int streak) {
        return points;
    }

    default boolean forgiveMistake(int mistakesInSequence) {
        return false;
    }

    default void onStart(ClothcraftingContext context) {}
    default void onFinish(ClothcraftingContext context) {}
}
