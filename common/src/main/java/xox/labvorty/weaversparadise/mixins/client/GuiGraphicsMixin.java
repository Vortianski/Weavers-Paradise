package xox.labvorty.weaversparadise.mixins.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingDataMigration;
import xox.labvorty.weaversparadise.data.components.DyeItemData;
import xox.labvorty.weaversparadise.data.registries.DyeTypeRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeData;
import xox.labvorty.weaversparadise.data.registries.utilities.DyeIcon;
import xox.labvorty.weaversparadise.data.registries.utilities.ItemDyeIcon;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;
import xox.labvorty.weaversparadise.items.defined.SingleSidedClothingItem;
import xox.labvorty.weaversparadise.items.dye.BottledDyeItem;
import xox.labvorty.weaversparadise.items.dye.DyeCoreItem;
import xox.labvorty.weaversparadise.items.materials.SimpleQualityItem;

@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin {
    @Shadow
    @Final
    private PoseStack pose;

    @Inject(
            method = "renderFakeItem(Lnet/minecraft/world/item/ItemStack;II)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceFakeItem(ItemStack itemStack, int x, int y, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderFakeItem(Lnet/minecraft/world/item/ItemStack;III)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceFakeItem(ItemStack itemStack, int x, int y, int seed, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/item/ItemStack;II)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(ItemStack itemStack, int x, int y, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/item/ItemStack;III)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(ItemStack itemStack, int x, int y, int seed, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/item/ItemStack;IIII)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(ItemStack itemStack, int x, int y, int seed, int k, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;III)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(LivingEntity livingEntity, ItemStack itemStack, int x, int y, int seed, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(Font font, ItemStack itemStack, int x, int y, String string, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;IIII)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void weaversparadise$replaceItem(LivingEntity livingEntity, Level level, ItemStack itemStack, int x, int y, int seed, int l, CallbackInfo ci) {
        weaversparadise$tryReplace(itemStack, x, y, ci);
    }

    @Unique
    private void weaversparadise$tryReplace(ItemStack itemStack, int x, int y, CallbackInfo callbackInfo) {
        GuiGraphics guiGraphics = (GuiGraphics)(Object)this;
        PoseStack poseStack = guiGraphics.pose();

        if (itemStack.getItem() instanceof SingleSidedClothingItem || itemStack.getItem() instanceof DoubleSidedClothingItem || itemStack.getItem() instanceof SimpleQualityItem) {
            if (ClothingDataMigration.getMigrationStatus(itemStack) == ClothingDataMigration.MigrationStatus.PENDING || ClothingDataMigration.needsQualityMigration(itemStack)) {
                poseStack.pushPose();
                poseStack.translate(0, 0, 200);
                DyeIcon dyeIcon = new DyeIcon(ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/misc/warning.png"));
                dyeIcon.render(guiGraphics, x, y);
                poseStack.popPose();
            }
        }

        if (itemStack.getItem() instanceof DyeCoreItem || itemStack.getItem() instanceof BottledDyeItem) {
            DyeItemData dyeItemData = itemStack.get(WeaversParadiseComponents.DYE_ITEM_DATA.get());
            if (dyeItemData != null && Screen.hasShiftDown()) {
                DyeIcon dyeIcon = DyeTypeRegistry.get(dyeItemData.dyeType()).dyeIcon();
                dyeIcon.renderScaled(guiGraphics, x, y, 16, 16);
                callbackInfo.cancel();
            }
        }
    }
}
