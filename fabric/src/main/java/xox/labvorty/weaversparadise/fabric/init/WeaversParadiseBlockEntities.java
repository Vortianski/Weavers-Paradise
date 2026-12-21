package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;
import xox.labvorty.weaversparadise.block.entities.DyeingBarrelBlockEntity;
import xox.labvorty.weaversparadise.block.entities.DyemakingBlockEntity;
import xox.labvorty.weaversparadise.block.entities.SpinningJennyBlockEntity;

public class WeaversParadiseBlockEntities {
    public static final BlockEntityType<PlushieBlockEntity> PLUSHIE = register("plushie", BlockEntityType.Builder.of(PlushieBlockEntity::new, WeaversParadiseBlocks.PLUSHIE));
    public static final BlockEntityType<BlahajBlockEntity> BLAHAJ = register(
            "blahaj",
            BlockEntityType.Builder.of(
                    BlahajBlockEntity::new,
                    WeaversParadiseBlocks.BLAHAJ
            )
    );

    public static final BlockEntityType<ClothcraftingBlockEntity> CLOTHCRAFTING = register(
            "clothcrafting",
            BlockEntityType.Builder.of(
                    ClothcraftingBlockEntity::new,
                    WeaversParadiseBlocks.CLOTHCRAFTING
            )
    );

    public static final BlockEntityType<SpinningJennyBlockEntity> SPINNING_JENNY = register("spinning_jenny", BlockEntityType.Builder.of(SpinningJennyBlockEntity::new, WeaversParadiseBlocks.SPINNING_JENNY));
    public static final BlockEntityType<DyemakingBlockEntity> DYEMAKING = register("dyemaking", BlockEntityType.Builder.of(DyemakingBlockEntity::new, WeaversParadiseBlocks.DYEMAKING));
    public static final BlockEntityType<DyeingBarrelBlockEntity> DYEING_BARREL = register("dyeing", BlockEntityType.Builder.of(DyeingBarrelBlockEntity::new, WeaversParadiseBlocks.DYEING_BARREL));

    public static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType.Builder<T> builder) {
        return Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                builder.build(null)
        );
    }

    public static void register() {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.CLOTHCRAFTING_BE = () -> CLOTHCRAFTING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.SPINNING_JENNY_BE = () -> SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.DYEMAKING_BE = () -> DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.DYEING_BARREL_BE = () -> DYEING_BARREL;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.PLUSHIE_BE = () -> PLUSHIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.BLAHAJ_BE = () -> BLAHAJ;
    }
}
