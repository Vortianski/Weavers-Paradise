package xox.labvorty.weaversparadise;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import xox.labvorty.vortylib.data.text.ComponentFormatter;
import xox.labvorty.vortylib.data.text.GlyphState;
import xox.labvorty.vortylib.data.text.TextEffects;
import xox.labvorty.weaversparadise.compat.WeaversParadiseCommonCompatibilities;

public final class WeaversParadiseMod {
    public static final String MOD_ID = "weaversparadise";
    private static WeaversParadisePlatform platform;

    public static void init(WeaversParadisePlatform p) {
        platform = p;
        if (platform.isModLoaded("guided") && !platform.isServer()) {
            WeaversParadiseCommonCompatibilities.registerGuided();
        }

        registerGradient("curseforge", 0xF16436, 0xFFA060);
        registerGradient("modrinth", 0x149E50, 0x1BD96A);
        registerGradient("disable", 0x8c000e, 0xd10015);
    }

    private static void registerGradient(String name, int from, int to) {
        TextEffects.register(
                ResourceLocation.fromNamespaceAndPath("weaversparadise", name),
                true,
                params -> {
                    float f = 0.4F * params.f("f", 1F);
                    float w = 0.07F * params.f("w", 1F);

                    return glyph -> {
                        float phase = glyph.time * f - glyph.phase(w);
                        float progress = 0.5F + 0.5F * Mth.sin(phase * GlyphState.TAU);

                        glyph.color = ComponentFormatter.lerpColor(
                                from,
                                to,
                                progress
                        ) & 0xFFFFFF;
                    };
                }
        );
    }
}
