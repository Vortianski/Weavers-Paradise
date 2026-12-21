package xox.labvorty.weaversparadise.neoforge;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import top.theillusivec4.curios.api.CuriosApi;
import xox.labvorty.weaversparadise.WeaversParadiseMod;
import xox.labvorty.weaversparadise.neoforge.compat.punchy.PunchyClothingCompat;
import xox.labvorty.weaversparadise.neoforge.data.config.ClientConfig;
import xox.labvorty.weaversparadise.neoforge.data.config.CommonConfig;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseAttachments;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseBlockEntities;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseBlocks;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseCreativeModeTabs;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseDataComponents;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseEntities;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseInitialization;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseItems;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseLoot;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseMenus;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadisePlantRegistration;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.neoforge.init.WeaversParadiseSoundEvents;
import xox.labvorty.weaversparadise.utilities.EquipmentItems;

import java.util.ArrayList;
import java.util.List;

@Mod(WeaversParadiseMod.MOD_ID)
public final class WeaversParadiseModNeoForge {
    public WeaversParadiseModNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        WeaversParadiseMod.init(new WeaversParadiseNeoForgePlatform());
        WeaversParadiseAttachments.register(modEventBus);
        WeaversParadiseLoot.register(modEventBus);
        WeaversParadisePlantRegistration.register(modEventBus);
        modEventBus.addListener(WeaversParadiseInitialization::registerPlushiePacket);
        EquipmentItems.setFinder((entity, slot) ->
                CuriosApi.getCuriosInventory(entity)
                        .flatMap(handler -> handler.getStacksHandler(slot))
                        .filter(handler -> handler.getSlots() > 0)
                        .map(handler -> handler.getStacks().getStackInSlot(0))
                        .orElse(ItemStack.EMPTY)
        );
        EquipmentItems.setAllFinder(entity -> {
            List<ItemStack> stacks = new ArrayList<>();
            CuriosApi.getCuriosInventory(entity).ifPresent(handler -> {
                for (var slot : handler.getCurios().values()) {
                    for (int i = 0; i < slot.getSlots(); i++) {
                        stacks.add(slot.getStacks().getStackInSlot(i));
                    }
                }
            });
            return stacks;
        });
        EquipmentItems.setSlotUpdater((entity, slot, updater) ->
                CuriosApi.getCuriosInventory(entity).ifPresent(handler ->
                        handler.getStacksHandler(slot).ifPresent(stacks -> {
                            for (int i = 0; i < stacks.getSlots(); i++) {
                                ItemStack current = stacks.getStacks().getStackInSlot(i);
                                ItemStack updated = updater.apply(current);
                                if (updated != current) {
                                    handler.setEquippedCurio(slot, i, updated);
                                }
                            }
                        })
                )
        );
        WeaversParadiseItems.register(modEventBus);
        WeaversParadiseBlocks.BLOCKS.register(modEventBus);
        WeaversParadiseEntities.register(modEventBus);
        WeaversParadiseBlockEntities.register(modEventBus);
        WeaversParadiseDataComponents.register(modEventBus);
        WeaversParadiseRecipes.register(modEventBus);
        WeaversParadiseMenus.register(modEventBus);
        WeaversParadiseCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        WeaversParadiseSoundEvents.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
        CommonConfig.register();

        if (ModList.get().isLoaded("punchy")) {
            PunchyClothingCompat.register();
        }
    }
}
