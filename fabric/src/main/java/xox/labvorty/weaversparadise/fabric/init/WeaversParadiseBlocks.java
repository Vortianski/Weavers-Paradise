package xox.labvorty.weaversparadise.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.block.*;

public class WeaversParadiseBlocks {
    public static Block BLAHAJ = register(
            "blahaj",
            new BlahajBlock(
                    BlockBehaviour.Properties.of()
                            .noTerrainParticles()
                            .sound(SoundType.WOOL)
                            .noOcclusion()
                            .strength(0.5f)
            )
    );

    public static final Block PLUSHIE = register("player_plushie", new PlushieBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL).noOcclusion().strength(0.5f).noTerrainParticles()));
    public static final Block COTTON_BUSH = register("cotton_bush", new CottonBush(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.CROP).instabreak().noCollission().randomTicks().pushReaction(PushReaction.DESTROY)));
    public static final Block WILD_COTTON = register("wild_cotton", new WildCottonPlant());
    public static final Block CHROMATIC_BLOOM = register("chromatic_bloom", new ChromaticBloom());
    public static final Block CHROMA_FLOWER = register("chroma_flower", new ChromaFlowerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final Block WITCHROOT = register("witchroot", new CeilingPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final Block STARBLOOM = register("starbloom", new StarbloomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

    public static final Block CLOTHCRAFTING = register(
            "clothcrafting_station",
            new ClothcraftingBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.NORMAL).sound(SoundType.WOOD).strength(1.0f, 10.0f).noOcclusion())
    );

    public static final Block SPINNING_JENNY = register("spinning_jenny", new SpinningJennyBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));
    public static final Block DYEMAKING = register("dyemaking_block", new DyemakingBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));
    public static final Block DYEING_BARREL = register("dyeing_barrel", new DyeingBarrelBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(1.0f).noOcclusion()));

    public static final Block COSMETIC_STITCHING_TABLE = register(
            "cosmetic_stitching_table",
            new CosmeticStitchingTableBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(2.0F))
    );

    public static Block register(String name, Block block) {
        return Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(WeaversParadiseMod.MOD_ID, name),
                block
        );
    }

    public static void register() {}
}
