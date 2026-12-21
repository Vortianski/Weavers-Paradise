package xox.labvorty.weaversparadise.neo_mixin;

import org.spongepowered.asm.mixin.Mixin;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import xox.labvorty.weaversparadise.items.armor.RegistryCosmeticItem;

@Mixin({
        RegistryCosmeticItem.class
})
public class CuriosMixin implements ICurioItem {}