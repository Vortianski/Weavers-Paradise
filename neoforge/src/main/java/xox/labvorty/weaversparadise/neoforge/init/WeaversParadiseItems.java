package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.compat.weaversparadise.MigrationHelper;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;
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
import xox.labvorty.weaversparadise.neoforge.items.ArmorLootboxItemNeoForge;
import xox.labvorty.weaversparadise.neoforge.items.CottonBollItem;
import xox.labvorty.weaversparadise.neoforge.items.MortarAndPestleItem;
import xox.labvorty.weaversparadise.neoforge.items.WeaversShearsItem;

import java.util.Map;

public class WeaversParadiseItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(WeaversParadiseMod.MOD_ID);

    // Pompon Hat
    public static final DeferredHolder<Item, Item> POMPON_HAT = ITEMS.register("pompon_hat", PomponHatItem::new);

    // Ushanka
    public static final DeferredHolder<Item, Item> USHANKA = ITEMS.register("ushanka", UshankaItem::new);

    // Cap
    public static final DeferredHolder<Item, Item> CAP = ITEMS.register("cap", CapItem::new);

    // Choker
    public static final DeferredHolder<Item, Item> CHOKER = ITEMS.register("choker", ChokerItem::new);

    // Upperwear
    public static final DeferredHolder<Item, Item> COTTON_SHIRT = ITEMS.register("cotton_shirt", CottonShirtItem::new);
    public static final DeferredHolder<Item, Item> SILK_SHIRT = ITEMS.register("silk_shirt", SilkShirtItem::new);

    public static final DeferredHolder<Item, Item> COTTON_T_SHIRT = ITEMS.register("cotton_t_shirt", CottonTShirtItem::new);
    public static final DeferredHolder<Item, Item> WOOL_T_SHIRT = ITEMS.register("wool_t_shirt", WoolTShirtItem::new);

    public static final DeferredHolder<Item, Item> COTTON_LONG_SLEEVE = ITEMS.register("cotton_long_sleeve", CottonLongSleeveItem::new);
    public static final DeferredHolder<Item, Item> SWEATER = ITEMS.register("sweater", SweaterItem::new);

    public static final DeferredHolder<Item, Item> COTTON_CROP_TOP_LONG_SLEEVED = ITEMS.register("cotton_crop_top_long_sleeved", CottonCropTopLongSleevedItem::new);
    public static final DeferredHolder<Item, Item> SILK_CROP_TOP_LONG_SLEEVED = ITEMS.register("silk_crop_top_long_sleeved", SilkCropTopLongSleevedItem::new);
    public static final DeferredHolder<Item, Item> WOOL_CROP_TOP_LONG_SLEEVED = ITEMS.register("wool_crop_top_long_sleeved", WoolCropTopLongSleevedItem::new);

    public static final DeferredHolder<Item, Item> COTTON_CROP_TOP_SHORT_SLEEVED = ITEMS.register("cotton_crop_top_short_sleeved", CottonCropTopShortSleevedItem::new);
    public static final DeferredHolder<Item, Item> SILK_CROP_TOP_SHORT_SLEEVED = ITEMS.register("silk_crop_top_short_sleeved", SilkCropTopShortSleevedItem::new);
    public static final DeferredHolder<Item, Item> WOOL_CROP_TOP_SHORT_SLEEVED = ITEMS.register("wool_crop_top_short_sleeved", SilkCropTopShortSleevedItem::new);

    public static final DeferredHolder<Item, Item> COTTON_COLD_SHOULDER_TOP = ITEMS.register("cotton_cold_shoulder_top", CottonColdShoulderTopItem::new);
    public static final DeferredHolder<Item, Item> SILK_COLD_SHOULDER_TOP = ITEMS.register("silk_cold_shoulder_top", SilkColdShoulderTopItem::new);
    public static final DeferredHolder<Item, Item> WOOL_COLD_SHOULDER_TOP = ITEMS.register("wool_cold_shoulder_top", WoolColdShoulderTopItem::new);

    public static final DeferredHolder<Item, Item> PONCHO = ITEMS.register("poncho", PonchoItem::new);

    public static final DeferredHolder<Item, Item> COTTON_HOODIE = ITEMS.register("cotton_hoodie", CottonHoodieItem::new);
    public static final DeferredHolder<Item, Item> WOOL_HOODIE = ITEMS.register("wool_hoodie", WoolHoodieItem::new);

    public static final DeferredHolder<Item, Item> TANK_TOP = ITEMS.register("tank_top", TankTopItem::new);
    public static final DeferredHolder<Item, Item> WOOL_VEST = ITEMS.register("wool_vest", WoolVestItem::new);

    // Hand Warmers
    public static final DeferredHolder<Item, Item> COTTON_HAND_WARMERS = ITEMS.register("cotton_hand_warmers", CottonHandWarmersItem::new);
    public static final DeferredHolder<Item, Item> SILK_HAND_WARMERS = ITEMS.register("silk_hand_warmers", SilkHandWarmersItem::new);
    public static final DeferredHolder<Item, Item> WOOL_HAND_WARMERS = ITEMS.register("wool_hand_warmers", WoolHandWarmersItem::new);

    // Cape
    public static final DeferredHolder<Item, Item> COTTON_CAPE = ITEMS.register("cotton_cape", CottonCapeItem::new);
    public static final DeferredHolder<Item, Item> SILK_CAPE = ITEMS.register("silk_cape", SilkCapeItem::new);
    public static final DeferredHolder<Item, Item> WOOL_CAPE = ITEMS.register("wool_cape", WoolCapeItem::new);
    public static final DeferredHolder<Item, Item> DENIM_CAPE = ITEMS.register("denim_cape", DenimCapeItem::new);

    // Pants
    public static final DeferredHolder<Item, Item> COTTON_PANTS = ITEMS.register("cotton_pants", CottonPantsItem::new);
    public static final DeferredHolder<Item, Item> SILK_PANTS = ITEMS.register("silk_pants", SilkPantsItem::new);
    public static final DeferredHolder<Item, Item> WOOL_PANTS = ITEMS.register("wool_pants", WoolPantsItem::new);
    public static final DeferredHolder<Item, Item> DENIM_PANTS = ITEMS.register("denim_pants", DenimPantsItem::new);

    public static final DeferredHolder<Item, Item> COTTON_SHORTS = ITEMS.register("cotton_shorts", CottonShortsItem::new);
    public static final DeferredHolder<Item, Item> SILK_SHORTS = ITEMS.register("silk_shorts", SilkShortsItem::new);
    public static final DeferredHolder<Item, Item> WOOL_SHORTS = ITEMS.register("wool_shorts", WoolShortsItem::new);
    public static final DeferredHolder<Item, Item> DENIM_SHORTS = ITEMS.register("denim_shorts", DenimShortsItem::new);

    public static final DeferredHolder<Item, Item> OVERALLS = ITEMS.register("overalls", OverallsItem::new);

    // Skirt
    public static final DeferredHolder<Item, Item> COTTON_SKIRT = ITEMS.register("cotton_skirt", CottonSkirtItem::new);

    // Thigh Highs
    public static final DeferredHolder<Item, Item> COTTON_THIGH_HIGHS = ITEMS.register("cotton_thigh_highs", CottonThighHighsItem::new);
    public static final DeferredHolder<Item, Item> SILK_THIGH_HIGHS = ITEMS.register("silk_thigh_highs", SilkThighHighsItem::new);
    public static final DeferredHolder<Item, Item> WOOL_THIGH_HIGHS = ITEMS.register("wool_thigh_highs", WoolThighHighsItem::new);

    //Materials
    public static final DeferredHolder<Item, Item> COTTON_CLOTH = ITEMS.register("cotton_cloth", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_CLOTH = ITEMS.register("silk_cloth", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_CLOTH = ITEMS.register("wool_cloth", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> DENIM_CLOTH = ITEMS.register("denim_cloth", SimpleQualityItem::new);

    // Complex Items
    public static final DeferredHolder<Item, Item> COTTON_UPPERWEAR_BASE = ITEMS.register("cotton_upperwear_base", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> COTTON_UPPERWEAR_BASE_BUTTONS = ITEMS.register("cotton_upperwear_base_buttons", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> COTTON_UPPERWEAR_BASE_ZIPPER = ITEMS.register("cotton_upperwear_base_zipper", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> COTTON_SLEEVE_SHORT = ITEMS.register("cotton_sleeve_short", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> COTTON_SLEEVE_LONG = ITEMS.register("cotton_sleeve_long", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> COTTON_PANT_LEG = ITEMS.register("cotton_pant_leg", SimpleQualityItem::new);

    public static final DeferredHolder<Item, Item> SILK_UPPERWEAR_BASE = ITEMS.register("silk_upperwear_base", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_UPPERWEAR_BASE_BUTTONS = ITEMS.register("silk_upperwear_base_buttons", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_UPPERWEAR_BASE_ZIPPER = ITEMS.register("silk_upperwear_base_zipper", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_SLEEVE_SHORT = ITEMS.register("silk_sleeve_short", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_SLEEVE_LONG = ITEMS.register("silk_sleeve_long", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> SILK_PANT_LEG = ITEMS.register("silk_pant_leg", SimpleQualityItem::new);

    public static final DeferredHolder<Item, Item> WOOL_UPPERWEAR_BASE = ITEMS.register("wool_upperwear_base", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_UPPERWEAR_BASE_BUTTONS = ITEMS.register("wool_upperwear_base_buttons", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_UPPERWEAR_BASE_ZIPPER = ITEMS.register("wool_upperwear_base_zipper", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_SLEEVE_SHORT = ITEMS.register("wool_sleeve_short", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_SLEEVE_LONG = ITEMS.register("wool_sleeve_long", SimpleQualityItem::new);
    public static final DeferredHolder<Item, Item> WOOL_PANT_LEG = ITEMS.register("wool_pant_leg", SimpleQualityItem::new);

    public static final DeferredHolder<Item, Item> DENIM_PANT_LEG = ITEMS.register("denim_pant_leg", SimpleQualityItem::new);

    // Dye
    public static final DeferredHolder<Item, Item> CHROMATIC_BLOOM_FRUIT = ITEMS.register("chromatic_bloom_fruit", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> CHROMATIC_DUST = ITEMS.register("chromatic_dust", () -> new Item(new Item.Properties().rarity(Rarity.RARE).stacksTo(1)));
    public static final DeferredHolder<Item, Item> WITCHROOT_FRUIT = ITEMS.register("witchroot_fruit", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> WITCHROOT_FRUIT_COOKED = ITEMS.register("witchroot_fruit_cooked", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> STARBLOOM_FRUIT = ITEMS.register("starbloom_fruit", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> COTTON_SEEDS = ITEMS.register("cotton_seeds", () -> new ItemNameBlockItem(WeaversParadiseBlocks.COTTON_BUSH.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> WILD_COTTON = ITEMS.register("wild_cotton", () -> new BlockItem(WeaversParadiseBlocks.WILD_COTTON.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> CHROMATIC_BLOOM = ITEMS.register("chromatic_bloom", () -> new BlockItem(WeaversParadiseBlocks.CHROMATIC_BLOOM.get(), new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> WITCHROOT = ITEMS.register("witchroot", () -> new BlockItem(WeaversParadiseBlocks.WITCHROOT.get(), new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> STARBLOOM = ITEMS.register("starbloom", () -> new BlockItem(WeaversParadiseBlocks.STARBLOOM.get(), new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> CHROMA_FLOWER = ITEMS.register("chroma_flower", () -> new BlockItem(WeaversParadiseBlocks.CHROMA_FLOWER.get(), new Item.Properties().rarity(Rarity.RARE)));
    public static final DeferredHolder<Item, Item> BUTTON = ITEMS.register("button", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> LEATHER_STRIPS = ITEMS.register("leather_strips", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> KOZINAKI = ITEMS.register("gozinaki", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(3.0f).build())));
    public static final DeferredHolder<Item, Item> BELL = ITEMS.register("bell", ChokerAccessoryItem::new);
    public static final DeferredHolder<Item, Item> RING = ITEMS.register("ring", ChokerAccessoryItem::new);
    public static final DeferredHolder<Item, Item> CAT_RING = ITEMS.register("cat_ring", ChokerAccessoryItem::new);
    public static final DeferredHolder<Item, Item> HEART = ITEMS.register("heart", ChokerAccessoryItem::new);
    public static final DeferredHolder<Item, Item> PLATE = ITEMS.register("plate", ChokerAccessoryItem::new);
    public static final DeferredHolder<Item, Item> FISH = ITEMS.register("fish", ChokerAccessoryItem::new);

    public static final DeferredHolder<Item, Item> LEATHER_GLOVES = ITEMS.register("leather_gloves", () -> new LeatherGlovesItem());
    public static final DeferredHolder<Item, Item> PLAYER_PLUSHIE = ITEMS.register("player_plushie", () -> new PlushieItem(WeaversParadiseBlocks.PLUSHIE.get()));
    public static final DeferredHolder<Item, Item> PLAYER_PLUSHIE_RENAME_TOKEN = ITEMS.register("player_plushie_rename_token", PlushieRenameTokenItem::new);

    public static final DeferredHolder<Item, Item> DYE_CORE = ITEMS.register("dye_core", DyeCoreItem::new);
    public static final DeferredHolder<Item, Item> BOTTLED_DYE = ITEMS.register("bottled_dye", BottledDyeItem::new);

    // Model Replacers
    public static final DeferredHolder<Item, Item> COSMETIC_HEAD = ITEMS.register("cosmetic_head", () -> new CosmeticPartItem(CosmeticSlot.HEAD));
    public static final DeferredHolder<Item, Item> COSMETIC_BODY = ITEMS.register("cosmetic_body", () -> new CosmeticPartItem(CosmeticSlot.BODY));
    public static final DeferredHolder<Item, Item> COSMETIC_LEGS = ITEMS.register("cosmetic_legs", () -> new CosmeticPartItem(CosmeticSlot.LEGS));
    public static final DeferredHolder<Item, Item> COSMETIC_BOOTS = ITEMS.register("cosmetic_boots", () -> new CosmeticPartItem(CosmeticSlot.BOOTS));
    public static final DeferredHolder<Item, Item> COSMETIC_ADDITIONAL_HEAD = ITEMS.register("cosmetic_additional_head", () -> new CosmeticPartItem(CosmeticSlot.ADDITIONAL_HEAD));
    public static final DeferredHolder<Item, Item> COSMETIC_ADDITIONAL_BODY = ITEMS.register("cosmetic_additional_body", () -> new CosmeticPartItem(CosmeticSlot.ADDITIONAL_BODY));
    public static final DeferredHolder<Item, Item> COSMETIC_ADDITIONAL_LEGS = ITEMS.register("cosmetic_additional_legs", () -> new CosmeticPartItem(CosmeticSlot.ADDITIONAL_LEGS));
    public static final DeferredHolder<Item, Item> COSMETIC_ADDITIONAL_BOOTS = ITEMS.register("cosmetic_additional_boots", () -> new CosmeticPartItem(CosmeticSlot.ADDITIONAL_BOOTS));
    public static final DeferredHolder<Item, Item> CUSTOM_ARMOR_COSMETICS = ITEMS.register("custom_armor_cosmetics", CustomCosmeticItem::new);
    public static final DeferredHolder<Item, Item> ASTOLFO_COSMETICS = ITEMS.register("astolfo_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "astolfo")));
    public static final DeferredHolder<Item, Item> BRIDGET_COSMETICS = ITEMS.register("bridget_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "bridget")));
    public static final DeferredHolder<Item, Item> FELIX_COSMETICS = ITEMS.register("felix_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "felix")));
    public static final DeferredHolder<Item, Item> GRIFFITH_COSMETICS = ITEMS.register("griffith_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "griffith")));
    public static final DeferredHolder<Item, Item> NIKO_COSMETICS = ITEMS.register("niko_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "niko")));
    public static final DeferredHolder<Item, Item> GABRIEL_COSMETICS = ITEMS.register("gabriel_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "gabriel")));
    public static final DeferredHolder<Item, Item> GISELLE_COSMETICS = ITEMS.register("giselle_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "giselle")));
    public static final DeferredHolder<Item, Item> MIKKELA_COSMETICS = ITEMS.register("mikkela_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "mikkela")));
    public static final DeferredHolder<Item, Item> EXPIE_COSMETICS = ITEMS.register("expie_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "expie")));
    public static final DeferredHolder<Item, Item> GASTER_COSMETICS = ITEMS.register("gaster_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "gaster")));
    public static final DeferredHolder<Item, Item> RALSEI_COSMETICS = ITEMS.register("ralsei_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "ralsei")));
    public static final DeferredHolder<Item, Item> MINOS_PRIME_COSMETICS = ITEMS.register("minos_prime_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "minos_prime")));
    public static final DeferredHolder<Item, Item> JAYA_UTOMO_COSMETICS = ITEMS.register("jaya_utomo_cosmetics", () -> new RegistryCosmeticItem(ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, "jaya_utomo")));

    // Miscellaneous
    public static final DeferredHolder<Item, Item> BLAHAJ = ITEMS.register(WeaversParadiseBlocks.BLAHAJ.getId().getPath(), () -> new BlahajBlockItem(WeaversParadiseBlocks.BLAHAJ.get()));

    public static final DeferredHolder<Item, Item> FLAG = ITEMS.register("flag_base", () -> new FlagItem("default"));
    public static final DeferredHolder<Item, Item> FLAG_AGENDER = ITEMS.register("flag_agender", () -> new FlagItem("agender"));
    public static final DeferredHolder<Item, Item> FLAG_AROACE = ITEMS.register("flag_aroace", () -> new FlagItem("aroace"));
    public static final DeferredHolder<Item, Item> FLAG_AROMANTIC = ITEMS.register("flag_aromantic", () -> new FlagItem("aromantic"));
    public static final DeferredHolder<Item, Item> FLAG_ASEXUAL = ITEMS.register("flag_asexual", () -> new FlagItem("asexual"));
    public static final DeferredHolder<Item, Item> FLAG_BISEXUAL = ITEMS.register("flag_bisexual", () -> new FlagItem("bisexual"));
    public static final DeferredHolder<Item, Item> FLAG_DEMIBOY = ITEMS.register("flag_demiboy", () -> new FlagItem("demiboy"));
    public static final DeferredHolder<Item, Item> FLAG_DEMIGENDER = ITEMS.register("flag_demigender", () -> new FlagItem("demigender"));
    public static final DeferredHolder<Item, Item> FLAG_DEMIGIRL = ITEMS.register("flag_demigirl", () -> new FlagItem("demigirl"));
    public static final DeferredHolder<Item, Item> FLAG_GAY = ITEMS.register("flag_gay", () -> new FlagItem("gay"));
    public static final DeferredHolder<Item, Item> FLAG_GENDERFLUID = ITEMS.register("flag_genderfluid", () -> new FlagItem("genderfluid"));
    public static final DeferredHolder<Item, Item> FLAG_GENDERQUEER = ITEMS.register("flag_genderqueer", () -> new FlagItem("genderqueer"));
    public static final DeferredHolder<Item, Item> FLAG_INTERSEX = ITEMS.register("flag_intersex", () -> new FlagItem("intersex"));
    public static final DeferredHolder<Item, Item> FLAG_LESBIAN = ITEMS.register("flag_lesbian", () -> new FlagItem("lesbian"));
    public static final DeferredHolder<Item, Item> FLAG_NONBINARY = ITEMS.register("flag_nonbinary", () -> new FlagItem("nonbinary"));
    public static final DeferredHolder<Item, Item> FLAG_PANSEXUAL = ITEMS.register("flag_pansexual", () -> new FlagItem("pansexual"));
    public static final DeferredHolder<Item, Item> FLAG_PRIDE = ITEMS.register("flag_pride", () -> new FlagItem("pride"));
    public static final DeferredHolder<Item, Item> FLAG_TRANS = ITEMS.register("flag_trans", () -> new FlagItem("trans"));
    public static final DeferredHolder<Item, Item> FLAG_TRANSFEMININE = ITEMS.register("flag_transfeminine", () -> new FlagItem("transfeminine"));
    public static final DeferredHolder<Item, Item> FLAG_TRANSMASCULINE = ITEMS.register("flag_transmasculine", () -> new FlagItem("transmasculine"));

    public static final DeferredHolder<Item, Item> COMBO_THREAD = ITEMS.register("combo_thread", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SPEED_THREAD = ITEMS.register("speed_thread", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> PRECISION_NEEDLE = ITEMS.register("precision_needle", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> NEEDLE = ITEMS.register("needle", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> THREADED_NEEDLE = ITEMS.register("threaded_needle", () -> new Item(new Item.Properties().stacksTo(1).craftRemainder(NEEDLE.get())));

    public static final DeferredHolder<Item, Item> WEAVERS_SHEARS = ITEMS.register("weavers_shears", WeaversShearsItem::new);

    public static final DeferredHolder<Item, Item> CLOTHCRAFTING = ITEMS.register(
            "clothcrafting_station", () -> new BlockItem(WeaversParadiseBlocks.CLOTHCRAFTING.get(), new Item.Properties())
    );

    public static final DeferredHolder<Item, Item> SPINNING_JENNY = ITEMS.register("spinning_jenny", () -> new BlockItem(WeaversParadiseBlocks.SPINNING_JENNY.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> DYEMAKING = ITEMS.register("dyemaking_block", () -> new BlockItem(WeaversParadiseBlocks.DYEMAKING.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> COSMETIC_STITCHING_TABLE = ITEMS.register("cosmetic_stitching_table", () -> new BlockItem(WeaversParadiseBlocks.COSMETIC_STITCHING_TABLE.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> DYEING_BARREL = ITEMS.register("dyeing_barrel", () -> new BlockItem(WeaversParadiseBlocks.DYEING_BARREL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> EMPTY_SPOOL = ITEMS.register("empty_spool", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> COTTON_SPOOL = ITEMS.register("cotton_spool", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> WOOL_SPOOL = ITEMS.register("wool_spool", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SILK_SPOOL = ITEMS.register("silk_spool", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> DENIM_SPOOL = ITEMS.register("denim_spool", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> RAW_COTTON = ITEMS.register("raw_cotton", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> COTTON_BOLL = ITEMS.register("cotton_boll", CottonBollItem::new);
    public static final DeferredHolder<Item, Item> MORTAR_AND_PESTLE = ITEMS.register("mortar_and_pestle", MortarAndPestleItem::new);
    public static final DeferredHolder<Item, Item> PESTLE = ITEMS.register("pestle", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> PURE_DYE = ITEMS.register("pure_dye", PigmentItem::new);
    public static final DeferredHolder<Item, Item> BASE_STENCIL = ITEMS.register("base_stencil", () -> new StencilItem("default"));
    public static final DeferredHolder<Item, Item> HALF_STENCIL = ITEMS.register("half_stencil", () -> new StencilItem("half"));
    public static final DeferredHolder<Item, Item> CHECKERS_STENCIL = ITEMS.register("checkers_stencil", () -> new StencilItem("checkers"));
    public static final DeferredHolder<Item, Item> CHECKERS_SMALL_STENCIL = ITEMS.register("checkers_small_stencil", () -> new StencilItem("checkers_small"));
    public static final DeferredHolder<Item, Item> LINES_VERTICAL_STENCIL = ITEMS.register("lines_vertical_stencil", () -> new StencilItem("vertical_lines"));
    public static final DeferredHolder<Item, Item> LINES_SMALL_STENCIL = ITEMS.register("lines_small_stencil", () -> new StencilItem("small_lines"));
    public static final DeferredHolder<Item, Item> LINES_BIG_STENCIL = ITEMS.register("lines_big_stencil", () -> new StencilItem("big_lines"));
    public static final DeferredHolder<Item, Item> CROSS_STENCIL = ITEMS.register("cross_stencil", () -> new StencilItem("cross"));
    public static final DeferredHolder<Item, Item> PAWS_STENCIL = ITEMS.register("paws_stencil", () -> new StencilItem("paws"));
    public static final DeferredHolder<Item, Item> STAR_STENCIL = ITEMS.register("star_stencil", () -> new StencilItem("stars"));
    public static final DeferredHolder<Item, Item> DIRT_STENCIL = ITEMS.register("dirt_stencil", () -> new StencilItem("dirt"));
    public static final DeferredHolder<Item, Item> FLOWER_STENCIL = ITEMS.register("flower_stencil", () -> new StencilItem("flowers"));
    public static final DeferredHolder<Item, Item> CREEPER_STENCIL = ITEMS.register("creeper_stencil", () -> new StencilItem("creeper"));
    public static final DeferredHolder<Item, Item> ARMOR_LOOTBOX = ITEMS.register("armor_lootbox", ArmorLootboxItemNeoForge::new);

    public static void register(IEventBus modEventBus) {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CLOTHCRAFTING = CLOTHCRAFTING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WEAVERS_SHEARS = WEAVERS_SHEARS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SPINNING_JENNY = SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYEMAKING = DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_STITCHING_TABLE = COSMETIC_STITCHING_TABLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYEING_BARREL = DYEING_BARREL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.EMPTY_SPOOL = EMPTY_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SPOOL = COTTON_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SPOOL = WOOL_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SPOOL = SILK_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_SPOOL = DENIM_SPOOL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RAW_COTTON = RAW_COTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_BOLL = COTTON_BOLL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MORTAR_AND_PESTLE = MORTAR_AND_PESTLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PESTLE = PESTLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PURE_DYE = PURE_DYE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BASE_STENCIL = BASE_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.HALF_STENCIL = HALF_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHECKERS_STENCIL = CHECKERS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHECKERS_SMALL_STENCIL = CHECKERS_SMALL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_VERTICAL_STENCIL = LINES_VERTICAL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_SMALL_STENCIL = LINES_SMALL_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LINES_BIG_STENCIL = LINES_BIG_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CROSS_STENCIL = CROSS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PAWS_STENCIL = PAWS_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STAR_STENCIL = STAR_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DIRT_STENCIL = DIRT_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLOWER_STENCIL = FLOWER_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CREEPER_STENCIL = CREEPER_STENCIL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.ARMOR_LOOTBOX = ARMOR_LOOTBOX;
        for (Map.Entry<ResourceLocation, ResourceLocation> entry : MigrationHelper.getAlias().entrySet()) {
            ITEMS.addAlias(entry.getKey(), entry.getValue());
        }

        ITEMS.register(modEventBus);

        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.POMPON_HAT = POMPON_HAT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.USHANKA = USHANKA;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CAP = CAP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHOKER = CHOKER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SHIRT = COTTON_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SHIRT = SILK_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_T_SHIRT = COTTON_T_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_T_SHIRT = WOOL_T_SHIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_LONG_SLEEVE = COTTON_LONG_SLEEVE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SWEATER = SWEATER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED = COTTON_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED = SILK_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED = WOOL_CROP_TOP_LONG_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED = COTTON_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED = SILK_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED = WOOL_CROP_TOP_SHORT_SLEEVED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP = COTTON_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_COLD_SHOULDER_TOP = SILK_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP = WOOL_COLD_SHOULDER_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PONCHO = PONCHO;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_HOODIE = COTTON_HOODIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_HOODIE = WOOL_HOODIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.TANK_TOP = TANK_TOP;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_VEST = WOOL_VEST;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_HAND_WARMERS = COTTON_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_HAND_WARMERS = SILK_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_HAND_WARMERS = WOOL_HAND_WARMERS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CAPE = COTTON_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CAPE = SILK_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CAPE = WOOL_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_CAPE = DENIM_CAPE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_PANTS = COTTON_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_PANTS = SILK_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_PANTS = WOOL_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_PANTS = DENIM_PANTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SHORTS = COTTON_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SHORTS = SILK_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SHORTS = WOOL_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_SHORTS = DENIM_SHORTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.OVERALLS = OVERALLS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SKIRT = COTTON_SKIRT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_THIGH_HIGHS = COTTON_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_THIGH_HIGHS = SILK_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_THIGH_HIGHS = WOOL_THIGH_HIGHS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_CLOTH = COTTON_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_CLOTH = SILK_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_CLOTH = WOOL_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_CLOTH = DENIM_CLOTH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE = COTTON_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE_BUTTONS = COTTON_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_UPPERWEAR_BASE_ZIPPER = COTTON_UPPERWEAR_BASE_ZIPPER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SLEEVE_SHORT = COTTON_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SLEEVE_LONG = COTTON_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_PANT_LEG = COTTON_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE = SILK_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE_BUTTONS = SILK_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_UPPERWEAR_BASE_ZIPPER = SILK_UPPERWEAR_BASE_ZIPPER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SLEEVE_SHORT = SILK_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_SLEEVE_LONG = SILK_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SILK_PANT_LEG = SILK_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE = WOOL_UPPERWEAR_BASE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE_BUTTONS = WOOL_UPPERWEAR_BASE_BUTTONS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_UPPERWEAR_BASE_ZIPPER = WOOL_UPPERWEAR_BASE_ZIPPER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SLEEVE_SHORT = WOOL_SLEEVE_SHORT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_SLEEVE_LONG = WOOL_SLEEVE_LONG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WOOL_PANT_LEG = WOOL_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DENIM_PANT_LEG = DENIM_PANT_LEG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT = CHROMATIC_BLOOM_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_DUST = CHROMATIC_DUST;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT_FRUIT = WITCHROOT_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT_FRUIT_COOKED = WITCHROOT_FRUIT_COOKED;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STARBLOOM_FRUIT = STARBLOOM_FRUIT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COTTON_SEEDS = COTTON_SEEDS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WILD_COTTON = WILD_COTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMATIC_BLOOM = CHROMATIC_BLOOM;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.WITCHROOT = WITCHROOT;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.STARBLOOM = STARBLOOM;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CHROMA_FLOWER = CHROMA_FLOWER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BUTTON = BUTTON;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LEATHER_STRIPS = LEATHER_STRIPS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.KOZINAKI = KOZINAKI;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BELL = BELL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RING = RING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CAT_RING = CAT_RING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.HEART = HEART;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLATE = PLATE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FISH = FISH;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.LEATHER_GLOVES = LEATHER_GLOVES;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLAYER_PLUSHIE = PLAYER_PLUSHIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PLAYER_PLUSHIE_RENAME_TOKEN = PLAYER_PLUSHIE_RENAME_TOKEN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.DYE_CORE = DYE_CORE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BOTTLED_DYE = BOTTLED_DYE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_HEAD = COSMETIC_HEAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_BODY = COSMETIC_BODY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_LEGS = COSMETIC_LEGS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_BOOTS = COSMETIC_BOOTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_HEAD = COSMETIC_ADDITIONAL_HEAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_BODY = COSMETIC_ADDITIONAL_BODY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_LEGS = COSMETIC_ADDITIONAL_LEGS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COSMETIC_ADDITIONAL_BOOTS = COSMETIC_ADDITIONAL_BOOTS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.CUSTOM_ARMOR_COSMETICS = CUSTOM_ARMOR_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.ASTOLFO_COSMETICS = ASTOLFO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BRIDGET_COSMETICS = BRIDGET_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FELIX_COSMETICS = FELIX_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GRIFFITH_COSMETICS = GRIFFITH_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.NIKO_COSMETICS = NIKO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GABRIEL_COSMETICS = GABRIEL_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GISELLE_COSMETICS = GISELLE_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MIKKELA_COSMETICS = MIKKELA_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.EXPIE_COSMETICS = EXPIE_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.GASTER_COSMETICS = GASTER_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.RALSEI_COSMETICS = RALSEI_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.MINOS_PRIME_COSMETICS = MINOS_PRIME_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.JAYA_UTOMO_COSMETICS = JAYA_UTOMO_COSMETICS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.BLAHAJ = BLAHAJ;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG = FLAG;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AGENDER = FLAG_AGENDER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AROACE = FLAG_AROACE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_AROMANTIC = FLAG_AROMANTIC;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_ASEXUAL = FLAG_ASEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_BISEXUAL = FLAG_BISEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIBOY = FLAG_DEMIBOY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIGENDER = FLAG_DEMIGENDER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_DEMIGIRL = FLAG_DEMIGIRL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GAY = FLAG_GAY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GENDERFLUID = FLAG_GENDERFLUID;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_GENDERQUEER = FLAG_GENDERQUEER;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_INTERSEX = FLAG_INTERSEX;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_LESBIAN = FLAG_LESBIAN;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_NONBINARY = FLAG_NONBINARY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_PANSEXUAL = FLAG_PANSEXUAL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_PRIDE = FLAG_PRIDE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANS = FLAG_TRANS;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANSFEMININE = FLAG_TRANSFEMININE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.FLAG_TRANSMASCULINE = FLAG_TRANSMASCULINE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.COMBO_THREAD = COMBO_THREAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.SPEED_THREAD = SPEED_THREAD;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.PRECISION_NEEDLE = PRECISION_NEEDLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.NEEDLE = NEEDLE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseItems.THREADED_NEEDLE = THREADED_NEEDLE;
    }
}
