package xox.labvorty.weaversparadise.cinit;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.Enchantment;

public final class WeaversParadiseEnchantments {
    public static final ResourceKey<Enchantment> BREATHING_EXERCISE = key("breathing_exercise");
    public static final ResourceKey<Enchantment> GRACEFUL = key("graceful");
    public static final ResourceKey<Enchantment> SOFT_AND_COZY = key("soft_and_cozy");
    public static final ResourceKey<Enchantment> SOUND_MUFFLER = key("sound_muffler");
    public static final ResourceKey<Enchantment> TOUGH_AS_NAILS = key("tough_as_nails");
    public static final ResourceKey<Enchantment> VAMPIRISM = key("vampirism");
    public static final ResourceKey<Enchantment> WATER_STRIDER = key("water_strider");
    public static final ResourceKey<Enchantment> TRAILBLAZER = key("trailblazer");
    public static final ResourceKey<Enchantment> SUREFOOTED = key("surefooted");
    public static final ResourceKey<Enchantment> ENDURANCE = key("endurance");
    public static final ResourceKey<Enchantment> WINDBREAKER = key("windbreaker");
    public static final ResourceKey<Enchantment> STAR_MAN = key("star_man");
    public static final ResourceKey<Enchantment> WAYFARER = key("wayfarer");
    public static final ResourceKey<Enchantment> DETERMINATION = key("determination");
    public static final ResourceKey<Enchantment> CONCEALMENT = key("concealment");

    private static ResourceKey<Enchantment> key(String name) {
        return ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath("weaversparadise", name));
    }
}
