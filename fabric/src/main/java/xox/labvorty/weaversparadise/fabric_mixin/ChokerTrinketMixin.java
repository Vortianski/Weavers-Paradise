package xox.labvorty.weaversparadise.fabric_mixin;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.SlotAttributes;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.Trinket;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.items.clothing.misc.ChokerItem;

@Mixin(ChokerItem.class)
public abstract class ChokerTrinketMixin implements Trinket {
    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getModifiers(ItemStack stack, SlotReference slot, LivingEntity entity, ResourceLocation id) {
        Multimap<Holder<Attribute>, AttributeModifier> modifiers = LinkedHashMultimap.create();

        if ("chest".equals(slot.inventory().getSlotType().getGroup()) && "necklace".equals(slot.inventory().getSlotType().getName())) {
            SlotAttributes.addSlotModifier(modifiers, "chest/choker", id, 1, AttributeModifier.Operation.ADD_VALUE);
        }

        return modifiers;
    }
}
