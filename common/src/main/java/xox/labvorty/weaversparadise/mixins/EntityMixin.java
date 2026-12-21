package xox.labvorty.weaversparadise.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEnchantments;
import xox.labvorty.weaversparadise.data.enchantment.ClothingEnchantmentEffects;
import xox.labvorty.weaversparadise.data.listeners.SculkPlayerListener;

import java.util.function.BiConsumer;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Unique
    private DynamicGameEventListener<SculkPlayerListener> weaversparadise$sculkListener;

    @Unique
    private ServerLevel weaversparadise$listenerLevel;

    @Inject(method = "updateDynamicGameEventListener", at = @At("TAIL"))
    private void weaversparadise$updateSculkListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> consumer,
                                                    CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player)) {
            return;
        }

        ServerLevel level = player.serverLevel();

        if (weaversparadise$sculkListener == null || weaversparadise$listenerLevel != level) {
            if (weaversparadise$sculkListener != null) {
                weaversparadise$sculkListener.remove(weaversparadise$listenerLevel);
            }

            weaversparadise$sculkListener = new DynamicGameEventListener<>(new SculkPlayerListener(player));
            weaversparadise$listenerLevel = level;
        }

        consumer.accept(weaversparadise$sculkListener, level);
    }

    @WrapOperation(
            method = "move",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private Vec3 weaversparadise$walkOnWater(Entity instance, Vec3 movement, Operation<Vec3> operation) {
        Vec3 original = operation.call(instance, movement);

        if (!(instance instanceof LivingEntity entity)) {
            return original;
        }

        if (original.y > 0 || entity.isShiftKeyDown()
                || ClothingEnchantmentEffects.level(entity, WeaversParadiseEnchantments.WATER_STRIDER) <= 0) {
            return original;
        }

        Level level = entity.level();
        BlockPos sourcePos = entity.blockPosition();

        int[][] offsets = {
                {1, 0, 1}, {1, 0, 0}, {1, -1, 0}, {1, 0, -1},
                {0, 0, 1}, {0, 0, 0}, {0, -1, 0}, {0, 0, -1},
                {-1, 0, 1}, {-1, 0, 0}, {-1, -1, 0}, {-1, 0, -1}
        };

        double highestValue = original.y;
        FluidState highestFluid = null;
        VoxelShape entityShape = Shapes.create(entity.getBoundingBox().inflate(0.5));

        for (int[] offset : offsets) {
            BlockPos pos = sourcePos.offset(offset[0], offset[1], offset[2]);
            FluidState fluidState = level.getFluidState(pos);

            if (fluidState.isEmpty()) {
                continue;
            }

            VoxelShape shape = Shapes.block().move(pos.getX(), pos.getY() + fluidState.getOwnHeight(), pos.getZ());

            if (Shapes.joinIsNotEmpty(shape, entityShape, BooleanOp.AND)) {
                double height = shape.max(Direction.Axis.Y) - entity.getY() - 1;

                if (highestValue < height) {
                    highestValue = height;
                    highestFluid = fluidState;
                }
            }
        }

        if (highestFluid == null || !highestFluid.is(FluidTags.WATER)) {
            return original;
        }

        entity.fallDistance = 0F;
        entity.setOnGround(true);

        return new Vec3(original.x, highestValue, original.z);
    }

    @ModifyVariable(method = "makeStuckInBlock", at = @At("HEAD"), argsOnly = true)
    private Vec3 weaversparadise$trailblazerStuckMultiplier(Vec3 original) {
        if (!((Object) this instanceof Player player)) return original;
        int level = ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.TRAILBLAZER);
        if (level == 0) return original;

        return new Vec3(weaversparadise$reducePenalty(original.x, level), weaversparadise$reducePenalty(original.y, level), weaversparadise$reducePenalty(original.z, level));
    }

    @Inject(method = "getBlockSpeedFactor", at = @At("RETURN"), cancellable = true)
    private void weaversparadise$trailblazerSpeedFactor(CallbackInfoReturnable<Float> cir) {
        if (!((Object) this instanceof Player player)) return;
        int level = ClothingEnchantmentEffects.level(player, WeaversParadiseEnchantments.TRAILBLAZER);
        if (level > 0) cir.setReturnValue((float) weaversparadise$reducePenalty(cir.getReturnValue(), level));
    }

    @Unique
    private static double weaversparadise$reducePenalty(double factor, int level) {
        return factor < 1.0 ? factor + (1.0 - factor) * 0.25 * level : factor;
    }
}
