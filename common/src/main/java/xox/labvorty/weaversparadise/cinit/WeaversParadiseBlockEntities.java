package xox.labvorty.weaversparadise.cinit;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xox.labvorty.weaversparadise.block.entities.*;

import java.util.function.Supplier;

public class WeaversParadiseBlockEntities {
    public static Supplier<BlockEntityType<PlushieBlockEntity>> PLUSHIE_BE;
    public static Supplier<BlockEntityType<BlahajBlockEntity>> BLAHAJ_BE;
    public static Supplier<BlockEntityType<ClothcraftingBlockEntity>> CLOTHCRAFTING_BE;
    public static Supplier<BlockEntityType<SpinningJennyBlockEntity>> SPINNING_JENNY_BE;
    public static Supplier<BlockEntityType<DyemakingBlockEntity>> DYEMAKING_BE;
    public static Supplier<BlockEntityType<DyeingBarrelBlockEntity>> DYEING_BARREL_BE;
}
