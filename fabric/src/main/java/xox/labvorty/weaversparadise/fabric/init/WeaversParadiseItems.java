package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Rarity;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
import xox.labvorty.weaversparadise.fabric.items.ArmorLootboxItemFabric;
import xox.labvorty.weaversparadise.fabric.items.CottonBollItem;
import xox.labvorty.weaversparadise.fabric.items.MortarAndPestleItem;
import xox.labvorty.weaversparadise.fabric.items.WeaversShearsItem;
import xox.labvorty.weaversparadise.items.armor.CosmeticPartItem;
import xox.labvorty.weaversparadise.items.armor.CustomCosmeticItem;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;
import xox.labvorty.weaversparadise.items.clothing.cap.CapItem;
import xox.labvorty.weaversparadise.items.clothing.cape.CottonCapeItem;
import xox.labvorty.weaversparadise.items.clothing.cape.DenimCapeItem;
import xox.labvorty.weaversparadise.items.clothing.cape.SilkCapeItem;
import xox.labvorty.weaversparadise.items.clothing.cape.WoolCapeItem;
import xox.labvorty.weaversparadise.items.clothing.hand_warmers.CottonHandWarmersItem;
import xox.labvorty.weaversparadise.items.clothing.hand_warmers.SilkHandWarmersItem;
import xox.labvorty.weaversparadise.items.clothing.hand_warmers.WoolHandWarmersItem;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;
import xox.labvorty.weaversparadise.items.clothing.misc.CottonSkirtItem;
import xox.labvorty.weaversparadise.items.clothing.misc.LeatherGlovesItem;
import xox.labvorty.weaversparadise.items.clothing.pants.*;
import xox.labvorty.weaversparadise.items.clothing.pompon_hat.PomponHatItem;
import xox.labvorty.weaversparadise.items.clothing.thigh_highs.CottonThighHighsItem;
import xox.labvorty.weaversparadise.items.clothing.thigh_highs.SilkThighHighsItem;
import xox.labvorty.weaversparadise.items.clothing.thigh_highs.WoolThighHighsItem;
import xox.labvorty.weaversparadise.items.clothing.upperwear.*;
import xox.labvorty.weaversparadise.items.clothing.ushanka.UshankaItem;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;
import xox.labvorty.weaversparadise.items.dye.DyeCoreItem;
import xox.labvorty.weaversparadise.items.dye.PigmentItem;
import xox.labvorty.weaversparadise.items.dye.StencilItem;
import xox.labvorty.weaversparadise.items.materials.SimpleQualityItem;
import xox.labvorty.weaversparadise.items.misc.BlahajBlockItem;
import xox.labvorty.weaversparadise.items.misc.FlagItem;
import xox.labvorty.weaversparadise.items.misc.PlushieItem;
import xox.labvorty.weaversparadise.items.misc.PlushieRenameTokenItem;

public class WeaversParadiseItems {
    // Pompon Hat
    public static final Item POMPON_HAT = register("pompon_hat", new PomponHatItem());

    // Ushanka
    public static final Item USHANKA = register("ushanka", new UshankaItem());

    // Cap
    public static final Item CAP = register("cap", new CapItem());

    // Choker
    public static final Item CHOKER = register("choker", new ChokerItem());

    // Upperwear
    public static final Item COTTON_SHIRT = register("cotton_shirt", new CottonShirtItem());
    public static final Item SILK_SHIRT = register("silk_shirt", new SilkShirtItem());

    public static final Item COTTON_T_SHIRT = register("cotton_t_shirt", new CottonTShirtItem());
    public static final Item WOOL_T_SHIRT = register("wool_t_shirt", new WoolTShirtItem());

    public static final Item COTTON_LONG_SLEEVE = register("cotton_long_sleeve", new CottonLongSleeveItem());
    public static final Item SWEATER = register("sweater", new SweaterItem());

