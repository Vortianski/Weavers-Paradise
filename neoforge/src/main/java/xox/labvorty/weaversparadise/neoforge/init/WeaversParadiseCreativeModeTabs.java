package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.vortylib.data.creative_tab.ExpandableCreativeTab;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.components.SingleSidedClothingData;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.WeaversUtilities;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerAccessoryItem;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedBlockItem;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;
import xox.labvorty.weaversparadise.items.dye.DyeCoreItem;
import xox.labvorty.weaversparadise.items.dye.PigmentItem;
import xox.labvorty.weaversparadise.items.materials.SimpleQualityItem;
import xox.labvorty.weaversparadise.items.misc.PlushieItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WeaversParadiseCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CLOTHING = CREATIVE_MODE_TABS.register(
            "clothing",
            () -> ExpandableCreativeTab.builder()
                    .addGroup(
                            "pompon_hat",
                            WeaversParadiseItems.POMPON_HAT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.POMPON_HAT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "ushanka",
                            WeaversParadiseItems.USHANKA.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.USHANKA.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cap",
                            WeaversParadiseItems.CAP.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.CAP.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "choker",
                            WeaversParadiseItems.CHOKER.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.CHOKER.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_shirt",
                            WeaversParadiseItems.COTTON_SHIRT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_SHIRT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_shirt",
                            WeaversParadiseItems.SILK_SHIRT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_SHIRT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_t_shirt",
                            WeaversParadiseItems.COTTON_T_SHIRT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_T_SHIRT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_t_shirt",
                            WeaversParadiseItems.WOOL_T_SHIRT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_T_SHIRT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_long_sleeve",
                            WeaversParadiseItems.COTTON_LONG_SLEEVE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_LONG_SLEEVE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "sweater",
                            WeaversParadiseItems.SWEATER.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SWEATER.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_crop_top_long_sleeved",
                            WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_crop_top_long_sleeved",
                            WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_crop_top_long_sleeved",
                            WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_crop_top_short_sleeved",
                            WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_crop_top_short_sleeved",
                            WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_crop_top_short_sleeved",
                            WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_cold_shoulder_top",
                            WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_cold_shoulder_top",
                            WeaversParadiseItems.SILK_COLD_SHOULDER_TOP.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_COLD_SHOULDER_TOP.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_cold_shoulder_top",
                            WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "poncho",
                            WeaversParadiseItems.PONCHO.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.PONCHO.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_hoodie",
                            WeaversParadiseItems.COTTON_HOODIE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_HOODIE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_hoodie",
                            WeaversParadiseItems.WOOL_HOODIE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_HOODIE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "tank_top",
                            WeaversParadiseItems.TANK_TOP.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.TANK_TOP.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_vest",
                            WeaversParadiseItems.WOOL_VEST.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_VEST.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_hand_warmers",
                            WeaversParadiseItems.COTTON_HAND_WARMERS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_HAND_WARMERS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_hand_warmers",
                            WeaversParadiseItems.SILK_HAND_WARMERS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_HAND_WARMERS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_hand_warmers",
                            WeaversParadiseItems.WOOL_HAND_WARMERS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_HAND_WARMERS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_cape",
                            WeaversParadiseItems.COTTON_CAPE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_CAPE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_cape",
                            WeaversParadiseItems.SILK_CAPE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_CAPE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_cape",
                            WeaversParadiseItems.WOOL_CAPE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_CAPE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "denim_cape",
                            WeaversParadiseItems.DENIM_CAPE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.DENIM_CAPE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_pants",
                            WeaversParadiseItems.COTTON_PANTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_PANTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_pants",
                            WeaversParadiseItems.SILK_PANTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_PANTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_pants",
                            WeaversParadiseItems.WOOL_PANTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_PANTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "denim_pants",
                            WeaversParadiseItems.DENIM_PANTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.DENIM_PANTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_shorts",
                            WeaversParadiseItems.COTTON_SHORTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_SHORTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_shorts",
                            WeaversParadiseItems.SILK_SHORTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_SHORTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_shorts",
                            WeaversParadiseItems.WOOL_SHORTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_SHORTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "denim_shorts",
                            WeaversParadiseItems.DENIM_SHORTS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.DENIM_SHORTS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "overalls",
                            WeaversParadiseItems.OVERALLS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.OVERALLS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_skirt",
                            WeaversParadiseItems.COTTON_SKIRT.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_SKIRT.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cotton_thigh_highs",
                            WeaversParadiseItems.COTTON_THIGH_HIGHS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.COTTON_THIGH_HIGHS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "silk_thigh_highs",
                            WeaversParadiseItems.SILK_THIGH_HIGHS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.SILK_THIGH_HIGHS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "wool_thigh_highs",
                            WeaversParadiseItems.WOOL_THIGH_HIGHS.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.WOOL_THIGH_HIGHS.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "blahaj",
                            WeaversParadiseItems.BLAHAJ.get().getDefaultInstance(),
                            getDoubleSidedVariants(
                                    WeaversParadiseItems.BLAHAJ.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "cosmetic_parts",
                            CosmeticRegistry.partVariants().getFirst(),
                            CosmeticRegistry.partVariants()
                    )
                    .addGroup(
                            "armor_cosmetics",
                            WeaversParadiseItems.ASTOLFO_COSMETICS.get().getDefaultInstance(),
                            WeaversUtilities.getArmorCosmetics()
                    )
                    .addGroup(
                            "bell",
                            WeaversParadiseItems.BELL.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.BELL.get())
                    )
                    .addGroup(
                            "plate",
                            WeaversParadiseItems.PLATE.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.PLATE.get())
                    )
                    .addGroup(
                            "ring",
                            WeaversParadiseItems.RING.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.RING.get())
                    )
                    .addGroup(
                            "cat_ring",
                            WeaversParadiseItems.CAT_RING.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.CAT_RING.get())
                    )
                    .addGroup(
                            "heart",
                            WeaversParadiseItems.HEART.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.HEART.get())
                    )
                    .addGroup(
                            "fish",
                            WeaversParadiseItems.FISH.get().getDefaultInstance(),
                            ChokerAccessoryItem.getVariants(WeaversParadiseItems.FISH.get())
                    )
                    .addItems(WeaversParadiseItems.LEATHER_GLOVES.get().getDefaultInstance())
                    .title(Component.translatable("weaversparadise.creative_mode.clothing"))
                    .icon(() -> WeaversParadiseItems.COTTON_SHIRT.get().getDefaultInstance())
                    .build()
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MATERIALS = CREATIVE_MODE_TABS.register(
            "materials",
            () -> ExpandableCreativeTab.builder()
                    .addGroup(
                            "cotton_cloth",
                            WeaversParadiseItems.COTTON_CLOTH.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_CLOTH.get())
                    )
                    .addGroup(
                            "cotton_upperwear_base",
                            WeaversParadiseItems.COTTON_UPPERWEAR_BASE.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_UPPERWEAR_BASE.get())
                    )
                    .addGroup(
                            "cotton_upperwear_base_buttons",
                            WeaversParadiseItems.COTTON_UPPERWEAR_BASE_BUTTONS.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_UPPERWEAR_BASE_BUTTONS.get())
                    )
                    .addGroup(
                            "cotton_upperwear_base_zipper",
                            WeaversParadiseItems.COTTON_UPPERWEAR_BASE_ZIPPER.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_UPPERWEAR_BASE_ZIPPER.get())
                    )
                    .addGroup(
                            "cotton_sleeve_short",
                            WeaversParadiseItems.COTTON_SLEEVE_SHORT.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_SLEEVE_SHORT.get())
                    )
                    .addGroup(
                            "cotton_sleeve_long",
                            WeaversParadiseItems.COTTON_SLEEVE_LONG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_SLEEVE_LONG.get())
                    )
                    .addGroup(
                            "cotton_pant_leg",
                            WeaversParadiseItems.COTTON_PANT_LEG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.COTTON_PANT_LEG.get())
                    )
                    .addGroup(
                            "silk_cloth",
                            WeaversParadiseItems.SILK_CLOTH.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_CLOTH.get())
                    )
                    .addGroup(
                            "silk_upperwear_base",
                            WeaversParadiseItems.SILK_UPPERWEAR_BASE.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_UPPERWEAR_BASE.get())
                    )
                    .addGroup(
                            "silk_upperwear_base_buttons",
                            WeaversParadiseItems.SILK_UPPERWEAR_BASE_BUTTONS.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_UPPERWEAR_BASE_BUTTONS.get())
                    )
                    .addGroup(
                            "silk_upperwear_base_zipper",
                            WeaversParadiseItems.SILK_UPPERWEAR_BASE_ZIPPER.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_UPPERWEAR_BASE_ZIPPER.get())
                    )
                    .addGroup(
                            "silk_sleeve_short",
                            WeaversParadiseItems.SILK_SLEEVE_SHORT.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_SLEEVE_SHORT.get())
                    )
                    .addGroup(
                            "silk_sleeve_long",
                            WeaversParadiseItems.SILK_SLEEVE_LONG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_SLEEVE_LONG.get())
                    )
                    .addGroup(
                            "silk_pant_leg",
                            WeaversParadiseItems.SILK_PANT_LEG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.SILK_PANT_LEG.get())
                    )
                    .addGroup(
                            "wool_cloth",
                            WeaversParadiseItems.WOOL_CLOTH.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_CLOTH.get())
                    )
                    .addGroup(
                            "wool_upperwear_base",
                            WeaversParadiseItems.WOOL_UPPERWEAR_BASE.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_UPPERWEAR_BASE.get())
                    )
                    .addGroup(
                            "wool_upperwear_base_buttons",
                            WeaversParadiseItems.WOOL_UPPERWEAR_BASE_BUTTONS.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_UPPERWEAR_BASE_BUTTONS.get())
                    )
                    .addGroup(
                            "wool_upperwear_base_zipper",
                            WeaversParadiseItems.WOOL_UPPERWEAR_BASE_ZIPPER.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_UPPERWEAR_BASE_ZIPPER.get())
                    )
                    .addGroup(
                            "wool_sleeve_short",
                            WeaversParadiseItems.WOOL_SLEEVE_SHORT.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_SLEEVE_SHORT.get())
                    )
                    .addGroup(
                            "wool_sleeve_long",
                            WeaversParadiseItems.WOOL_SLEEVE_LONG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_SLEEVE_LONG.get())
                    )
                    .addGroup(
                            "wool_pant_leg",
                            WeaversParadiseItems.WOOL_PANT_LEG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.WOOL_PANT_LEG.get())
                    )
                    .addGroup(
                            "denim_cloth",
                            WeaversParadiseItems.DENIM_CLOTH.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.DENIM_CLOTH.get())
                    )
                    .addGroup(
                            "denim_pant_leg",
                            WeaversParadiseItems.DENIM_PANT_LEG.get().getDefaultInstance(),
                            getQualityVariants(WeaversParadiseItems.DENIM_PANT_LEG.get())
                    )
                    .title(Component.translatable("weaversparadise.creative_mode.materials"))
                    .icon(() -> WeaversParadiseItems.COTTON_CLOTH.get().getDefaultInstance())
                    .build()
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MISCELLANEOUS = CREATIVE_MODE_TABS.register(
            "miscellaneous",
            () -> ExpandableCreativeTab.builder()
                    .addGroup(
                            "dye_core",
                            WeaversParadiseItems.DYE_CORE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.DYE_CORE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "bottled_dye",
                            WeaversParadiseItems.BOTTLED_DYE.get().getDefaultInstance(),
                            getVariantItem(
                                    WeaversParadiseItems.BOTTLED_DYE.get(),
                                    WeaversUtilities.dyeTypes
                            )
                    )
                    .addGroup(
                            "pigments",
                            WeaversParadiseItems.PURE_DYE.get().getDefaultInstance(),
                            PigmentItem.getColorVariants(WeaversParadiseItems.PURE_DYE.get())
                    )
                    .addGroup(
                            "player_plushies",
                            PlushieItem.createPlushie(Optional.of("Vortianski"), Optional.empty()),
                            WeaversUtilities.getPlayerPlushies()
                    )
                    .addItems(
                            WeaversParadiseItems.CLOTHCRAFTING.get().getDefaultInstance(),
                            WeaversParadiseItems.SPINNING_JENNY.get().getDefaultInstance(),
                            WeaversParadiseItems.DYEMAKING.get().getDefaultInstance(),
                            WeaversParadiseItems.DYEING_BARREL.get().getDefaultInstance(),
                            WeaversParadiseItems.COSMETIC_STITCHING_TABLE.get().getDefaultInstance(),
                            WeaversParadiseItems.MORTAR_AND_PESTLE.get().getDefaultInstance(),
                            WeaversParadiseItems.PESTLE.get().getDefaultInstance(),
                            WeaversParadiseItems.NEEDLE.get().getDefaultInstance(),
                            WeaversParadiseItems.THREADED_NEEDLE.get().getDefaultInstance(),
                            WeaversParadiseItems.WEAVERS_SHEARS.get().getDefaultInstance(),
                            WeaversParadiseItems.ARMOR_LOOTBOX.get().getDefaultInstance(),
                            WeaversParadiseItems.PLAYER_PLUSHIE_RENAME_TOKEN.get().getDefaultInstance(),
                            WeaversParadiseItems.RAW_COTTON.get().getDefaultInstance(),
                            WeaversParadiseItems.COTTON_BOLL.get().getDefaultInstance(),
                            WeaversParadiseItems.EMPTY_SPOOL.get().getDefaultInstance(),
                            WeaversParadiseItems.COTTON_SPOOL.get().getDefaultInstance(),
                            WeaversParadiseItems.WOOL_SPOOL.get().getDefaultInstance(),
                            WeaversParadiseItems.SILK_SPOOL.get().getDefaultInstance(),
                            WeaversParadiseItems.DENIM_SPOOL.get().getDefaultInstance(),
                            WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT.get().getDefaultInstance(),
                            WeaversParadiseItems.CHROMATIC_DUST.get().getDefaultInstance(),
                            WeaversParadiseItems.WITCHROOT_FRUIT.get().getDefaultInstance(),
                            WeaversParadiseItems.WITCHROOT_FRUIT_COOKED.get().getDefaultInstance(),
                            WeaversParadiseItems.STARBLOOM_FRUIT.get().getDefaultInstance(),
                            WeaversParadiseItems.COTTON_SEEDS.get().getDefaultInstance(),
                            WeaversParadiseItems.WILD_COTTON.get().getDefaultInstance(),
                            WeaversParadiseItems.CHROMATIC_BLOOM.get().getDefaultInstance(),
                            WeaversParadiseItems.WITCHROOT.get().getDefaultInstance(),
                            WeaversParadiseItems.STARBLOOM.get().getDefaultInstance(),
                            WeaversParadiseItems.CHROMA_FLOWER.get().getDefaultInstance(),
                            WeaversParadiseItems.BUTTON.get().getDefaultInstance(),
                            WeaversParadiseItems.LEATHER_STRIPS.get().getDefaultInstance(),
                            WeaversParadiseItems.KOZINAKI.get().getDefaultInstance(),
                            WeaversParadiseItems.COMBO_THREAD.get().getDefaultInstance(),
                            WeaversParadiseItems.SPEED_THREAD.get().getDefaultInstance(),
                            WeaversParadiseItems.PRECISION_NEEDLE.get().getDefaultInstance()
                    )
                    .addGroup(
                            "stencils",
                            WeaversParadiseItems.BASE_STENCIL.get().getDefaultInstance(),
                            List.of(
                                    WeaversParadiseItems.BASE_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.HALF_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.CHECKERS_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.CHECKERS_SMALL_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.LINES_VERTICAL_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.LINES_SMALL_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.LINES_BIG_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.CROSS_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.PAWS_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.STAR_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.DIRT_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.FLOWER_STENCIL.get().getDefaultInstance(),
                                    WeaversParadiseItems.CREEPER_STENCIL.get().getDefaultInstance()
                            )
                    )
                    .addGroup(
                            "flags",
                            WeaversParadiseItems.FLAG.get().getDefaultInstance(),
                            WeaversUtilities.getFlags()
                    )
                    .title(Component.translatable("weaversparadise.creative_mode.misc"))
                    .icon(() -> WeaversParadiseItems.ARMOR_LOOTBOX.get().getDefaultInstance())
                    .build()
    );

    private static List<ItemStack> getQualityVariants(Item item) {
        List<ItemStack> itemStacks = new ArrayList<>();

        if (item instanceof SimpleQualityItem) {
            for (int i = 0; i <= 10; i++) {
                ItemStack itemStack = item.getDefaultInstance();
                itemStack.set(WeaversParadiseComponents.QUALITY.get(), i);
                itemStacks.add(itemStack);
            }
        }

        return itemStacks;
    }

    private static List<ItemStack> getVariantItem(Item item, List<String> variants) {
        List<ItemStack> itemStacks = new ArrayList<>();
        if (item instanceof SingleSidedClothingItem) {
            itemStacks = getSingleSidedVariants(item, variants);
        }

        if (item instanceof DoubleSidedClothingItem || item instanceof DoubleSidedBlockItem) {
            itemStacks = getDoubleSidedVariants(item, variants);
        }

        if (item instanceof DyeCoreItem || item instanceof BottledDyeItem) {
            itemStacks = getDyeVariants(item, variants);
        }

        return itemStacks;
    }

    private static List<ItemStack> getDyeVariants(Item item, List<String> variants) {
        List<ItemStack> itemStacks = new ArrayList<>();

        for (String variant : variants) {
            int primary = 0xFFFFFFFF;
            int secondary = 0xFFFFFFFF;
            ItemStack itemStack = item.getDefaultInstance();
            itemStack.set(
                    WeaversParadiseComponents.DYE_ITEM_DATA.get(),
                    new DyeItemData(
                            variant,
                            primary,
                            secondary,
                            15
                    )
            );
            itemStacks.add(itemStack);
        }

        return itemStacks;
    }

    private static List<ItemStack> getSingleSidedVariants(Item item, List<String> variants) {
        List<ItemStack> items = new ArrayList<>();

        for (String variant : variants) {
            ItemStack itemStack = new ItemStack(item);

            SingleSidedClothingData current = itemStack.get(
                    WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get()
            );

            if (current == null) {
                continue;
            }

            ClothingSideData side = current.side();

            ClothingSideData newSide = new ClothingSideData(
                    side.stencil(),
                    variant,
                    variant,
                    side.colorPrimaryOne(),
                    side.colorPrimaryTwo(),
                    side.colorSecondaryOne(),
                    side.colorSecondaryTwo(),
                    side.lightValueOne(),
                    side.lightValueTwo()
            );

            itemStack.set(
                    WeaversParadiseComponents.SINGLE_SIDED_CLOTHING_DATA.get(),
                    new SingleSidedClothingData(
                            newSide,
                            current.flag(),
                            current.additionalData()
                    )
            );

            items.add(itemStack);
        }

        return items;
    }

    private static List<ItemStack> getDoubleSidedVariants(Item item, List<String> variants) {
        List<ItemStack> items = new ArrayList<>();

        for (String variant : variants) {
            ItemStack itemStack = new ItemStack(item);

            DoubleSidedClothingData current = itemStack.get(
                    WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get()
            );

            if (current == null) {
                continue;
            }

            ClothingSideData left = current.left();
            ClothingSideData right = current.right();

            ClothingSideData newLeft = new ClothingSideData(
                    left.stencil(),
                    variant,
                    variant,
                    left.colorPrimaryOne(),
                    left.colorPrimaryTwo(),
                    left.colorSecondaryOne(),
                    left.colorSecondaryTwo(),
                    left.lightValueOne(),
                    left.lightValueTwo()
            );

            ClothingSideData newRight = new ClothingSideData(
                    right.stencil(),
                    variant,
                    variant,
                    right.colorPrimaryOne(),
                    right.colorPrimaryTwo(),
                    right.colorSecondaryOne(),
                    right.colorSecondaryTwo(),
                    right.lightValueOne(),
                    right.lightValueTwo()
            );

            itemStack.set(
                    WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                    new DoubleSidedClothingData(
                            newLeft,
                            newRight,
                            current.flag(),
                            current.additionalData()
                    )
            );

            items.add(itemStack);
        }

        return items;
    }
}
