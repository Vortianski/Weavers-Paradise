package xox.labvorty.weaversparadise.data.components;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticSlot;

import java.util.EnumMap;
import java.util.Map;

public class CosmeticPartsData {
    public static final CosmeticPartsData EMPTY = new CosmeticPartsData(Map.of());

    // A plain source ID is the original format. An object contains the full part stack.
    private static final Codec<StoredPart> STORED_PART_CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ResourceLocation.CODEC.fieldOf("source").forGetter(StoredPart::source),
                    ItemStack.CODEC.fieldOf("stack").forGetter(StoredPart::stack)
            ).apply(instance, StoredPart::new));
    public static final Codec<CosmeticPartsData> CODEC = Codec.unboundedMap(
            CosmeticSlot.CODEC, Codec.either(ResourceLocation.CODEC, STORED_PART_CODEC)
    ).xmap(CosmeticPartsData::fromEntries, CosmeticPartsData::entries);
    public static final StreamCodec<RegistryFriendlyByteBuf, CosmeticPartsData> STREAM_CODEC =
            StreamCodec.of(CosmeticPartsData::encode, CosmeticPartsData::decode);

    private final Map<CosmeticSlot, ResourceLocation> parts;
    private final Map<CosmeticSlot, ItemStack> stacks;

    public CosmeticPartsData(Map<CosmeticSlot, ResourceLocation> parts) {
        this(parts, Map.of());
    }

    private CosmeticPartsData(Map<CosmeticSlot, ResourceLocation> parts, Map<CosmeticSlot, ItemStack> stacks) {
        this.parts = Map.copyOf(parts);
        Map<CosmeticSlot, ItemStack> copies = new EnumMap<>(CosmeticSlot.class);
        stacks.forEach((slot, stack) -> copies.put(slot, stack.copy()));
        this.stacks = Map.copyOf(copies);
    }

    public Map<CosmeticSlot, ResourceLocation> parts() {
        return parts;
    }

    public ItemStack partStack(CosmeticSlot slot) {
        ItemStack stored = stacks.get(slot);
        if (stored != null) return stored.copy();

        ResourceLocation source = parts.get(slot);
        return source == null ? ItemStack.EMPTY : CosmeticRegistry.partStack(slot, source);
    }

    public boolean hasStoredStacks() {
        return !stacks.isEmpty();
    }

    public static CosmeticPartsData fromStacks(Map<CosmeticSlot, ItemStack> parts) {
        Map<CosmeticSlot, ResourceLocation> sources = new EnumMap<>(CosmeticSlot.class);
        Map<CosmeticSlot, ItemStack> stored = new EnumMap<>(CosmeticSlot.class);
        for (var entry : parts.entrySet()) {
            CosmeticSlot slot = entry.getKey();
            ItemStack stack = entry.getValue();
            if (stack.isEmpty()) continue;
            if (!CosmeticRegistry.validPart(stack, slot) || stack.getCount() != 1) return EMPTY;

            ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());
            sources.put(slot, source);

            // Only untouched legacy cosplay parts may collapse back to source IDs.
            if (CosmeticRegistry.hasPartFactory(source, slot)
                    || !ItemStack.matches(stack, CosmeticRegistry.partStack(slot, source))) {
                stored.put(slot, stack);
            }
        }
        return new CosmeticPartsData(sources, stored);
    }

    public CosmeticPartsData with(CosmeticSlot slot, ResourceLocation source) {
        Map<CosmeticSlot, ResourceLocation> updated = new EnumMap<>(CosmeticSlot.class);
        updated.putAll(parts);
        Map<CosmeticSlot, ItemStack> stored = new EnumMap<>(CosmeticSlot.class);
        stored.putAll(stacks);
        stored.remove(slot);
        if (source == null) updated.remove(slot);
        else updated.put(slot, source);
        return new CosmeticPartsData(updated, stored);
    }

    private Map<CosmeticSlot, Either<ResourceLocation, StoredPart>> entries() {
        Map<CosmeticSlot, Either<ResourceLocation, StoredPart>> entries = new EnumMap<>(CosmeticSlot.class);
        parts.forEach((slot, source) -> {
            ItemStack stack = stacks.get(slot);
            entries.put(slot, stack == null ? Either.left(source) : Either.right(new StoredPart(source, stack.copy())));
        });
        return entries;
    }

    private static CosmeticPartsData fromEntries(Map<CosmeticSlot, Either<ResourceLocation, StoredPart>> entries) {
        Map<CosmeticSlot, ResourceLocation> sources = new EnumMap<>(CosmeticSlot.class);
        Map<CosmeticSlot, ItemStack> stored = new EnumMap<>(CosmeticSlot.class);
        entries.forEach((slot, entry) -> entry.map(
                source -> sources.put(slot, source),
                part -> {
                    sources.put(slot, part.source());
                    stored.put(slot, part.stack());
                    return part.source();
                }
        ));
        return new CosmeticPartsData(sources, stored);
    }

    private static void encode(RegistryFriendlyByteBuf buffer, CosmeticPartsData data) {
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            ResourceLocation source = data.parts.get(slot);
            buffer.writeBoolean(source != null);
            if (source == null) continue;
            buffer.writeResourceLocation(source);
            ItemStack stack = data.stacks.get(slot);
            buffer.writeBoolean(stack != null);
            if (stack != null) ItemStack.STREAM_CODEC.encode(buffer, stack);
        }
    }

    private static CosmeticPartsData decode(RegistryFriendlyByteBuf buffer) {
        Map<CosmeticSlot, ResourceLocation> sources = new EnumMap<>(CosmeticSlot.class);
        Map<CosmeticSlot, ItemStack> stacks = new EnumMap<>(CosmeticSlot.class);
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            if (!buffer.readBoolean()) continue;
            sources.put(slot, buffer.readResourceLocation());
            if (buffer.readBoolean()) stacks.put(slot, ItemStack.STREAM_CODEC.decode(buffer));
        }
        return new CosmeticPartsData(sources, stacks);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CosmeticPartsData other)) return false;
        if (!parts.equals(other.parts) || !stacks.keySet().equals(other.stacks.keySet())) return false;
        for (CosmeticSlot slot : stacks.keySet()) {
            if (!ItemStack.matches(stacks.get(slot), other.stacks.get(slot))) return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return 31 * parts.hashCode() + stacks.keySet().hashCode();
    }

    private record StoredPart(ResourceLocation source, ItemStack stack) {}
}
