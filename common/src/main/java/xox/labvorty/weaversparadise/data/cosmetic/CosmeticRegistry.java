package xox.labvorty.weaversparadise.data.cosmetic;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.CosmeticPartsData;
import xox.labvorty.weaversparadise.items.armor.CosmeticPartItem;
import xox.labvorty.weaversparadise.items.armor.CustomCosmeticItem;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.items.defined.RegistryModelReplacer;

import java.util.*;
import java.util.function.Supplier;

public class CosmeticRegistry {
    private static final Map<ResourceLocation, Set<CosmeticSlot>> DEFINITIONS = new LinkedHashMap<>();

    private static final Map<ResourceLocation, Map<CosmeticSlot, Supplier<ItemStack>>> PART_FACTORIES = new LinkedHashMap<>();

    static {
        register("astolfo", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("bridget", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("felix", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("griffith", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("niko", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("gabriel", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS, CosmeticSlot.ADDITIONAL_HEAD, CosmeticSlot.ADDITIONAL_BODY);
        register("giselle", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("mikkela", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.ADDITIONAL_BODY);
        register("expie", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS);
        register("gaster", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("ralsei", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("minos_prime", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
        register("jaya_utomo", CosmeticSlot.HEAD, CosmeticSlot.BODY, CosmeticSlot.LEGS, CosmeticSlot.BOOTS);
    }

    public static void register(String name, CosmeticSlot... parts) {
        register(ResourceLocation.fromNamespaceAndPath("weaversparadise", name), Set.of(parts));
    }

    public static void register(ResourceLocation source, Set<CosmeticSlot> parts) {
        DEFINITIONS.put(source, Set.copyOf(parts));
    }

    public static boolean hasPart(ResourceLocation source, CosmeticSlot slot) {
        return source != null && DEFINITIONS.getOrDefault(source, Set.of()).contains(slot);
    }

    public static ResourceLocation itemId(ResourceLocation source) {
        return ResourceLocation.fromNamespaceAndPath(source.getNamespace(), source.getPath() + "_cosmetics");
    }

    public static int iconIndex(ResourceLocation source) {
        int index = 1;
        for (ResourceLocation id : DEFINITIONS.keySet()) {
            if (id.equals(source)) return index;
            index++;
        }
        return 0;
    }

    public static Item partItem(CosmeticSlot slot) {
        return switch (slot) {
            case HEAD -> WeaversParadiseItems.COSMETIC_HEAD.get();
            case BODY -> WeaversParadiseItems.COSMETIC_BODY.get();
            case LEGS -> WeaversParadiseItems.COSMETIC_LEGS.get();
            case BOOTS -> WeaversParadiseItems.COSMETIC_BOOTS.get();
            case ADDITIONAL_HEAD -> WeaversParadiseItems.COSMETIC_ADDITIONAL_HEAD.get();
            case ADDITIONAL_BODY -> WeaversParadiseItems.COSMETIC_ADDITIONAL_BODY.get();
            case ADDITIONAL_LEGS -> WeaversParadiseItems.COSMETIC_ADDITIONAL_LEGS.get();
            case ADDITIONAL_BOOTS -> WeaversParadiseItems.COSMETIC_ADDITIONAL_BOOTS.get();
        };
    }

    public static void registerPartFactory(ResourceLocation source, CosmeticSlot slot, Supplier<ItemStack> factory) {
        if (!hasPart(source, slot)) {
            throw new IllegalArgumentException("Unregistered cosmetic part: " + source + " / " + slot);
        }
        if (PART_FACTORIES.computeIfAbsent(source, ignored -> new EnumMap<>(CosmeticSlot.class))
                .putIfAbsent(slot, factory) != null) {
            throw new IllegalArgumentException("Duplicate cosmetic part: " + source + " / " + slot);
        }
    }

    public static boolean hasPartFactory(ResourceLocation source, CosmeticSlot slot) {
        return PART_FACTORIES.getOrDefault(source, Map.of()).containsKey(slot);
    }

    public static ItemStack partStack(CosmeticSlot slot, ResourceLocation source) {
        Supplier<ItemStack> factory = PART_FACTORIES.getOrDefault(source, Map.of()).get(slot);
        ItemStack stack = factory == null ? new ItemStack(partItem(slot)) : factory.get().copyWithCount(1);
        if (!(stack.getItem() instanceof CosmeticPartItem part) || part.slot() != slot) {
            throw new IllegalStateException("Invalid cosmetic part factory: " + source + " / " + slot);
        }
        stack.remove(WeaversParadiseComponents.COSMETIC_PARTS.get());
        stack.set(WeaversParadiseComponents.COSMETIC_SOURCE.get(), source);
        return stack;
    }

    public static boolean validPart(ItemStack stack, CosmeticSlot slot) {
        if (stack.isEmpty() || !(stack.getItem() instanceof CosmeticPartItem item) || item.slot() != slot
                || stack.has(WeaversParadiseComponents.COSMETIC_PARTS.get())) return false;
        ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());
        return hasPart(source, slot) && stack.is(partStack(slot, source).getItem());
    }

    public static ItemStack renderingStack(ItemStack cosmetic, EquipmentSlot slot, boolean additional) {
        if (!(cosmetic.getItem() instanceof CustomCosmeticItem)) return cosmetic;
        return data(cosmetic).partStack(CosmeticSlot.of(slot, additional));
    }

    public static CosmeticPartsData data(ItemStack stack) {
        return stack.getOrDefault(WeaversParadiseComponents.COSMETIC_PARTS.get(), CosmeticPartsData.EMPTY);
    }

    public static ModelReplacer resolve(ItemStack stack, EquipmentSlot slot, boolean additional) {
        if (!(stack.getItem() instanceof ModelReplacer original)) return null;
        if (!(stack.getItem() instanceof CustomCosmeticItem)) {
            return !additional || original.shouldRenderAdditionalSlot(slot) ? original : null;
        }

        CosmeticSlot part = CosmeticSlot.of(slot, additional);
        ResourceLocation source = data(stack).parts().get(part);
        if (!hasPart(source, part)) return null;
        ItemStack piece = data(stack).partStack(part);
        if (!source.equals(piece.get(WeaversParadiseComponents.COSMETIC_SOURCE.get()))) return null;
        return resolvePart(piece, part);
    }

    public static ModelReplacer resolvePart(ItemStack stack, CosmeticSlot part) {
        if (stack.getCount() != 1 || !validPart(stack, part)) return null;
        ResourceLocation source = stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get());

        Item item = BuiltInRegistries.ITEM.get(itemId(source));
        if (item instanceof RegistryCosmeticItem cosmetic && !(item instanceof CustomCosmeticItem)
                && source.equals(cosmetic.getModelId())) {
            return cosmetic;
        }

        // A standalone fursuit part needs no corresponding full-set item.
        return hasPartFactory(source, part) ? new RegistryModelReplacer.Source(source) : null;
    }

    public static boolean replaces(ItemStack stack, EquipmentSlot slot) {
        if (!(stack.getItem() instanceof CustomCosmeticItem)) return stack.getItem() instanceof ModelReplacer;
        CosmeticSlot part = CosmeticSlot.of(slot, false);
        CosmeticPartsData parts = data(stack);
        ResourceLocation source = parts.parts().get(part);
        if (!hasPart(source, part)) return false;
        ItemStack piece = parts.partStack(part);
        return validPart(piece, part) && source.equals(piece.get(WeaversParadiseComponents.COSMETIC_SOURCE.get()));
    }

    public static List<ItemStack> partVariants() {
        List<ItemStack> stacks = new ArrayList<>();
        DEFINITIONS.forEach((source, parts) -> {
            for (CosmeticSlot slot : CosmeticSlot.values()) {
                if (parts.contains(slot)) stacks.add(partStack(slot, source));
            }
        });
        return stacks;
    }

    public static CosmeticPartsData definition(ItemStack stack) {
        if (stack.getItem() instanceof CustomCosmeticItem) {
            return data(stack);
        }
        if (!(stack.getItem() instanceof RegistryCosmeticItem cosmetic)) {
            return CosmeticPartsData.EMPTY;
        }

        ResourceLocation source = cosmetic.getModelId();
        Map<CosmeticSlot, ResourceLocation> parts = new EnumMap<>(CosmeticSlot.class);
        for (CosmeticSlot slot : DEFINITIONS.getOrDefault(source, Set.of())) {
            parts.put(slot, source);
        }
        return new CosmeticPartsData(parts);
    }

    public static boolean valid(CosmeticPartsData data) {
        return !data.parts().isEmpty() && data.parts().entrySet().stream()
                .allMatch(entry -> {
                    ItemStack stack = data.partStack(entry.getKey());
                    return hasPart(entry.getValue(), entry.getKey())
                            && validPart(stack, entry.getKey()) && stack.getCount() == 1
                            && entry.getValue().equals(stack.get(WeaversParadiseComponents.COSMETIC_SOURCE.get()));
                });
    }

    public static ItemStack assemble(CosmeticPartsData data) {
        if (!valid(data)) return ItemStack.EMPTY;

        ResourceLocation source = data.parts().values().iterator().next();
        if (!data.hasStoredStacks() && data.parts().keySet().stream().noneMatch(slot -> hasPartFactory(source, slot))
                && data.parts().values().stream().allMatch(source::equals)
                && DEFINITIONS.getOrDefault(source, Set.of()).equals(data.parts().keySet())) {
            Item item = BuiltInRegistries.ITEM.get(itemId(source));
            if (item instanceof RegistryCosmeticItem cosmetic
                    && !(item instanceof CustomCosmeticItem)
                    && source.equals(cosmetic.getModelId())) {
                return new ItemStack(item);
            }
        }

        ItemStack stack = new ItemStack(WeaversParadiseItems.CUSTOM_ARMOR_COSMETICS.get());
        stack.set(WeaversParadiseComponents.COSMETIC_PARTS.get(), data);
        return stack;
    }

    public static ItemStack example() {
        ItemStack stack = new ItemStack(WeaversParadiseItems.CUSTOM_ARMOR_COSMETICS.get());
        stack.set(WeaversParadiseComponents.COSMETIC_PARTS.get(), new CosmeticPartsData(Map.of(
                CosmeticSlot.HEAD, ResourceLocation.parse("weaversparadise:astolfo"),
                CosmeticSlot.BODY, ResourceLocation.parse("weaversparadise:bridget"),
                CosmeticSlot.LEGS, ResourceLocation.parse("weaversparadise:felix"),
                CosmeticSlot.BOOTS, ResourceLocation.parse("weaversparadise:astolfo"),
                CosmeticSlot.ADDITIONAL_HEAD, ResourceLocation.parse("weaversparadise:gabriel"),
                CosmeticSlot.ADDITIONAL_BODY, ResourceLocation.parse("weaversparadise:mikkela")
        )));
        return stack;
    }
}
