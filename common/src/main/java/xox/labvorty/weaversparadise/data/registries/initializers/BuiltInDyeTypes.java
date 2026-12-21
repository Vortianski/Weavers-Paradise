package xox.labvorty.weaversparadise.data.registries.initializers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.TheEndPortalRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;
import oshi.util.tuples.Pair;
import xox.labvorty.vortylib.data.text.ComponentFormatter;
import xox.labvorty.vortylib.init.VortyLibRenderTypes;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeIcon;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemDyeIcon;

import java.util.List;

public class BuiltInDyeTypes {
    private static final int[] FIXED_SEQUENCE = {
            2, 3, 1, 4, 2, 4, 1, 3, 2, 4,
            3, 1, 2, 3, 4, 1, 2, 4, 3, 1,
            4, 2, 3, 1, 4, 3, 2, 1, 3, 4,
            2, 1, 3, 2, 4, 1, 3, 4, 2, 1,
            4, 3, 2, 4, 1, 3, 2, 1, 4, 3,
            1, 2, 4, 3, 1, 2, 3, 4, 1, 2,
            4, 3, 1, 2, 3, 4, 2, 1, 3, 4,
            2, 1, 4, 3, 2, 1, 3, 4, 2, 1,
            3, 2, 4, 1, 3, 2, 4, 3, 1, 2,
            4, 3, 1, 2, 3, 4, 1, 2, 3, 1
    };