    public static final Item COTTON_CROP_TOP_LONG_SLEEVED = register("cotton_crop_top_long_sleeved", new CottonCropTopLongSleevedItem());
    public static final Item SILK_CROP_TOP_LONG_SLEEVED = register("silk_crop_top_long_sleeved", new SilkCropTopLongSleevedItem());
    public static final Item WOOL_CROP_TOP_LONG_SLEEVED = register("wool_crop_top_long_sleeved", new WoolCropTopLongSleevedItem());

    public static final Item COTTON_CROP_TOP_SHORT_SLEEVED = register("cotton_crop_top_short_sleeved", new CottonCropTopShortSleevedItem());
    public static final Item SILK_CROP_TOP_SHORT_SLEEVED = register("silk_crop_top_short_sleeved", new SilkCropTopShortSleevedItem());
    public static final Item WOOL_CROP_TOP_SHORT_SLEEVED = register("wool_crop_top_short_sleeved", new WoolCropTopShortSleevedItem());

    public static final Item COTTON_COLD_SHOULDER_TOP = register("cotton_cold_shoulder_top", new CottonColdShoulderTopItem());
    public static final Item SILK_COLD_SHOULDER_TOP = register("silk_cold_shoulder_top", new SilkColdShoulderTopItem());
    public static final Item WOOL_COLD_SHOULDER_TOP = register("wool_cold_shoulder_top", new WoolColdShoulderTopItem());

    public static final Item PONCHO = register("poncho", new PonchoItem());

    public static final Item COTTON_HOODIE = register("cotton_hoodie", new CottonHoodieItem());
    public static final Item WOOL_HOODIE = register("wool_hoodie", new WoolHoodieItem());

    public static final Item TANK_TOP = register("tank_top", new TankTopItem());
    public static final Item WOOL_VEST = register("wool_vest", new WoolVestItem());

    // Hand Warmers
    public static final Item COTTON_HAND_WARMERS = register("cotton_hand_warmers", new CottonHandWarmersItem());
    public static final Item SILK_HAND_WARMERS = register("silk_hand_warmers", new SilkHandWarmersItem());
    public static final Item WOOL_HAND_WARMERS = register("wool_hand_warmers", new WoolHandWarmersItem());

    // Cape
    public static final Item COTTON_CAPE = register("cotton_cape", new CottonCapeItem());
    public static final Item SILK_CAPE = register("silk_cape", new SilkCapeItem());
    public static final Item WOOL_CAPE = register("wool_cape", new WoolCapeItem());
    public static final Item DENIM_CAPE = register("denim_cape", new DenimCapeItem());

    // Pants
    public static final Item COTTON_PANTS = register("cotton_pants", new CottonPantsItem());
    public static final Item SILK_PANTS = register("silk_pants", new SilkPantsItem());
    public static final Item WOOL_PANTS = register("wool_pants", new WoolPantsItem());
    public static final Item DENIM_PANTS = register("denim_pants", new DenimPantsItem());

    public static final Item COTTON_SHORTS = register("cotton_shorts", new CottonShortsItem());
    public static final Item SILK_SHORTS = register("silk_shorts", new SilkShortsItem());
    public static final Item WOOL_SHORTS = register("wool_shorts", new WoolShortsItem());
    public static final Item DENIM_SHORTS = register("denim_shorts", new DenimShortsItem());

    public static final Item OVERALLS = register("overalls", new OverallsItem());

    // Skirt
    public static final Item COTTON_SKIRT = register("cotton_skirt", new CottonSkirtItem());

    // Thigh Highs
    public static final Item COTTON_THIGH_HIGHS = register("cotton_thigh_highs", new CottonThighHighsItem());
    public static final Item SILK_THIGH_HIGHS = register("silk_thigh_highs", new SilkThighHighsItem());
    public static final Item WOOL_THIGH_HIGHS = register("wool_thigh_highs", new WoolThighHighsItem());

