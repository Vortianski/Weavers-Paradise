package xox.labvorty.weaversparadise.neoforge.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.weaversparadise.cinit.WeaversParadisePlantTypes;
import xox.labvorty.weaversparadise.effects.ChromaticShiftEffect;

public class WeaversParadisePlantRegistration {
    private static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, "weaversparadise");
    private static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(Registries.PARTICLE_TYPE, "weaversparadise");
    public static final DeferredHolder<MobEffect, MobEffect> CHROMATIC_SHIFT = EFFECTS.register("chromatic_shift", ChromaticShiftEffect::new);
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> STARBLOOM = PARTICLES.register("starbloom", () -> new SimpleParticleType(false));

    public static void register(IEventBus bus) {
        WeaversParadisePlantTypes.CHROMATIC_SHIFT = () -> CHROMATIC_SHIFT;
        WeaversParadisePlantTypes.STARBLOOM = STARBLOOM;
        EFFECTS.register(bus);
        PARTICLES.register(bus);
    }
}
