package xox.labvorty.weaversparadise.mixins.client;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import xox.labvorty.weaversparadise.mixin_helpers.PlayerModelAccessor;

@Mixin(PlayerModel.class)
public class PlayerModelMixin implements PlayerModelAccessor {
    @Shadow
    @Final
    private ModelPart cloak;

    @Override
    public ModelPart weaversparadise$getCloak() {
        return cloak;
    }
}
