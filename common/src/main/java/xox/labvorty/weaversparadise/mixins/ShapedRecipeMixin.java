package xox.labvorty.weaversparadise.mixins;

import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import xox.labvorty.weaversparadise.mixin_helpers.ShapedRecipeAccessor;

@Mixin(ShapedRecipe.class)
public class ShapedRecipeMixin implements ShapedRecipeAccessor {
    @Shadow
    @Final
    ShapedRecipePattern pattern;

    @Override
    public ShapedRecipePattern weaversparadise$getPattern() {
        return pattern;
    }
}
