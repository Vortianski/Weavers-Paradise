package xox.labvorty.weaversparadise.neoforge.init;

import xox.labvorty.weaversparadise.block.SpinningJennyBlock;
import xox.labvorty.weaversparadise.block.DyemakingBlock;
import xox.labvorty.weaversparadise.block.DyeingBarrelBlock;

import net.minecraft.world.level.block.Block;
import xox.labvorty.weaversparadise.block.PlushieBlock;
import net.minecraft.world.level.material.MapColor;
import xox.labvorty.weaversparadise.block.CottonBush;
import xox.labvorty.weaversparadise.block.WildCottonPlant;
import xox.labvorty.weaversparadise.block.ChromaticBloom;
import xox.labvorty.weaversparadise.block.ChromaFlowerBlock;
import xox.labvorty.weaversparadise.block.CeilingPlantBlock;
import xox.labvorty.weaversparadise.block.StarbloomBlock;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.BlahajBlock;
import xox.labvorty.weaversparadise.block.ClothcraftingBlock;

public class WeaversParadiseBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.createBlocks(WeaversParadiseMod.MOD_ID);
    public static final DeferredHolder<Block, Block> BLAHAJ = BLOCKS.register(
            "blahaj",
            () -> new BlahajBlock(
                    BlockBehaviour.Properties.of()
                            .noTerrainParticles()
                            .sound(SoundType.WOOL)
                            .noOcclusion()
                            .strength(0.5f)
            )
    );
    public static final DeferredHolder<Block, Block> PLUSHIE = BLOCKS.register("player_plushie", () -> new PlushieBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().strength(0.5f).noTerrainParticles()));
    public static final DeferredHolder<Block, Block> COTTON_BUSH = BLOCKS.register("cotton_bush", () -> new CottonBush(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.CROP).instabreak().noCollission().randomTicks().pushReaction(PushReaction.DESTROY)));
    public static final DeferredHolder<Block, Block> WILD_COTTON = BLOCKS.register("wild_cotton", () -> new WildCottonPlant());
    public static final DeferredHolder<Block, Block> CHROMATIC_BLOOM = BLOCKS.register("chromatic_bloom", () -> new ChromaticBloom());
    public static final DeferredHolder<Block, Block> CHROMA_FLOWER = BLOCKS.register("chroma_flower", () -> new ChromaFlowerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final DeferredHolder<Block, Block> WITCHROOT = BLOCKS.register("witchroot", () -> new CeilingPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final DeferredHolder<Block, Block> STARBLOOM = BLOCKS.register("starbloom", () -> new StarbloomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

    public static final DeferredHolder<Block, Block> CLOTHCRAFTING = BLOCKS.register(
            "clothcrafting_station",
            () -> new ClothcraftingBlock(
                    BlockBehaviour.Properties.of().pushReaction(PushReaction.NORMAL).sound(SoundType.WOOD).strength(1.0f, 10.0f).noOcclusion()
            )
    );
    public static final DeferredHolder<Block, Block> SPINNING_JENNY = BLOCKS.register("spinning_jenny", () -> new SpinningJennyBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));
    public static final DeferredHolder<Block, Block> DYEMAKING = BLOCKS.register("dyemaking_block", () -> new DyemakingBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));
    public static final DeferredHolder<Block, Block> DYEING_BARREL = BLOCKS.register("dyeing_barrel", () -> new DyeingBarrelBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));
}