    // Materials
    public static final Item COTTON_CLOTH = register("cotton_cloth", new SimpleQualityItem());
    public static final Item SILK_CLOTH = register("silk_cloth", new SimpleQualityItem());
    public static final Item WOOL_CLOTH = register("wool_cloth", new SimpleQualityItem());
    public static final Item DENIM_CLOTH = register("denim_cloth", new SimpleQualityItem());

    // Complex Items
    public static final Item COTTON_UPPERWEAR_BASE = register("cotton_upperwear_base", new SimpleQualityItem());
    public static final Item COTTON_UPPERWEAR_BASE_BUTTONS = register("cotton_upperwear_base_buttons", new SimpleQualityItem());
    public static final Item COTTON_UPPERWEAR_BASE_ZIPPER = register("cotton_upperwear_base_zipper", new SimpleQualityItem());
    public static final Item COTTON_SLEEVE_SHORT = register("cotton_sleeve_short", new SimpleQualityItem());
    public static final Item COTTON_SLEEVE_LONG = register("cotton_sleeve_long", new SimpleQualityItem());
    public static final Item COTTON_PANT_LEG = register("cotton_pant_leg", new SimpleQualityItem());

    public static final Item SILK_UPPERWEAR_BASE = register("silk_upperwear_base", new SimpleQualityItem());
    public static final Item SILK_UPPERWEAR_BASE_BUTTONS = register("silk_upperwear_base_buttons", new SimpleQualityItem());
    public static final Item SILK_UPPERWEAR_BASE_ZIPPER = register("silk_upperwear_base_zipper", new SimpleQualityItem());
    public static final Item SILK_SLEEVE_SHORT = register("silk_sleeve_short", new SimpleQualityItem());
    public static final Item SILK_SLEEVE_LONG = register("silk_sleeve_long", new SimpleQualityItem());
    public static final Item SILK_PANT_LEG = register("silk_pant_leg", new SimpleQualityItem());

    public static final Item WOOL_UPPERWEAR_BASE = register("wool_upperwear_base", new SimpleQualityItem());
    public static final Item WOOL_UPPERWEAR_BASE_BUTTONS = register("wool_upperwear_base_buttons", new SimpleQualityItem());
    public static final Item WOOL_SLEEVE_SHORT = register("wool_sleeve_short", new SimpleQualityItem());
    public static final Item WOOL_SLEEVE_LONG = register("wool_sleeve_long", new SimpleQualityItem());
    public static final Item WOOL_PANT_LEG = register("wool_pant_leg", new SimpleQualityItem());

    public static final Item DENIM_PANT_LEG = register("denim_pant_leg", new SimpleQualityItem());

