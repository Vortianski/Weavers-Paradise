package xox.labvorty.weaversparadise.neoforge.init;

import xox.labvorty.weaversparadise.block.entities.SpinningJennyBlockEntity;
import xox.labvorty.weaversparadise.block.entities.DyemakingBlockEntity;
import xox.labvorty.weaversparadise.block.entities.DyeingBarrelBlockEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import xox.labvorty.weaversparadise.block.entities.PlushieBlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.entities.BlahajBlockEntity;
import xox.labvorty.weaversparadise.block.entities.ClothcraftingBlockEntity;

public class WeaversParadiseBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PlushieBlockEntity>> PLUSHIE = BLOCK_ENTITIES.register("plushie", () -> BlockEntityType.Builder.of(PlushieBlockEntity::new, WeaversParadiseBlocks.PLUSHIE.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlahajBlockEntity>> BLAHAJ = BLOCK_ENTITIES.register(
            "blahaj",
            () -> BlockEntityType.Builder.of(
                    BlahajBlockEntity::new,
                    WeaversParadiseBlocks.BLAHAJ.get()
            ).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ClothcraftingBlockEntity>> CLOTHCRAFTING = BLOCK_ENTITIES.register(
            "clothcrafting",
            () -> BlockEntityType.Builder.of(
                    ClothcraftingBlockEntity::new,
                    WeaversParadiseBlocks.CLOTHCRAFTING.get()
            ).build(null)
    );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpinningJennyBlockEntity>> SPINNING_JENNY = BLOCK_ENTITIES.register("spinning_jenny", () -> BlockEntityType.Builder.of(SpinningJennyBlockEntity::new, WeaversParadiseBlocks.SPINNING_JENNY.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DyemakingBlockEntity>> DYEMAKING = BLOCK_ENTITIES.register("dyemaking", () -> BlockEntityType.Builder.of(DyemakingBlockEntity::new, WeaversParadiseBlocks.DYEMAKING.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DyeingBarrelBlockEntity>> DYEING_BARREL = BLOCK_ENTITIES.register("dyeing", () -> BlockEntityType.Builder.of(DyeingBarrelBlockEntity::new, WeaversParadiseBlocks.DYEING_BARREL.get()).build(null));

    public static void register(IEventBus modEventBus) {
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.SPINNING_JENNY_BE = SPINNING_JENNY;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.DYEMAKING_BE = DYEMAKING;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.DYEING_BARREL_BE = DYEING_BARREL;
        BLOCK_ENTITIES.register(modEventBus);
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.PLUSHIE_BE = PLUSHIE;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.BLAHAJ_BE = BLAHAJ;
        xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities.CLOTHCRAFTING_BE = CLOTHCRAFTING;
    }
}
