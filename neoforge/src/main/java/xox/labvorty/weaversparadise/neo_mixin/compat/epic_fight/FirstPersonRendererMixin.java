package xox.labvorty.weaversparadise.neo_mixin.compat.epic_fight;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xox.labvorty.vortylib.utilities.VortyLibCurioUtilities;
import xox.labvorty.weaversparadise.data.cosmetic.CosmeticRegistry;
import xox.labvorty.weaversparadise.items.defined.ModelReplacer;
import xox.labvorty.weaversparadise.neoforge.compat.epic_fight.EpicFightClothingRenderer;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.client.renderer.FirstPersonRenderer;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;

@Mixin(value = FirstPersonRenderer.class, remap = false)
public abstract class FirstPersonRendererMixin {
    @WrapMethod(method = "render(Lnet/minecraft/client/player/LocalPlayer;Lyesman/epicfight/client/world/capabilites/entitypatch/player/LocalPlayerPatch;Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;IF)V")
    private void weaversparadise$firstPersonClothing(
            LocalPlayer player, LocalPlayerPatch playerPatch, LivingEntityRenderer<LocalPlayer, PlayerModel<LocalPlayer>> entityRenderer,
            MultiBufferSource buffer, PoseStack poseStack, int packedLight, float partialTick, Operation<Void> original
    ) {
        EpicFightClothingRenderer.firstPerson(player,
                () -> original.call(player, playerPatch, entityRenderer, buffer, poseStack, packedLight, partialTick));
    }

    @WrapOperation(
            method = "render(Lnet/minecraft/client/player/LocalPlayer;Lyesman/epicfight/client/world/capabilites/entitypatch/player/LocalPlayerPatch;Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;IF)V",
            at = @At(value = "INVOKE", target = "Lyesman/epicfight/api/client/model/SkinnedMesh$SkinnedMeshPart;setHidden(Z)V")
    )
    private void weaversparadise$hideSkinSleeves(
            SkinnedMesh.SkinnedMeshPart part, boolean hidden, Operation<Void> original, @Local(argsOnly = true) LocalPlayer player
    ) {
        var match = VortyLibCurioUtilities.findFirstCurioOfType(player, ModelReplacer.class);
        boolean replacesChest = match != null && match.enabled()
                && CosmeticRegistry.replaces(match.stack(), EquipmentSlot.CHEST)
                && player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof ArmorItem armor
                && armor.getEquipmentSlot() == EquipmentSlot.CHEST;

        // Always execute Epic Fight's visibility decision; only a real cosplay
        // replacement may additionally hide the underlying original skin arms.
        original.call(part, hidden || replacesChest);
    }
}
