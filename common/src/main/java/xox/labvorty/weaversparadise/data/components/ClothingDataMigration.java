package xox.labvorty.weaversparadise.data.components;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;

public final class ClothingDataMigration {
    private static final String MIGRATION_KEY = "weaversparadise_clothing_migrated";
    private static final String QUALITY_MIGRATION_KEY = "weaversparadise_quality_migrated";

    public enum MigrationStatus {
        NONE,
        PENDING,
        MIGRATED
    }

    public static MigrationStatus getMigrationStatus(ItemStack stack) {
        CompoundTag tag = getLegacyTag(stack);

        if (!hasLegacyData(tag)) {
            return MigrationStatus.NONE;
        }

        return tag.getBoolean(MIGRATION_KEY)
                ? MigrationStatus.MIGRATED
                : MigrationStatus.PENDING;
    }

    public static boolean needsMigration(ItemStack stack) {
        return getMigrationStatus(stack) == MigrationStatus.PENDING;
    }

    public static void migrateSingle(ItemStack stack) {
        if (!needsMigration(stack)) {
            return;
        }

        CompoundTag tag = getLegacyTag(stack);

        stack.set(
                WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                new SingleSidedClothingData(
                        readSide(tag, ""),
                        tag.getBoolean("is_open"),
                        getAdditionalData(tag)
                )
        );

        markMigrated(stack, tag);
    }

    public static void migrateDouble(ItemStack stack) {
        if (!needsMigration(stack)) {
            return;
        }

        CompoundTag tag = getLegacyTag(stack);

        stack.set(
                WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                new DoubleSidedClothingData(
                        readSide(tag, "Left"),
                        readSide(tag, "Right"),
                        tag.getBoolean("is_open"),
                        getAdditionalData(tag)
                )
        );

        markMigrated(stack, tag);
    }

    private static ClothingSideData readSide(CompoundTag tag, String side) {
        return new ClothingSideData(
                getString(tag, "stensilType" + side, "default"),
                getString(tag, "dyeType" + side + "One", "default"),
                getString(tag, "dyeType" + side + "Two", "default"),
                getColor(tag, "colorPri", side, "One"),
                getColor(tag, "colorPri", side, "Two"),
                getColor(tag, "colorSec", side, "One"),
                getColor(tag, "colorSec", side, "Two"),
                getInt(tag, "lightValue" + side + "One", 15),
                getInt(tag, "lightValue" + side + "Two", 15)
        );
    }

    private static CompoundTag getLegacyTag(ItemStack stack) {
        return stack.getOrDefault(
                DataComponents.CUSTOM_DATA,
                CustomData.EMPTY
        ).copyTag();
    }

    private static CompoundTag getAdditionalData(CompoundTag tag) {
        return tag.contains("additional_data", 10)
                ? tag.getCompound("additional_data").copy()
                : new CompoundTag();
    }

    private static int getColor(CompoundTag tag, String prefix, String side, String part) {
        int red = getInt(tag, prefix + "Red" + side + part, 255);
        int green = getInt(tag, prefix + "Green" + side + part, 255);
        int blue = getInt(tag, prefix + "Blue" + side + part, 255);

        return 0xFF000000
                | (red & 0xFF) << 16
                | (green & 0xFF) << 8
                | (blue & 0xFF);
    }

    private static int getInt(CompoundTag tag, String key, int fallback) {
        return tag.contains(key, 99) ? tag.getInt(key) : fallback;
    }

    private static String getString(CompoundTag tag, String key, String fallback) {
        return tag.contains(key, 8) ? tag.getString(key) : fallback;
    }

    public static boolean hasLegacyData(CompoundTag tag) {
        return tag.contains("dyeTypeOne")
                || tag.contains("dyeTypeLeftOne")
                || tag.contains("stensilType")
                || tag.contains("stensilTypeLeft")
                || tag.contains("colorPriRedOne")
                || tag.contains("colorPriRedLeftOne");
    }

    private static void markMigrated(ItemStack stack, CompoundTag tag) {
        tag.putBoolean(MIGRATION_KEY, true);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    public static boolean needsQualityMigration(ItemStack stack) {
        CompoundTag tag = getLegacyTag(stack);

        return tag.contains("quality", 99) && !tag.getBoolean(QUALITY_MIGRATION_KEY);
    }

    public static boolean migrateQuality(ItemStack stack) {
        if (!needsQualityMigration(stack)) {
            return false;
        }

        CompoundTag tag = getLegacyTag(stack);

        stack.set(
                WeaversParadiseComponents.QUALITY.get(),
                tag.getInt("quality")
        );

        tag.putBoolean(QUALITY_MIGRATION_KEY, true);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));

        return true;
    }
}