    // Dye
    public static final Item CHROMATIC_BLOOM_FRUIT = register("chromatic_bloom_fruit", new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final Item CHROMATIC_DUST = register("chromatic_dust", new Item(new Item.Properties().rarity(Rarity.RARE).stacksTo(1)));
    public static final Item WITCHROOT_FRUIT = register("witchroot_fruit", new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final Item WITCHROOT_FRUIT_COOKED = register("witchroot_fruit_cooked", new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final Item STARBLOOM_FRUIT = register("starbloom_fruit", new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final Item COTTON_SEEDS = register("cotton_seeds", new ItemNameBlockItem(WeaversParadiseBlocks.COTTON_BUSH, new Item.Properties()));
    public static final Item WILD_COTTON = register("wild_cotton", new BlockItem(WeaversParadiseBlocks.WILD_COTTON, new Item.Properties()));
    public static final Item CHROMATIC_BLOOM = register("chromatic_bloom", new BlockItem(WeaversParadiseBlocks.CHROMATIC_BLOOM, new Item.Properties().rarity(Rarity.RARE)));
    public static final Item WITCHROOT = register("witchroot", new BlockItem(WeaversParadiseBlocks.WITCHROOT, new Item.Properties().rarity(Rarity.RARE)));
    public static final Item STARBLOOM = register("starbloom", new BlockItem(WeaversParadiseBlocks.STARBLOOM, new Item.Properties().rarity(Rarity.RARE)));
    public static final Item CHROMA_FLOWER = register("chroma_flower", new BlockItem(WeaversParadiseBlocks.CHROMA_FLOWER, new Item.Properties().rarity(Rarity.RARE)));
    public static final Item BUTTON = register("button", new Item(new Item.Properties()));
    public static final Item LEATHER_STRIPS = register("leather_strips", new Item(new Item.Properties()));
    public static final Item KOZINAKI = register("gozinaki", new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(3.0f).build())));
    public static final Item BELL = register("bell", new ChokerAccessoryItem());
    public static final Item RING = register("ring", new ChokerAccessoryItem());
    public static final Item CAT_RING = register("cat_ring", new ChokerAccessoryItem());
    public static final Item HEART = register("heart", new ChokerAccessoryItem());
    public static final Item PLATE = register("plate", new ChokerAccessoryItem());
    public static final Item FISH = register("fish", new ChokerAccessoryItem());

    public static final Item LEATHER_GLOVES = register("leather_gloves", new LeatherGlovesItem());
    public static final Item PLAYER_PLUSHIE = register("player_plushie", new PlushieItem(WeaversParadiseBlocks.PLUSHIE));
    public static final Item PLAYER_PLUSHIE_RENAME_TOKEN = register("player_plushie_rename_token", new PlushieRenameTokenItem());

    public static final Item DYE_CORE = register("dye_core", new DyeCoreItem());
    public static final Item BOTTLED_DYE = register("bottled_dye", new BottledDyeItem());

    // Model Replacers
    public static final Item COSMETIC_HEAD = register("cosmetic_head", new CosmeticPartItem(CosmeticSlot.HEAD));
    public static final Item COSMETIC_BODY = register("cosmetic_body", new CosmeticPartItem(CosmeticSlot.BODY));
    public static final Item COSMETIC_LEGS = register("cosmetic_legs", new CosmeticPartItem(CosmeticSlot.LEGS));
    public static final Item COSMETIC_BOOTS = register("cosmetic_boots", new CosmeticPartItem(CosmeticSlot.BOOTS));
    public static final Item COSMETIC_ADDITIONAL_HEAD = register("cosmetic_additional_head", new CosmeticPartItem(CosmeticSlot.ADDITIONAL_HEAD));
    public static final Item COSMETIC_ADDITIONAL_BODY = register("cosmetic_additional_body", new CosmeticPartItem(CosmeticSlot.ADDITIONAL_BODY));
    public static final Item COSMETIC_ADDITIONAL_LEGS = register("cosmetic_additional_legs", new CosmeticPartItem(CosmeticSlot.ADDITIONAL_LEGS));
    public static final Item COSMETIC_ADDITIONAL_BOOTS = register("cosmetic_additional_boots", new CosmeticPartItem(CosmeticSlot.ADDITIONAL_BOOTS));
    public static final Item CUSTOM_ARMOR_COSMETICS = register("custom_armor_cosmetics", new CustomCosmeticItem());
    public static final Item ASTOLFO_COSMETICS = register("astolfo_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "astolfo")));
    public static final Item BRIDGET_COSMETICS = register("bridget_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "bridget")));
    public static final Item FELIX_COSMETICS = register("felix_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "felix")));
    public static final Item GRIFFITH_COSMETICS = register("griffith_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "griffith")));
    public static final Item NIKO_COSMETICS = register("niko_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "niko")));
    public static final Item GABRIEL_COSMETICS = register("gabriel_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "gabriel")));
    public static final Item GISELLE_COSMETICS = register("giselle_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "giselle")));
    public static final Item MIKKELA_COSMETICS = register("mikkela_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "mikkela")));
    public static final Item EXPIE_COSMETICS = register("expie_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "expie")));
    public static final Item GASTER_COSMETICS = register("gaster_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "gaster")));
    public static final Item RALSEI_COSMETICS = register("ralsei_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "ralsei")));
    public static final Item MINOS_PRIME_COSMETICS = register("minos_prime_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "minos_prime")));
    public static final Item JAYA_UTOMO_COSMETICS = register("jaya_utomo_cosmetics", new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "jaya_utomo")));

    // Miscellaneous
    public static final Item BLAHAJ = register("blahaj", new BlahajBlockItem(WeaversParadiseBlocks.BLAHAJ));
    public static final Item FLAG = register("flag_base", new FlagItem("default"));
    public static final Item FLAG_AGENDER = register("flag_agender", new FlagItem("agender"));
    public static final Item FLAG_AROACE = register("flag_aroace", new FlagItem("aroace"));
    public static final Item FLAG_AROMANTIC = register("flag_aromantic", new FlagItem("aromantic"));
    public static final Item FLAG_ASEXUAL = register("flag_asexual", new FlagItem("asexual"));
    public static final Item FLAG_BISEXUAL = register("flag_bisexual", new FlagItem("bisexual"));
    public static final Item FLAG_DEMIBOY = register("flag_demiboy", new FlagItem("demiboy"));
    public static final Item FLAG_DEMIGENDER = register("flag_demigender", new FlagItem("demigender"));
    public static final Item FLAG_DEMIGIRL = register("flag_demigirl", new FlagItem("demigirl"));
    public static final Item FLAG_GAY = register("flag_gay", new FlagItem("gay"));
    public static final Item FLAG_GENDERFLUID = register("flag_genderfluid", new FlagItem("genderfluid"));
    public static final Item FLAG_GENDERQUEER = register("flag_genderqueer", new FlagItem("genderqueer"));
    public static final Item FLAG_INTERSEX = register("flag_intersex", new FlagItem("intersex"));
    public static final Item FLAG_LESBIAN = register("flag_lesbian", new FlagItem("lesbian"));
    public static final Item FLAG_NONBINARY = register("flag_nonbinary", new FlagItem("nonbinary"));
    public static final Item FLAG_PANSEXUAL = register("flag_pansexual", new FlagItem("pansexual"));
    public static final Item FLAG_PRIDE = register("flag_pride", new FlagItem("pride"));
    public static final Item FLAG_TRANS = register("flag_trans", new FlagItem("trans"));
    public static final Item FLAG_TRANSFEMININE = register("flag_transfeminine", new FlagItem("transfeminine"));
    public static final Item FLAG_TRANSMASCULINE = register("flag_transmasculine", new FlagItem("transmasculine"));

    public static final Item CLOTHCRAFTING = register("clothcrafting_station", new BlockItem(WeaversParadiseBlocks.CLOTHCRAFTING, new Item.Properties()));
    public static final Item COMBO_THREAD = register("combo_thread", new Item(new Item.Properties()));
    public static final Item SPEED_THREAD = register("speed_thread", new Item(new Item.Properties()));
    public static final Item PRECISION_NEEDLE = register("precision_needle", new Item(new Item.Properties()));
    public static final Item NEEDLE = register("needle", new Item(new Item.Properties().stacksTo(1)));
    public static final Item THREADED_NEEDLE = register("threaded_needle", new Item(new Item.Properties().stacksTo(1).craftRemainder(NEEDLE)));
    public static final Item WEAVERS_SHEARS = register("weavers_shears", new WeaversShearsItem());
    public static final Item WOOL_UPPERWEAR_BASE_ZIPPER = register("wool_upperwear_base_zipper", new SimpleQualityItem());

    public static final Item SPINNING_JENNY = register("spinning_jenny", new BlockItem(WeaversParadiseBlocks.SPINNING_JENNY, new Item.Properties()));
    public static final Item DYEMAKING = register("dyemaking_block", new BlockItem(WeaversParadiseBlocks.DYEMAKING, new Item.Properties()));
    public static final Item COSMETIC_STITCHING_TABLE = register("cosmetic_stitching_table", new BlockItem(WeaversParadiseBlocks.COSMETIC_STITCHING_TABLE, new Item.Properties()));
    public static final Item DYEING_BARREL = register("dyeing_barrel", new BlockItem(WeaversParadiseBlocks.DYEING_BARREL, new Item.Properties()));
    public static final Item EMPTY_SPOOL = register("empty_spool", new Item(new Item.Properties()));
    public static final Item COTTON_SPOOL = register("cotton_spool", new Item(new Item.Properties()));
    public static final Item WOOL_SPOOL = register("wool_spool", new Item(new Item.Properties()));
    public static final Item SILK_SPOOL = register("silk_spool", new Item(new Item.Properties()));
    public static final Item DENIM_SPOOL = register("denim_spool", new Item(new Item.Properties()));
    public static final Item RAW_COTTON = register("raw_cotton", new Item(new Item.Properties()));
    public static final Item COTTON_BOLL = register("cotton_boll", new CottonBollItem());
    public static final Item MORTAR_AND_PESTLE = register("mortar_and_pestle", new MortarAndPestleItem());
    public static final Item PESTLE = register("pestle", new Item(new Item.Properties()));
    public static final Item PURE_DYE = register("pure_dye", new PigmentItem());
    public static final Item BASE_STENCIL = register("base_stencil", new StencilItem("default"));
    public static final Item HALF_STENCIL = register("half_stencil", new StencilItem("half"));
    public static final Item CHECKERS_STENCIL = register("checkers_stencil", new StencilItem("checkers"));
    public static final Item CHECKERS_SMALL_STENCIL = register("checkers_small_stencil", new StencilItem("checkers_small"));
    public static final Item LINES_VERTICAL_STENCIL = register("lines_vertical_stencil", new StencilItem("vertical_lines"));
    public static final Item LINES_SMALL_STENCIL = register("lines_small_stencil", new StencilItem("small_lines"));
    public static final Item LINES_BIG_STENCIL = register("lines_big_stencil", new StencilItem("big_lines"));
    public static final Item CROSS_STENCIL = register("cross_stencil", new StencilItem("cross"));
    public static final Item PAWS_STENCIL = register("paws_stencil", new StencilItem("paws"));
    public static final Item STAR_STENCIL = register("star_stencil", new StencilItem("stars"));
    public static final Item DIRT_STENCIL = register("dirt_stencil", new StencilItem("dirt"));
    public static final Item FLOWER_STENCIL = register("flower_stencil", new StencilItem("flowers"));
    public static final Item CREEPER_STENCIL = register("creeper_stencil", new StencilItem("creeper"));
    public static final Item ARMOR_LOOTBOX = register("armor_lootbox", new ArmorLootboxItemFabric());

    private static Item register(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                item
        );
    }

    public static void register() {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CLOTHCRAFTING = () -> CLOTHCRAFTING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COMBO_THREAD = () -> COMBO_THREAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SPEED_THREAD = () -> SPEED_THREAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PRECISION_NEEDLE = () -> PRECISION_NEEDLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.NEEDLE = () -> NEEDLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.THREADED_NEEDLE = () -> THREADED_NEEDLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WEAVERS_SHEARS = () -> WEAVERS_SHEARS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE_ZIPPER = () -> WOOL_UPPERWEAR_BASE_ZIPPER;

        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SPINNING_JENNY = () -> SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYEMAKING = () -> DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_STITCHING_TABLE = () -> COSMETIC_STITCHING_TABLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYEING_BARREL = () -> DYEING_BARREL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.EMPTY_SPOOL = () -> EMPTY_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SPOOL = () -> COTTON_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SPOOL = () -> WOOL_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SPOOL = () -> SILK_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_SPOOL = () -> DENIM_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RAW_COTTON = () -> RAW_COTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_BOLL = () -> COTTON_BOLL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MORTAR_AND_PESTLE = () -> MORTAR_AND_PESTLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PESTLE = () -> PESTLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PURE_DYE = () -> PURE_DYE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BASE_STENCIL = () -> BASE_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.HALF_STENCIL = () -> HALF_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHECKERS_STENCIL = () -> CHECKERS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHECKERS_SMALL_STENCIL = () -> CHECKERS_SMALL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_VERTICAL_STENCIL = () -> LINES_VERTICAL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_SMALL_STENCIL = () -> LINES_SMALL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_BIG_STENCIL = () -> LINES_BIG_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CROSS_STENCIL = () -> CROSS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PAWS_STENCIL = () -> PAWS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STAR_STENCIL = () -> STAR_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DIRT_STENCIL = () -> DIRT_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLOWER_STENCIL = () -> FLOWER_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CREEPER_STENCIL = () -> CREEPER_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.ARMOR_LOOTBOX = () -> ARMOR_LOOTBOX;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.POMPON_HAT = () -> POMPON_HAT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.USHANKA = () -> USHANKA;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CAP = () -> CAP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHOKER = () -> CHOKER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SHIRT = () -> COTTON_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SHIRT = () -> SILK_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_T_SHIRT = () -> COTTON_T_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_T_SHIRT = () -> WOOL_T_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_LONG_SLEEVE = () -> COTTON_LONG_SLEEVE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SWEATER = () -> SWEATER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED = () -> COTTON_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED = () -> SILK_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED = () -> WOOL_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED = () -> COTTON_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED = () -> SILK_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED = () -> WOOL_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP = () -> COTTON_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_COLD_SHOULDER_TOP = () -> SILK_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP = () -> WOOL_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PONCHO = () -> PONCHO;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_HOODIE = () -> COTTON_HOODIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_HOODIE = () -> WOOL_HOODIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.TANK_TOP = () -> TANK_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_VEST = () -> WOOL_VEST;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_HAND_WARMERS = () -> COTTON_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_HAND_WARMERS = () -> SILK_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_HAND_WARMERS = () -> WOOL_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CAPE = () -> COTTON_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CAPE = () -> SILK_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CAPE = () -> WOOL_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_CAPE = () -> DENIM_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_PANTS = () -> COTTON_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_PANTS = () -> SILK_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_PANTS = () -> WOOL_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_PANTS = () -> DENIM_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SHORTS = () -> COTTON_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SHORTS = () -> SILK_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SHORTS = () -> WOOL_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_SHORTS = () -> DENIM_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.OVERALLS = () -> OVERALLS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SKIRT = () -> COTTON_SKIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_THIGH_HIGHS = () -> COTTON_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_THIGH_HIGHS = () -> SILK_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_THIGH_HIGHS = () -> WOOL_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CLOTH = () -> COTTON_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CLOTH = () -> SILK_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CLOTH = () -> WOOL_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_CLOTH = () -> DENIM_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE = () -> COTTON_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE_BUTTONS = () -> COTTON_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE_ZIPPER = () -> COTTON_UPPERWEAR_BASE_ZIPPER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SLEEVE_SHORT = () -> COTTON_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SLEEVE_LONG = () -> COTTON_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_PANT_LEG = () -> COTTON_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE = () -> SILK_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE_BUTTONS = () -> SILK_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE_ZIPPER = () -> SILK_UPPERWEAR_BASE_ZIPPER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SLEEVE_SHORT = () -> SILK_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SLEEVE_LONG = () -> SILK_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_PANT_LEG = () -> SILK_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE = () -> WOOL_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE_BUTTONS = () -> WOOL_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SLEEVE_SHORT = () -> WOOL_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SLEEVE_LONG = () -> WOOL_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_PANT_LEG = () -> WOOL_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_PANT_LEG = () -> DENIM_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT = () -> CHROMATIC_BLOOM_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_DUST = () -> CHROMATIC_DUST;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT_FRUIT = () -> WITCHROOT_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT_FRUIT_COOKED = () -> WITCHROOT_FRUIT_COOKED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STARBLOOM_FRUIT = () -> STARBLOOM_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SEEDS = () -> COTTON_SEEDS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WILD_COTTON = () -> WILD_COTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_BLOOM = () -> CHROMATIC_BLOOM;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT = () -> WITCHROOT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STARBLOOM = () -> STARBLOOM;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMA_FLOWER = () -> CHROMA_FLOWER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BUTTON = () -> BUTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LEATHER_STRIPS = () -> LEATHER_STRIPS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.KOZINAKI = () -> KOZINAKI;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BELL = () -> BELL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RING = () -> RING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CAT_RING = () -> CAT_RING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.HEART = () -> HEART;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLATE = () -> PLATE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FISH = () -> FISH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LEATHER_GLOVES = () -> LEATHER_GLOVES;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLAYER_PLUSHIE = () -> PLAYER_PLUSHIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLAYER_PLUSHIE_RENAME_TOKEN = () -> PLAYER_PLUSHIE_RENAME_TOKEN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYE_CORE = () -> DYE_CORE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BOTTLED_DYE = () -> BOTTLED_DYE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_HEAD = () -> COSMETIC_HEAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_BODY = () -> COSMETIC_BODY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_LEGS = () -> COSMETIC_LEGS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_BOOTS = () -> COSMETIC_BOOTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_HEAD = () -> COSMETIC_ADDITIONAL_HEAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_BODY = () -> COSMETIC_ADDITIONAL_BODY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_LEGS = () -> COSMETIC_ADDITIONAL_LEGS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_BOOTS = () -> COSMETIC_ADDITIONAL_BOOTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CUSTOM_ARMOR_COSMETICS = () -> CUSTOM_ARMOR_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.ASTOLFO_COSMETICS = () -> ASTOLFO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BRIDGET_COSMETICS = () -> BRIDGET_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FELIX_COSMETICS = () -> FELIX_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GRIFFITH_COSMETICS = () -> GRIFFITH_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.NIKO_COSMETICS = () -> NIKO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GABRIEL_COSMETICS = () -> GABRIEL_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GISELLE_COSMETICS = () -> GISELLE_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MIKKELA_COSMETICS = () -> MIKKELA_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.EXPIE_COSMETICS = () -> EXPIE_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GASTER_COSMETICS = () -> GASTER_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RALSEI_COSMETICS = () -> RALSEI_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MINOS_PRIME_COSMETICS = () -> MINOS_PRIME_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.JAYA_UTOMO_COSMETICS = () -> JAYA_UTOMO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BLAHAJ = () -> BLAHAJ;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG = () -> FLAG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AGENDER = () -> FLAG_AGENDER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AROACE = () -> FLAG_AROACE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AROMANTIC = () -> FLAG_AROMANTIC;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_ASEXUAL = () -> FLAG_ASEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_BISEXUAL = () -> FLAG_BISEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIBOY = () -> FLAG_DEMIBOY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIGENDER = () -> FLAG_DEMIGENDER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIGIRL = () -> FLAG_DEMIGIRL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GAY = () -> FLAG_GAY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GENDERFLUID = () -> FLAG_GENDERFLUID;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GENDERQUEER = () -> FLAG_GENDERQUEER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_INTERSEX = () -> FLAG_INTERSEX;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_LESBIAN = () -> FLAG_LESBIAN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_NONBINARY = () -> FLAG_NONBINARY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_PANSEXUAL = () -> FLAG_PANSEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_PRIDE = () -> FLAG_PRIDE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANS = () -> FLAG_TRANS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANSFEMININE = () -> FLAG_TRANSFEMININE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANSMASCULINE = () -> FLAG_TRANSMASCULINE;
    }
}
