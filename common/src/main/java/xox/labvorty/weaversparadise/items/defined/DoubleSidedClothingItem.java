package xox.labvorty.weaversparadise.items.defined;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import xox.labvorty.vortylib.items.defined.AdvancedItemOptions;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.components.ClothingDataMigration;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.tooltip_components.DoubleSidedTooltipComponent;
import xox.labvorty.weaversparadise.gui.screen.ClothingInfoScreen;

import java.util.List;
import java.util.Optional;

public class DoubleSidedClothingItem extends Item implements Equipable, AdvancedItemOptions {
    private final EquipmentSlot equipmentSlot;

    public DoubleSidedClothingItem(EquipmentSlot equipmentSlot) {
        super(
                new Properties()
                        .component(
                                WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                                new DoubleSidedClothingData(
                                        new ClothingSideData(
                                                "default",
                                                "default",
                                                "default",
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                15,
                                                15
                                        ),
                                        new ClothingSideData(
                                                "default",
                                                "default",
                                                "default",
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                15,
                                                15
                                        ),
                                        false,
                                        new CompoundTag()
                                )
                        )
                        .component(
                                WeaversParadiseComponents.QUALITY.get(),
                                0
                        )
                        .stacksTo(1)
                        .durability(100)
        );
        this.equipmentSlot = equipmentSlot;
    }

    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return equipmentSlot;
    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(ItemStack itemStack) {
        return Optional.of(
                new DoubleSidedTooltipComponent(
                        itemStack.getOrDefault(
                                WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(),
                                new DoubleSidedClothingData(
                                        new ClothingSideData(
                                                "default",
                                                "default",
                                                "default",
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                15,
                                                15
                                        ),
                                        new ClothingSideData(
                                                "default",
                                                "default",
                                                "default",
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                0xFFFFFFFF,
                                                15,
                                                15
                                        ),
                                        false,
                                        new CompoundTag()
                                )
                        ),
                        itemStack.getOrDefault(
                                WeaversParadiseComponents.QUALITY.get(),
                                0
                        )
                )
        );
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int slotId, boolean selected) {
        if (!level.isClientSide) {
            ClothingDataMigration.migrateDouble(itemStack);
            ClothingDataMigration.migrateQuality(itemStack);
        }

        super.inventoryTick(itemStack, level, entity, slotId, selected);
    }

    @Override
    public List<Integer> getKeysToHold() {
        return List.of(GLFW.GLFW_KEY_LEFT_SHIFT, GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    @Override
    public Component getKeysTooltip() {
        return Component.translatable(
                "weaversparadise.expandable_tooltip",
                Component.translatable("key.keyboard.left.shift")
        ).withStyle(ChatFormatting.GRAY);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, tooltipContext, tooltipComponents, tooltipFlag);
        tooltipComponents.add(getKeysTooltip());
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void trigger(Screen lastScreen, ItemStack itemStack) {
        Minecraft.getInstance().setScreen(ClothingInfoScreen.forItem(lastScreen, itemStack));
    }

    @Override
    public boolean isValidRepairItem(ItemStack itemStack, ItemStack ingredient) {
        Item material = switch (getMaterial()) {
            case "cotton" -> WeaversParadiseItems.COTTON_CLOTH.get();
            case "silk" -> WeaversParadiseItems.SILK_CLOTH.get();
            case "wool" -> WeaversParadiseItems.WOOL_CLOTH.get();
            case "denim" -> WeaversParadiseItems.DENIM_CLOTH.get();
            default -> Items.AIR;
        };

        return material != Items.AIR
                && ingredient.is(material)
                && ingredient.getOrDefault(WeaversParadiseComponents.QUALITY.get(), 0)
                >= itemStack.getOrDefault(WeaversParadiseComponents.QUALITY.get(), 0);
    }

    public String getMaterial() {
        return "";
    }

    public int getClothAmount() {
        return 1;
    }

    public int createDamage(String material, int amount, int quality) {
        int m = switch(material) {
            case "cotton" -> 10;
            case "silk" -> 8;
            case "wool" -> 12;
            case "denim" -> 15;
            default -> 1;
        };

        return m * amount + quality * m;
    }
}
