package xox.labvorty.weaversparadise.fabric.init;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import xox.labvorty.weaversparadise.cinit.WeaversParadisePlantTypes;
import xox.labvorty.weaversparadise.effects.ChromaticShiftEffect;

public class WeaversParadisePlantRegistration {
    public static final Holder<MobEffect> CHROMATIC_SHIFT = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, ResourceLocation.fromNamespaceAndPath("weaversparadise", "chromatic_shift"), new ChromaticShiftEffect());
    public static final SimpleParticleType STARBLOOM = Registry.register(BuiltInRegistries.PARTICLE_TYPE, ResourceLocation.fromNamespaceAndPath("weaversparadise", "starbloom"), FabricParticleTypes.simple());

    public static void register() {
        WeaversParadisePlantTypes.CHROMATIC_SHIFT = () -> CHROMATIC_SHIFT;
        WeaversParadisePlantTypes.STARBLOOM = () -> STARBLOOM;
    }
}
