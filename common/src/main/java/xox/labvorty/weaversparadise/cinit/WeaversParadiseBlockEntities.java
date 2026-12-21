package xox.labvorty.weaversparadise.cinit;

import xox.labvorty.weaversparadise.block.entities.DyeingBarrelBlockEntity;

import xox.labvorty.weaversparadise.block.entities.DyemakingBlockEntity;

import xox.labvorty.weaversparadise.block.entities.SpinningJennyBlockEntity;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;

import java.util.function.Supplier;

public class WeaversParadiseBlockEntities {
    public static Supplier<BlockEntityType<PlushieBlockEntity>> PLUSHIE_BE;
    public static Supplier<BlockEntityType<BlahajBlockEntity>> BLAHAJ_BE;
    public static Supplier<BlockEntityType<ClothcraftingBlockEntity>> CLOTHCRAFTING_BE;
    public static Supplier<BlockEntityType<SpinningJennyBlockEntity>> SPINNING_JENNY_BE;
    public static Supplier<BlockEntityType<DyemakingBlockEntity>> DYEMAKING_BE;
    public static Supplier<BlockEntityType<DyeingBarrelBlockEntity>> DYEING_BARREL_BE;
}
