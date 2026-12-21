package xox.labvorty.weaversparadise.data.registries.utilities;

import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.items.misc.PlushieItem;

import java.util.List;
import java.util.Optional;

public class WeaversUtilities {
    public static final List<String> dyeTypes = List.of(
            "default",
            "agender",
            "aroace",
            "aromantic",
            "asexual",
            "bisexual",
            "demiboy",
            "demigender",
            "demigirl",
            "gay",
            "genderfluid",
            "genderqueer",
            "intersex",
            "lesbian",
            "nonbinary",
            "pansexual",
            "pride",
            "trans",
            "transfeminine",
            "transmasculine",
            "redstone",
            "lamp",
            "sculk",
            "colored_sculk",
            "hunger",
            "health",
            "day_time",
            "colored_day_time",
            "glowstone",
            "rainbow",
            "biome",
            "ender",
            "speed",
            "height_bedrock",
            "height_sea",
            "invisible",
            "static",
            "crystal",
            "negative",
            "true_negative",
            "nebula",
            "polychromatic",
            "starfall",
            "chromatic_aberration",
            "boykisser",
            "forcefield",
            "hypnotic",
            "pride_tie_dye",
            "asexual_tie_dye",
            "aromantic_tie_dye",
            "aroace_tie_dye",
            "agender_tie_dye",
            "bisexual_tie_dye",
            "demiboy_tie_dye",
            "demigender_tie_dye",
            "demigirl_tie_dye",
            "gay_tie_dye",
            "genderfluid_tie_dye",
            "genderqueer_tie_dye",
            "intersex_tie_dye",
            "lesbian_tie_dye",
            "nonbinary_tie_dye",
            "pansexual_tie_dye",
            "trans_tie_dye",
            "transfeminine_tie_dye",
            "transmasculine_tie_dye"
    );
    public static final String HALF = "half";
    public static final String CHECKERS = "checkers";
    public static final String CHECKERS_SMALL = "checkers_small";
    public static final String VERTICAL_LINES = "vertical_lines";
    public static final String SMALL_LINES = "small_lines";
    public static final String BIG_LINES = "big_lines";
    public static final String CROSS = "cross";
    public static final String PAWS = "paws";
    public static final String STARS = "stars";
    public static final String FLOWERS = "flowers";
    public static final String DIRT = "dirt";
    public static final String CREEPER = "creeper";

    public static List<String> shirtStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> overallsStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> tShirtStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> topsStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> hoodieStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> cropTopLongSleevedStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> cropTopShortSleevedStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> coldShoulderTopStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> pulloverStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> ponchoStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> capeStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES,
                CREEPER
        );
    }

    public static List<String> chokerStencils() {
        return List.of(
                HALF,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> ushankaStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> capStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> pomponHatStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> pantsStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES,
                STARS,
                DIRT,
                FLOWERS
        );
    }

    public static List<String> pantsStencilsT() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> shortsStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES
        );
    }

    public static List<String> thighHighsStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES,
                CROSS,
                PAWS
        );
    }

    public static List<String> handWarmersStencils() {
        return List.of(
                HALF,
                CHECKERS,
                CHECKERS_SMALL,
                VERTICAL_LINES,
                SMALL_LINES,
                BIG_LINES,
                CROSS,
                PAWS
        );
    }

    public static List<ItemStack> getFlags() {
        return List.of(
                WeaversParadiseItems.FLAG.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_AGENDER.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_AROACE.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_AROMANTIC.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_ASEXUAL.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_BISEXUAL.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_DEMIBOY.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_DEMIGENDER.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_DEMIGIRL.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_GAY.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_GENDERFLUID.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_GENDERQUEER.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_INTERSEX.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_LESBIAN.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_NONBINARY.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_PANSEXUAL.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_PRIDE.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_TRANS.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_TRANSFEMININE.get().getDefaultInstance(),
                WeaversParadiseItems.FLAG_TRANSMASCULINE.get().getDefaultInstance()
        );
    }

    public static List<ItemStack> getArmorCosmetics() {
        return List.of(
                WeaversParadiseItems.ASTOLFO_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.BRIDGET_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.FELIX_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.GRIFFITH_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.NIKO_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.GABRIEL_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.GISELLE_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.MIKKELA_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.EXPIE_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.GASTER_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.RALSEI_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.MINOS_PRIME_COSMETICS.get().getDefaultInstance(),
                WeaversParadiseItems.JAYA_UTOMO_COSMETICS.get().getDefaultInstance()
        );
    }

    public static List<ItemStack> getPlayerPlushies() {
        return List.of(
                PlushieItem.createPlushie(Optional.of("Vortianski"), Optional.empty()),
                PlushieItem.createPlushie(Optional.of("Pelemeshek"), Optional.empty()),
                PlushieItem.createPlushie(Optional.of("Elifian"), Optional.empty()),
                PlushieItem.createPlushie(Optional.of("_Alazi_"), Optional.empty()),
                PlushieItem.createPlushie(Optional.of("IRON_carat"), Optional.empty()),
                PlushieItem.createPlushie(Optional.of("FIT_FOX"), Optional.empty())
        );
    }
}
