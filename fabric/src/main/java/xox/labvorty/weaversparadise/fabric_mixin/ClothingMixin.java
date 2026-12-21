package xox.labvorty.weaversparadise.fabric_mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;

@Mixin(ItemStack.class)
public class ClothingMixin {
    @Inject(
            method = "getMaxDamage",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$getMaxDamage(CallbackInfoReturnable<Integer> cir) {
        ItemStack itemStack = (ItemStack)(Object)this;
        if (itemStack.getItem() instanceof SingleSidedClothingItem singleSidedClothingItem) {
            cir.setReturnValue(
                    singleSidedClothingItem.createDamage(
                            singleSidedClothingItem.getMaterial(),
                            singleSidedClothingItem.getClothAmount(),
                            itemStack.getOrDefault(WeaversParadiseComponents.QUALITY.get(), 0)
                    )
            );
            return;
        }

        if (itemStack.getItem() instanceof DoubleSidedClothingItem doubleSidedClothingItem) {
            cir.setReturnValue(
                    doubleSidedClothingItem.createDamage(
                            doubleSidedClothingItem.getMaterial(),
                            doubleSidedClothingItem.getClothAmount(),
                            itemStack.getOrDefault(WeaversParadiseComponents.QUALITY.get(), 0)
                    )
            );
            return;
        }
    }
}