    public static void register() {
        DyeTypeRegistry.register(
                "rainbow",
                new ItemDyeIcon(WeaversParadiseItems.CHROMATIC_BLOOM_FRUIT.get()),
                Component.translatable("weaversparadise.dye_text.rainbow"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;

                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    MutableComponent mutableComponent = Component.empty();

                    String val = dyeData.component().getString();

                    for (int i = 0; i < val.length(); i++) {
                        char c = val.charAt(i);
                        int color = ComponentFormatter.getRainbowColorFromTick(ticks + (3 * i));
                        Component letter = Component.literal(String.valueOf(c)).withColor(color);
                        mutableComponent.append(letter);
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();

                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        float speed = 0.05F;

                        float red = Mth.clamp((float)(Math.sin(ticks * speed) * 0.5 + 0.5), 0, 1);
                        float green = Mth.clamp((float)(Math.sin(ticks * speed + 2 * Math.PI / 3) * 0.5 + 0.5), 0, 1);
                        float blue = Mth.clamp((float)(Math.sin(ticks * speed + 4 * Math.PI / 3) * 0.5 + 0.5), 0, 1);

                        int tRed = (int)(red * 255);
                        int tGreen = (int)(green * 255);
                        int tBlue = (int)(blue * 255);

                        return 255 << 24 | tRed << 16 | tGreen << 8 | tBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "ender",
                new ItemDyeIcon(Items.ENDER_EYE),
                Component.translatable("weaversparadise.dye_text.ender"),
                (dyeData) -> {
                    return dyeData.component().copy().withColor(0x2e2e2e);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        return 255 << 24;
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityEndPortal(
                            TheEndPortalRenderer.END_SKY_LOCATION,
                            renderData.resourceLocation(),
                            TheEndPortalRenderer.END_PORTAL_LOCATION
                    );
                }
        );

        DyeTypeRegistry.register(
                "sculk",
                new ItemDyeIcon(Items.SCULK),
                Component.translatable("weaversparadise.dye_text.sculk"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;

                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    String val = dyeData.component().getString();
                    int length = val.length();
                    int middle = length / 2;

                    int pulseInterval = 70;
                    int pulseDuration = 20;
                    int timeInCycle = ticks % pulseInterval;

                    MutableComponent mutableComponent = Component.empty();

                    for (int i = 0; i < length; i++) {
                        char c = val.charAt(i);

                        int distFromMiddle = Math.abs(i - middle);
                        int pulseStartTick = distFromMiddle * (pulseDuration / Math.max(1, middle));
                        int baseColor = 0x05262D;
                        int pulseColor = 0x00FFFF;
                        int finalColor;

                        if (timeInCycle >= pulseStartTick && timeInCycle <= pulseStartTick + pulseDuration) {
                            float fade = 1.0f - (float)(timeInCycle - pulseStartTick) / pulseDuration;
                            finalColor = ComponentFormatter.blendColors(pulseColor, baseColor, fade);
                        } else {
                            finalColor = baseColor;
                        }

                        MutableComponent letter = Component.literal(String.valueOf(c)).withColor(finalColor);
                        mutableComponent.append(letter);
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();

                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        int pulseInterval = 70;
                        int pulseDuration = 20;
                        int timeInCycle = ticks % pulseInterval;

                        int pulseStartTick = 0;

                        int baseColor = 0xFF05262D;
                        int pulseColorValue = 0xFF00FFFF;

                        if (timeInCycle >= pulseStartTick && timeInCycle <= pulseStartTick + pulseDuration) {
                            float fade = 1.0f - (float)(timeInCycle - pulseStartTick) / pulseDuration;

                            return ComponentFormatter.blendColors(pulseColorValue, baseColor, fade);
                        } else {
                            return baseColor;
                        }
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "biome",
                new ItemDyeIcon(Items.MOSS_BLOCK),
                Component.translatable("weaversparadise.dye_text.biome"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int color = 0xFFFFFF;
                    if (minecraft.player != null && minecraft.level != null) {
                        BlockPos blockPos = new BlockPos((int)minecraft.player.getX(), (int)minecraft.player.getY(), (int)minecraft.player.getZ());
                        color = minecraft.level.getBiome(blockPos).value().getGrassColor(minecraft.player.getX(), minecraft.player.getZ());
                    }

                    return dyeData.component().copy().withColor(color);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int color = 0xFFFFFF;

                        if (minecraft.player != null && minecraft.level != null) {
                            BlockPos blockPos = new BlockPos((int)minecraft.player.getX(), (int)minecraft.player.getY(), (int)minecraft.player.getZ());
                            color = minecraft.level.getBiome(blockPos).value().getGrassColor(minecraft.player.getX(), minecraft.player.getZ());
                        }

                        return 255 << 24 | color;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "glowstone",
                new ItemDyeIcon(Items.GLOWSTONE),
                Component.translatable("weaversparadise.dye_text.glowstone"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;

                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    String val = dyeData.component().getString();
                    int baseRed = 181;
                    int baseGreen = 113;
                    int baseBlue = 66;
                    int glowRed = 248;
                    int glowGreen = 212;
                    int glowBlue = 156;

                    MutableComponent mutableComponent = Component.empty();

                    for (int i = 0; i < val.length(); i++) {
                        char c = val.charAt(i);

                        float t = (float)(Math.sin((ticks + FIXED_SEQUENCE[i % FIXED_SEQUENCE.length]) * 0.5) + 1.0f) / 2.0f;
                        int colorRed = Mth.lerpInt(t, baseRed, glowRed);
                        int colorGreen = Mth.lerpInt(t, baseGreen, glowGreen);
                        int colorBlue = Mth.lerpInt(t, baseBlue, glowBlue);

                        int color = 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;

                        mutableComponent.append(Component.literal(String.valueOf(c)).withColor(color));
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        return dyeDataColor.colorOne();
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "redstone",
                new ItemDyeIcon(Items.REDSTONE),
                Component.translatable("weaversparadise.dye_text.redstone"),
                (dyeData) -> {
                    int minRed = 100;
                    int maxRed = 255;

                    int color = Mth.lerpInt(dyeData.light() / 15.0f, minRed, maxRed);

                    return dyeData.component().copy().withColor(255 << 24 | color << 16);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        int lightValue = dyeDataColor.light();

                        int minRed = 100;
                        int maxRed = 255;

                        int color = Mth.lerpInt(lightValue / 15.0f, minRed, maxRed);
                        return 255 << 24 | color << 16;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "lamp",
                new ItemDyeIcon(Items.REDSTONE_LAMP),
                Component.translatable("weaversparadise.dye_text.lamp"),
                (dyeData) -> {
                    int primaryRed = (dyeData.colorOne() >> 16) & 0xFF;
                    int primaryGreen = (dyeData.colorOne() >> 8) & 0xFF;
                    int primaryBlue = dyeData.colorOne() & 0xFF;

                    int lowestRed = (int)(primaryRed * 0.4);
                    int lowestGreen = (int)(primaryGreen * 0.4);
                    int lowestBlue = (int)(primaryBlue * 0.4);

                    int finalRed = Mth.lerpInt(dyeData.light() / 15.0f, lowestRed, primaryRed);
                    int finalGreen = Mth.lerpInt(dyeData.light() / 15.0f, lowestGreen, primaryGreen);
                    int finalBlue = Mth.lerpInt(dyeData.light() / 15.0f, lowestBlue, primaryBlue);

                    int finalColor = 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;

                    return dyeData.component().copy().withColor(finalColor);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        int colorOne = dyeDataColor.colorOne();
                        int lightValue = dyeDataColor.light();

                        int redOne = (colorOne >> 16) & 0xFF;
                        int greenOne = (colorOne >> 8) & 0xFF;
                        int blueOne = colorOne & 0xFF;

                        int lowestRed = (int)(redOne * 0.4);
                        int lowestGreen = (int)(greenOne * 0.4);
                        int lowestBlue = (int)(blueOne * 0.4);

                        int finalRed = Mth.lerpInt(lightValue / 15.0f, lowestRed, redOne);
                        int finalGreen = Mth.lerpInt(lightValue / 15.0f, lowestGreen, greenOne);
                        int finalBlue = Mth.lerpInt(lightValue / 15.0f, lowestBlue, blueOne);

                        return 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "speed",
                new ItemDyeIcon(Items.SUGAR),
                Component.translatable("weaversparadise.dye_text.speed"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    Vec3 vec3 = new Vec3(0, 0, 0);
                    if (minecraft.player != null) {
                        vec3 = minecraft.player.getDeltaMovement();
                    }
                    double velocity = vec3.lengthSqr();

                    int redOne = (dyeData.colorOne() >> 16) & 0xFF;
                    int greenOne = (dyeData.colorOne() >> 8) & 0xFF;
                    int blueOne = dyeData.colorOne() & 0xFF;

                    int redTwo = (dyeData.colorTwo() >> 16) & 0xFF;
                    int greenTwo = (dyeData.colorTwo() >> 8) & 0xFF;
                    int blueTwo = dyeData.colorTwo() & 0xFF;

                    int finalRed = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), redOne, redTwo);
                    int finalGreen = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), greenOne, greenTwo);
                    int finalBlue = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), blueOne, blueTwo);

                    int finalColor = 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;

                    return dyeData.component().copy().withColor(finalColor);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() ==  1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        Vec3 vec3 = new Vec3(0, 0, 0);
                        if (minecraft.player != null) {
                            vec3 = minecraft.player.getDeltaMovement();
                        }
                        double velocity = vec3.lengthSqr();

                        int colorOne = dyeDataColor.colorOne();
                        int colorTwo = dyeDataColor.colorTwo();

                        int redOne = (colorOne >> 16) & 0xFF;
                        int greenOne = (colorOne >> 8) & 0xFF;
                        int blueOne = colorOne & 0xFF;

                        int redTwo = (colorTwo >> 16) & 0xFF;
                        int greenTwo = (colorTwo >> 8) & 0xFF;
                        int blueTwo = colorTwo & 0xFF;

                        int finalRed = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), redOne, redTwo);
                        int finalGreen = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), greenOne, greenTwo);
                        int finalBlue = Mth.lerpInt((float)Mth.clamp(velocity / 0.029081503190380643, 0, 1), blueOne, blueTwo);

                        return 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "height_bedrock",
                new ItemDyeIcon(Items.PHANTOM_MEMBRANE),
                Component.translatable("weaversparadise.dye_text.height_bedrock"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int absoluteMinimum = -1;
                    int absoluteMaximum = 1;
                    int height = 0;
                    if (minecraft.player != null && minecraft.level != null) {
                        absoluteMinimum = minecraft.level.getMinBuildHeight();
                        absoluteMaximum = minecraft.level.getMaxBuildHeight();
                        height = (int)minecraft.player.getY();
                    }

                    float value = Mth.clamp(((float)height - (float)absoluteMinimum) / ((float)absoluteMaximum - (float)absoluteMinimum), 0, 1);

                    int redOne = (dyeData.colorOne() >> 16) & 0xFF;
                    int greenOne = (dyeData.colorOne() >> 8) & 0xFF;
                    int blueOne = dyeData.colorOne() & 0xFF;

                    int redTwo = (dyeData.colorTwo() >> 16) & 0xFF;
                    int greenTwo = (dyeData.colorTwo() >> 8) & 0xFF;
                    int blueTwo = dyeData.colorTwo() & 0xFF;

                    int finalRed = Mth.lerpInt(value, redOne, redTwo);
                    int finalGreen = Mth.lerpInt(value, greenOne, greenTwo);
                    int finalBlue = Mth.lerpInt(value, blueOne, blueTwo);

                    int finalColor = 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;

                    return dyeData.component().copy().withColor(finalColor);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {

                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "height_sea",
                new ItemDyeIcon(Items.PRISMARINE_CRYSTALS),
                Component.translatable("weaversparadise.dye_text.height_sea"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    double minY = -1;
                    double maxY = 1;
                    double seaY = 0;
                    double playerY = 0;
                    if (minecraft.player != null && minecraft.level != null) {
                        minY = minecraft.level.getMinBuildHeight();
                        maxY = minecraft.level.getMaxBuildHeight();
                        seaY = minecraft.level.getSeaLevel();
                        playerY = minecraft.player.getY();
                    }

                    double distanceAbove = maxY - seaY;
                    double distanceBelow = seaY - minY;
                    double maxDistance = Math.max(distanceAbove, distanceBelow);
                    float value = (float)Mth.clamp(Math.abs(playerY - seaY) / maxDistance, 0, 1);

                    int redOne = (dyeData.colorOne() >> 16) & 0xFF;
                    int greenOne = (dyeData.colorOne() >> 8) & 0xFF;
                    int blueOne = dyeData.colorOne() & 0xFF;

                    int redTwo = (dyeData.colorTwo() >> 16) & 0xFF;
                    int greenTwo = (dyeData.colorTwo() >> 8) & 0xFF;
                    int blueTwo = dyeData.colorTwo() & 0xFF;

                    int finalRed = Mth.lerpInt(value, redOne, redTwo);
                    int finalGreen = Mth.lerpInt(value, greenOne, greenTwo);
                    int finalBlue = Mth.lerpInt(value, blueOne, blueTwo);

                    int finalColor = 255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;

                    return dyeData.component().copy().withColor(finalColor);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        double minY = -1;
                        double maxY = 1;
                        double seaY = 0;
                        double playerY = 0;
                        if (minecraft.player != null && minecraft.level != null) {
                            minY = minecraft.level.getMinBuildHeight();
                            maxY = minecraft.level.getMaxBuildHeight();
                            seaY = minecraft.level.getSeaLevel();
                            playerY = minecraft.player.getY();
                        }

                        double distanceAbove = maxY - seaY;
                        double distanceBelow = seaY - minY;
                        double maxDistance = Math.max(distanceAbove, distanceBelow);
                        float value = (float)Mth.clamp(Math.abs(playerY - seaY) / maxDistance, 0, 1);

                        int colorOne = dyeDataColor.colorOne();
                        int colorTwo = dyeDataColor.colorTwo();

                        int redOne = (colorOne >> 16) & 0xFF;
                        int greenOne = (colorOne >> 8) & 0xFF;
                        int blueOne = colorOne & 0xFF;

                        int redTwo = (colorTwo >> 16) & 0xFF;
                        int greenTwo = (colorTwo >> 8) & 0xFF;
                        int blueTwo = colorTwo & 0xFF;

                        int finalRed = Mth.lerpInt(value, redOne, redTwo);
                        int finalGreen = Mth.lerpInt(value, greenOne, greenTwo);
                        int finalBlue = Mth.lerpInt(value, blueOne, blueTwo);

                        return  255 << 24 | finalRed << 16 | finalGreen << 8 | finalBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "pride",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_PRIDE.get()),
                Component.translatable("weaversparadise.dye_text.pride"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xE40303),
                            (0xFF8C00),
                            (0xFFED00),
                            (0x008026),
                            (0x004DFF),
                            (0x750787)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xE40303),
                                (0xFF8C00),
                                (0xFFED00),
                                (0x008026),
                                (0x004DFF),
                                (0x750787)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "asexual",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_ASEXUAL.get()),
                Component.translatable("weaversparadise.dye_text.asexual"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x2E2E2E),
                            (0xA3A3A3),
                            (0xFFFFFF),
                            (0x800080)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x2E2E2E),
                                (0xA3A3A3),
                                (0xFFFFFF),
                                (0x800080)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "aromantic",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_AROMANTIC.get()),
                Component.translatable("weaversparadise.dye_text.aromantic"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x3DA542),
                            (0xA7D379),
                            (0xFFFFFF),
                            (0xA9A9A9),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x3DA542),
                                (0xA7D379),
                                (0xFFFFFF),
                                (0xA9A9A9),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "aroace",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_AROACE.get()),
                Component.translatable("weaversparadise.dye_text.aroace"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xE28C00),
                            (0xFFD700),
                            (0xFFFFFF),
                            (0x00A4E0),
                            (0x800080)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xE28C00),
                                (0xFFD700),
                                (0xFFFFFF),
                                (0x00A4E0),
                                (0x800080)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "agender",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_AGENDER.get()),
                Component.translatable("weaversparadise.dye_text.agender"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x2E2E2E),
                            (0xB9B9B9),
                            (0xFFFFFF),
                            (0xB8F483),
                            (0xFFFFFF),
                            (0xB9B9B9),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x2E2E2E),
                                (0xB9B9B9),
                                (0xFFFFFF),
                                (0xB8F483),
                                (0xFFFFFF),
                                (0xB9B9B9),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "bisexual",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_BISEXUAL.get()),
                Component.translatable("weaversparadise.dye_text.bisexual"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xD60270),
                            (0xD60270),
                            (0x9B4F96),
                            (0x0038A8),
                            (0x0038A8)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xD60270),
                                (0xD60270),
                                (0x9B4F96),
                                (0x0038A8),
                                (0x0038A8)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "demiboy",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_DEMIBOY.get()),
                Component.translatable("weaversparadise.dye_text.demiboy"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x2E2E2E),
                            (0x7F7F7F),
                            (0x9AD9EB),
                            (0xFFFFFF),
                            (0x9AD9EB),
                            (0x7F7F7F),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x2E2E2E),
                                (0x7F7F7F),
                                (0x9AD9EB),
                                (0xFFFFFF),
                                (0x9AD9EB),
                                (0x7F7F7F),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "demigender",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_DEMIGENDER.get()),
                Component.translatable("weaversparadise.dye_text.demigender"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x2E2E2E),
                            (0x7F7F7F),
                            (0xF9F06B),
                            (0xFFFFFF),
                            (0xF9F06B),
                            (0x7F7F7F),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x2E2E2E),
                                (0x7F7F7F),
                                (0xF9F06B),
                                (0xFFFFFF),
                                (0xF9F06B),
                                (0x7F7F7F),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "demigirl",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_DEMIGIRL.get()),
                Component.translatable("weaversparadise.dye_text.demigirl"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x2E2E2E),
                            (0x7F7F7F),
                            (0xFCACC9),
                            (0xFFFFFF),
                            (0xFCACC9),
                            (0x7F7F7F),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x2E2E2E),
                                (0x7F7F7F),
                                (0xFCACC9),
                                (0xFFFFFF),
                                (0xFCACC9),
                                (0x7F7F7F),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "gay",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_GAY.get()),
                Component.translatable("weaversparadise.dye_text.gay"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x078D70),
                            (0x26CEAA),
                            (0x98E8C1),
                            (0xFFFFFF),
                            (0x7BADE3),
                            (0x5049CC),
                            (0x3D1A78)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x078D70),
                                (0x26CEAA),
                                (0x98E8C1),
                                (0xFFFFFF),
                                (0x7BADE3),
                                (0x5049CC),
                                (0x3D1A78)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "genderfluid",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_GENDERFLUID.get()),
                Component.translatable("weaversparadise.dye_text.genderfluid"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xFF75A2),
                            (0xFFFFFF),
                            (0xBE18D6),
                            (0x2E2E2E),
                            (0x333EBD)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xFF75A2),
                                (0xFFFFFF),
                                (0xBE18D6),
                                (0x2E2E2E),
                                (0x333EBD)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "genderqueer",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_GENDERQUEER.get()),
                Component.translatable("weaversparadise.dye_text.genderqueer"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xB57EDC),
                            (0xFFFFFF),
                            (0x49822B)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xB57EDC),
                                (0xFFFFFF),
                                (0x49822B)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "intersex",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_INTERSEX.get()),
                Component.translatable("weaversparadise.dye_text.intersex"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xFFD800),
                            (0xFFD800),
                            (0x7902AA),
                            (0xFFD800),
                            (0x7902AA),
                            (0xFFD800),
                            (0xFFD800)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xFFD800),
                                (0xFFD800),
                                (0x7902AA),
                                (0xFFD800),
                                (0x7902AA),
                                (0xFFD800),
                                (0xFFD800)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "lesbian",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_LESBIAN.get()),
                Component.translatable("weaversparadise.dye_text.lesbian"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xD62900),
                            (0xFF9B55),
                            (0xFFFFFF),
                            (0xD461A6),
                            (0xA50062)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xD62900),
                                (0xFF9B55),
                                (0xFFFFFF),
                                (0xD461A6),
                                (0xA50062)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "nonbinary",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_NONBINARY.get()),
                Component.translatable("weaversparadise.dye_text.nonbinary"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xFFF430),
                            (0xFFFFFF),
                            (0x9C59D1),
                            (0x2E2E2E)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xFFF430),
                                (0xFFFFFF),
                                (0x9C59D1),
                                (0x2E2E2E)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "pansexual",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_PANSEXUAL.get()),
                Component.translatable("weaversparadise.dye_text.pansexual"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xFF218C),
                            (0xFFD800),
                            (0x21B1FF)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xFF218C),
                                (0xFFD800),
                                (0x21B1FF)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "trans",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_TRANS.get()),
                Component.translatable("weaversparadise.dye_text.trans"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x5BCEFA),
                            (0xF5A9B8),
                            (0xFFFFFF),
                            (0xF5A9B8),
                            (0x5BCEFA)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x5BCEFA),
                                (0xF5A9B8),
                                (0xFFFFFF),
                                (0xF5A9B8),
                                (0x5BCEFA)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "transfeminine",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_TRANSFEMININE.get()),
                Component.translatable("weaversparadise.dye_text.transfeminine"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0x72DFFF),
                            (0xFFE1ED),
                            (0xFFB5D6),
                            (0xFE8CBF),
                            (0xFFB5D6),
                            (0xFFE1ED),
                            (0x72DFFF)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0x72DFFF),
                                (0xFFE1ED),
                                (0xFFB5D6),
                                (0xFE8CBF),
                                (0xFFB5D6),
                                (0xFFE1ED),
                                (0x72DFFF)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "transmasculine",
                new ItemDyeIcon(WeaversParadiseItems.FLAG_TRANSMASCULINE.get()),
                Component.translatable("weaversparadise.dye_text.transmasculine"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            (0xFF8ABE),
                            (0xCEF4FD),
                            (0x9AEBFE),
                            (0x74DFFF),
                            (0x9AEBFE),
                            (0xCEF4FD),
                            (0xFF8ABE)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                (0xFF8ABE),
                                (0xCEF4FD),
                                (0x9AEBFE),
                                (0x74DFFF),
                                (0x9AEBFE),
                                (0xCEF4FD),
                                (0xFF8ABE)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    ResourceLocation mask = ResourceLocation.fromNamespaceAndPath(
                            "weaversparadise",
                            "textures/clothing/mask/" + renderData.clothingType() + "/" + renderData.dyeType() + ".png"
                    );

                    return VortyLibRenderTypes.getEntityTranslucentMask(
                            renderData.resourceLocation(),
                            mask
                    );
                }
        );

        DyeTypeRegistry.register(
                "polychromatic",
                new ItemDyeIcon(WeaversParadiseItems.CHROMATIC_DUST.get()),
                Component.translatable("weaversparadise.dye_text.polychromatic"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            dyeData.colorOne(),
                            ComponentFormatter.hueShift(dyeData.colorOne(), 0.33f),
                            ComponentFormatter.hueShift(dyeData.colorOne(), 0.66f),
                            ComponentFormatter.hueShift(dyeData.colorOne(), 1)
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                dyeDataColor.colorOne(),
                                ComponentFormatter.hueShift(dyeDataColor.colorOne(), 0.33f),
                                ComponentFormatter.hueShift(dyeDataColor.colorOne(), 0.66f),
                                ComponentFormatter.hueShift(dyeDataColor.colorOne(), 1)
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityPolychromatic(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "invisible",
                new ItemDyeIcon(Items.GLASS),
                Component.translatable("weaversparadise.dye_text.invisible"),
                dyeData -> dyeData.component().copy(),
                dyeDataColor -> -1
        );

        DyeTypeRegistry.register(
                "static",
                new ItemDyeIcon(Items.POWDER_SNOW_BUCKET),
                Component.translatable("weaversparadise.dye_text.static"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    String val = dyeData.component().getString();
                    int baseRed = 255;
                    int baseGreen = 255;
                    int baseBlue = 255;
                    int glowRed = 170;
                    int glowGreen = 170;
                    int glowBlue = 170;

                    MutableComponent mutableComponent = Component.empty();

                    for (int i = 0; i < val.length(); i++) {
                        char c = val.charAt(i);

                        float t = (float)(Math.sin((ticks + FIXED_SEQUENCE[i % FIXED_SEQUENCE.length]) * 0.5) + 1.0f) / 2.0f;
                        int colorRed = Mth.lerpInt(t, baseRed, glowRed);
                        int colorGreen = Mth.lerpInt(t, baseGreen, glowGreen);
                        int colorBlue = Mth.lerpInt(t, baseBlue, glowBlue);

                        int color = 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;

                        mutableComponent.append(Component.literal(String.valueOf(c)).withColor(color));
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> -1,
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityStaticNoise(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "crystal",
                new ItemDyeIcon(Items.AMETHYST_SHARD),
                Component.translatable("weaversparadise.dye_text.crystal"),
                (dyeData) -> {
                    return dyeData.component().copy().withColor(dyeData.colorOne());
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        return dyeDataColor.colorOne();
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityCrystal(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "negative",
                new ItemDyeIcon(WeaversParadiseItems.WITCHROOT_FRUIT.get()),
                Component.translatable("weaversparadise.dye_text.negative"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    int primaryRed = (dyeData.colorOne() >> 16) & 0xFF;
                    int primaryGreen = (dyeData.colorOne() >> 8) & 0xFF;
                    int primaryBlue = dyeData.colorOne() & 0xFF;

                    List<Integer> colors = List.of(
                            dyeData.colorOne(),
                            (255 << 24 | (255 - primaryRed) << 16 | (255 - primaryGreen) << 8 | (255 - primaryBlue))
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        int primaryRed = (dyeDataColor.colorOne() >> 16) & 0xFF;
                        int primaryGreen = (dyeDataColor.colorOne() >> 8) & 0xFF;
                        int primaryBlue = dyeDataColor.colorOne() & 0xFF;

                        List<Integer> colors = List.of(
                                dyeDataColor.colorOne(),
                                (255 << 24 | (255 - primaryRed) << 16 | (255 - primaryGreen) << 8 | (255 - primaryBlue))
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityNegative(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "true_negative",
                new ItemDyeIcon(WeaversParadiseItems.WITCHROOT_FRUIT_COOKED.get()),
                Component.translatable("weaversparadise.dye_text.true_negative"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    int primaryRed = (dyeData.colorOne() >> 16) & 0xFF;
                    int primaryGreen = (dyeData.colorOne() >> 8) & 0xFF;
                    int primaryBlue = dyeData.colorOne() & 0xFF;

                    List<Integer> colors = List.of(
                            dyeData.colorOne(),
                            (255 << 24 | (255 - primaryRed) << 16 | (255 - primaryGreen) << 8 | (255 - primaryBlue))
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        int primaryRed = (dyeDataColor.colorOne() >> 16) & 0xFF;
                        int primaryGreen = (dyeDataColor.colorOne() >> 8) & 0xFF;
                        int primaryBlue = dyeDataColor.colorOne() & 0xFF;

                        List<Integer> colors = List.of(
                                dyeDataColor.colorOne(),
                                (255 << 24 | (255 - primaryRed) << 16 | (255 - primaryGreen) << 8 | (255 - primaryBlue))
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityTrueNegative(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "nebula",
                new ItemDyeIcon(Items.DRAGON_BREATH),
                Component.translatable("weaversparadise.dye_text.nebula"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    List<Integer> colors = List.of(
                            0x26103F,
                            0x26103F,
                            0xE673B2,
                            0x4CCCCD,
                            0x8C40A6
                    );

                    return ComponentFormatter.gradientText(dyeData.component().getString(), colors, ticks);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        List<Integer> colors = List.of(
                                0x26103F,
                                0x26103F,
                                0xE673B2,
                                0x4CCCCD,
                                0x8C40A6
                        );

                        return ComponentFormatter.getCycledColor(colors, ticks);
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityNebula(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "colored_sculk",
                new ItemDyeIcon(Items.ECHO_SHARD),
                Component.translatable("weaversparadise.dye_text.sculk"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;

                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }

                    String val = dyeData.component().getString();
                    int length = val.length();
                    int middle = length / 2;

                    int pulseInterval = 70;
                    int pulseDuration = 20;
                    int timeInCycle = ticks % pulseInterval;

                    MutableComponent mutableComponent = Component.empty();

                    for (int i = 0; i < length; i++) {
                        char c = val.charAt(i);

                        int distFromMiddle = Math.abs(i - middle);
                        int pulseStartTick = distFromMiddle * (pulseDuration / Math.max(1, middle));
                        int finalColor;

                        if (timeInCycle >= pulseStartTick && timeInCycle <= pulseStartTick + pulseDuration) {
                            float fade = 1.0f - (float)(timeInCycle - pulseStartTick) / pulseDuration;
                            finalColor = ComponentFormatter.blendColors(dyeData.colorTwo(), dyeData.colorOne(), fade);
                        } else {
                            finalColor = dyeData.colorOne();
                        }

                        MutableComponent letter = Component.literal(String.valueOf(c)).withColor(finalColor);
                        mutableComponent.append(letter);
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();

                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        int pulseInterval = 70;
                        int pulseDuration = 20;
                        int timeInCycle = ticks % pulseInterval;

                        int pulseStartTick = 0;

                        if (timeInCycle >= pulseStartTick && timeInCycle <= pulseStartTick + pulseDuration) {
                            float fade = 1.0f - (float)(timeInCycle - pulseStartTick) / pulseDuration;

                            return ComponentFormatter.blendColors(dyeDataColor.colorTwo(), dyeDataColor.colorOne(), fade);
                        } else {
                            return dyeDataColor.colorOne();
                        }
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "hunger",
                new DyeIcon(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/sprites/hud/food_full.png")),
                Component.translatable("weaversparadise.dye_text.hunger"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int hunger = 20;
                    int maxHunger = 20;
                    if (minecraft.player != null) {
                        hunger = minecraft.player.getFoodData().getFoodLevel();
                    }
                    float l = hunger / (float)maxHunger;

                    int redOne = (dyeData.colorOne() >> 16) & 0xFF;
                    int greenOne = (dyeData.colorOne() >> 8) & 0xFF;
                    int blueOne = dyeData.colorOne() & 0xFF;

                    int redTwo = (dyeData.colorTwo() >> 16) & 0xFF;
                    int greenTwo = (dyeData.colorTwo() >> 8) & 0xFF;
                    int blueTwo = dyeData.colorTwo() & 0xFF;

                    int colorRed = Mth.lerpInt(l, redTwo, redOne);
                    int colorGreen = Mth.lerpInt(l, greenTwo, greenOne);
                    int colorBlue = Mth.lerpInt(l, blueTwo, blueOne);

                    return dyeData.component().copy().withColor(colorRed << 16 | colorGreen << 8 | colorBlue);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int hunger = 20;
                        int maxHunger = 20;
                        if (minecraft.player != null) {
                            hunger = minecraft.player.getFoodData().getFoodLevel();
                        }
                        float l = hunger / (float)maxHunger;

                        int redOne = (dyeDataColor.colorOne() >> 16) & 0xFF;
                        int greenOne = (dyeDataColor.colorOne() >> 8) & 0xFF;
                        int blueOne = dyeDataColor.colorOne() & 0xFF;

                        int redTwo = (dyeDataColor.colorTwo() >> 16) & 0xFF;
                        int greenTwo = (dyeDataColor.colorTwo() >> 8) & 0xFF;
                        int blueTwo = dyeDataColor.colorTwo() & 0xFF;

                        int colorRed = Mth.lerpInt(l, redTwo, redOne);
                        int colorGreen = Mth.lerpInt(l, greenTwo, greenOne);
                        int colorBlue = Mth.lerpInt(l, blueTwo, blueOne);

                        return 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "health",
                new DyeIcon(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/sprites/hud/heart/full.png")),
                Component.translatable("weaversparadise.dye_text.health"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    float health = 20;
                    float maxHealth = 20;
                    if (minecraft.player != null) {
                        health = minecraft.player.getHealth();
                        maxHealth = minecraft.player.getMaxHealth();
                    }
                    float l = health / maxHealth;

                    int redOne = (dyeData.colorOne() >> 16) & 0xFF;
                    int greenOne = (dyeData.colorOne() >> 8) & 0xFF;
                    int blueOne = dyeData.colorOne() & 0xFF;

                    int redTwo = (dyeData.colorTwo() >> 16) & 0xFF;
                    int greenTwo = (dyeData.colorTwo() >> 8) & 0xFF;
                    int blueTwo = dyeData.colorTwo() & 0xFF;

                    int colorRed = Mth.lerpInt(l, redTwo, redOne);
                    int colorGreen = Mth.lerpInt(l, greenTwo, greenOne);
                    int colorBlue = Mth.lerpInt(l, blueTwo, blueOne);

                    return dyeData.component().copy().withColor(colorRed << 16 | colorGreen << 8 | colorBlue);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        float health = 20;
                        float maxHealth = 20;
                        if (minecraft.player != null) {
                            health = minecraft.player.getHealth();
                            maxHealth = minecraft.player.getMaxHealth();
                        }
                        float l = health / maxHealth;

                        int redOne = (dyeDataColor.colorOne() >> 16) & 0xFF;
                        int greenOne = (dyeDataColor.colorOne() >> 8) & 0xFF;
                        int blueOne = dyeDataColor.colorOne() & 0xFF;

                        int redTwo = (dyeDataColor.colorTwo() >> 16) & 0xFF;
                        int greenTwo = (dyeDataColor.colorTwo() >> 8) & 0xFF;
                        int blueTwo = dyeDataColor.colorTwo() & 0xFF;

                        int colorRed = Mth.lerpInt(l, redTwo, redOne);
                        int colorGreen = Mth.lerpInt(l, greenTwo, greenOne);
                        int colorBlue = Mth.lerpInt(l, blueTwo, blueOne);

                        return 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "day_time",
                new ItemDyeIcon(Items.SUNFLOWER),
                Component.translatable("weaversparadise.dye_text.day_time"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int time = 0;
                    if (minecraft.level != null) {
                        time = (int)minecraft.level.getDayTime() % 24000;
                    }

                    float t;
                    if (time >= 6000 && time <= 18000) {
                        t = (time - 6000) / 12000.0f;
                    } else {
                        int wrappedTime = time < 6000 ? time + 24000 : time;
                        t = 1.0f - ((wrappedTime - 18000) / 12000.0f);
                    }

                    int color = ComponentFormatter.lerpColor(0xffdd40, 0x191970, t);

                    return dyeData.component().copy().withColor(color);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int time = 0;
                        if (minecraft.level != null) {
                            time = (int)minecraft.level.getDayTime() % 24000;
                        }

                        float t;
                        if (time >= 6000 && time <= 18000) {
                            t = (time - 6000) / 12000.0f;
                        } else {
                            int wrappedTime = time < 6000 ? time + 24000 : time;
                            t = 1.0f - ((wrappedTime - 18000) / 12000.0f);
                        }

                        return ComponentFormatter.lerpColor(0xffdd40, 0x191970, t);
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "colored_day_time",
                new ItemDyeIcon(Items.CLOCK),
                Component.translatable("weaversparadise.dye_text.day_time"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int time = 0;
                    if (minecraft.level != null) {
                        time = (int)minecraft.level.getDayTime() % 24000;
                    }

                    float t;
                    if (time >= 6000 && time <= 18000) {
                        t = (time - 6000) / 12000.0f;
                    } else {
                        int wrappedTime = time < 6000 ? time + 24000 : time;
                        t = 1.0f - ((wrappedTime - 18000) / 12000.0f);
                    }

                    int color = ComponentFormatter.lerpColor(dyeData.colorOne(), dyeData.colorTwo(), t);

                    return dyeData.component().copy().withColor(color);
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int time = 0;
                        if (minecraft.level != null) {
                            time = (int)minecraft.level.getDayTime() % 24000;
                        }

                        float t;
                        if (time >= 6000 && time <= 18000) {
                            t = (time - 6000) / 12000.0f;
                        } else {
                            int wrappedTime = time < 6000 ? time + 24000 : time;
                            t = 1.0f - ((wrappedTime - 18000) / 12000.0f);
                        }

                        return ComponentFormatter.lerpColor(dyeDataColor.colorOne(), dyeDataColor.colorTwo(), t);
                    }

                    return -1;
                }
        );

        DyeTypeRegistry.register(
                "starfall",
                new ItemDyeIcon(WeaversParadiseItems.STARBLOOM_FRUIT.get()),
                Component.translatable("weaversparadise.dye_text.starfall"),
                (dyeData) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    int ticks = 0;
                    if (minecraft.level != null) {
                        ticks = (int)minecraft.level.getGameTime();
                    }
                    String val = dyeData.component().getString();

                    int baseRed = (dyeData.colorOne() >> 16) & 0xFF;
                    int baseGreen = (dyeData.colorOne() >> 8) & 0xFF;
                    int baseBlue = dyeData.colorOne() & 0xFF;
                    int glowRed = 255;
                    int glowGreen = 255;
                    int glowBlue = 255;

                    MutableComponent mutableComponent = Component.empty();

                    for (int i = 0; i < val.length(); i++) {
                        char c = val.charAt(i);

                        float t = (float)(Math.sin((ticks + FIXED_SEQUENCE[i % FIXED_SEQUENCE.length]) * 0.5) + 1.0f) / 2.0f;
                        int colorRed = Mth.lerpInt(t, baseRed, glowRed);
                        int colorGreen = Mth.lerpInt(t, baseGreen, glowGreen);
                        int colorBlue = Mth.lerpInt(t, baseBlue, glowBlue);

                        int color = 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;

                        mutableComponent.append(Component.literal(String.valueOf(c)).withColor(color));
                    }

                    return mutableComponent;
                },
                (dyeDataColor) -> {
                    if (dyeDataColor.layer() == 1) {
                        Minecraft minecraft = Minecraft.getInstance();
                        int ticks = 0;
                        if (minecraft.level != null) {
                            ticks = (int)minecraft.level.getGameTime();
                        }

                        int baseRed = (dyeDataColor.colorOne() >> 16) & 0xFF;
                        int baseGreen = (dyeDataColor.colorOne() >> 8) & 0xFF;
                        int baseBlue = dyeDataColor.colorOne() & 0xFF;
                        int glowRed = 255;
                        int glowGreen = 255;
                        int glowBlue = 255;

                        float t = (float)(Math.sin((ticks + FIXED_SEQUENCE[0]) * 0.5) + 1.0f) / 2.0f;
                        int colorRed = Mth.lerpInt(t, baseRed, glowRed);
                        int colorGreen = Mth.lerpInt(t, baseGreen, glowGreen);
                        int colorBlue = Mth.lerpInt(t, baseBlue, glowBlue);

                        return 255 << 24 | colorRed << 16 | colorGreen << 8 | colorBlue;
                    }

                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityParallax(
                            renderData.resourceLocation(),
                            TheEndPortalRenderer.END_PORTAL_LOCATION,
                            new Pair<>(0f, 10f),
                            0.7854f,
                            0f,
                            1
                    );
                }
        );

        DyeTypeRegistry.register(
                "chromatic_aberration",
                new ItemDyeIcon(WeaversParadiseItems.CHROMA_FLOWER.get()),
                Component.translatable("weaversparadise.dye_text.chromatic_aberration"),
                (dyeData) -> {
                    return dyeData.component().copy();
                },
                (dyeDataColor) -> {
                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityChromaticAberration(
                            renderData.resourceLocation()
                    );
                }
        );

        DyeTypeRegistry.register(
                "boykisser",
                new ItemDyeIcon(WeaversParadiseItems.CAT_RING.get()),
                Component.translatable("weaversparadise.dye_text.boykisser"),
                (dyeData) -> {
                    return dyeData.component().copy();
                },
                (dyeDataColor) -> {
                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityParallax(
                            renderData.resourceLocation(),
                            ResourceLocation.fromNamespaceAndPath(
                                    "weaversparadise",
                                    "textures/clothing/mask/boykisser.png"
                            ),
                            new Pair<>(100f, 100f),
                            3.14159f,
                            0,
                            10
                    );
                }
        );

        DyeTypeRegistry.register(
                "forcefield",
                new ItemDyeIcon(Items.BARRIER),
                Component.translatable("weaversparadise.dye_text.forcefield"),
                (dyeData) -> {
                    return dyeData.component().copy();
                },
                (dyeDataColor) -> {
                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntityParallax(
                            renderData.resourceLocation(),
                            ResourceLocation.fromNamespaceAndPath(
                                    "minecraft",
                                    "textures/misc/forcefield.png"
                            ),
                            new Pair<>(50f, 50f),
                            0f,
                            0f,
                            10f,
                            new Vector4f(0, 1, 1, 1)
                    );
                }
        );

        DyeTypeRegistry.register(
                "hypnotic",
                new ItemDyeIcon(Items.BARRIER),
                Component.translatable("weaversparadise.dye_text.hypnotic"),
                (dyeData) -> {
                    return dyeData.component().copy();
                },
                (dyeDataColor) -> {
                    return -1;
                },
                (renderData) -> {
                    return VortyLibRenderTypes.getEntitySpiral(
                            renderData.resourceLocation()
                    );
                }
        );

        TieDyeBuiltInDyeTypes.init();
    }
}
