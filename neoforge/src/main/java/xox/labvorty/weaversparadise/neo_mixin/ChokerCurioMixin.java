package xox.labvorty.weaversparadise.neo_mixin;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import top.theillusivec4.curios.api.SlotAttribute;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;

@Mixin(ChokerItem.class)
public abstract class ChokerCurioMixin implements ICurioItem {

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(
            SlotContext slotContext, ResourceLocation id, ItemStack stack) {
        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();
        if ("necklace".equals(slotContext.identifier())) {
            modifiers.put(SlotAttribute.getOrCreate("choker_trinket"),
                    new AttributeModifier(id, 1, AttributeModifier.Operation.ADD_VALUE));
        }
        return modifiers;
    }
}
