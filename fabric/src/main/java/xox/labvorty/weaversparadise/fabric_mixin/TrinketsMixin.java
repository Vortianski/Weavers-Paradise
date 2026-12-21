package xox.labvorty.weaversparadise.fabric_mixin;

import dev.emi.trinkets.api.Trinket;
import org.spongepowered.asm.mixin.Mixin;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;

@Mixin({
        RegistryCosmeticItem.class
})
public class TrinketsMixin implements Trinket {}