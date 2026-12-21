package xox.labvorty.weaversparadise.mixins;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;

@Mixin(Item.class)
public abstract class ItemEnchantabilityMixin {
    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    private void weaversparadise$allowClothingEnchantments(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.is(ClothingEnchantmentEffects.ENCHANTABLE_CLOTHING)) {
            cir.setReturnValue(stack.getCount() == 1 && !stack.isEnchanted());
        }
    }

    @Inject(method = "getEnchantmentValue", at = @At("RETURN"), cancellable = true)
    private void weaversparadise$clothingEnchantmentValue(CallbackInfoReturnable<Integer> cir) {
        Item item = (Item) (Object) this;
        if (item.builtInRegistryHolder().is(ClothingEnchantmentEffects.ENCHANTABLE_CLOTHING) && cir.getReturnValue() <= 0) {
            cir.setReturnValue(15);
        }
    }
}
