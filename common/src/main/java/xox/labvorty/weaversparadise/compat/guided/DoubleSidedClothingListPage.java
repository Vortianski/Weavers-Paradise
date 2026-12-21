package xox.labvorty.weaversparadise.compat.guided;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.guided.data.page.BookPage;
import xox.labvorty.guided.data.page.ItemstackPage;
import xox.labvorty.guided.data.page.PageRenderContext;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.data.components.ClothingSideData;
import xox.labvorty.weaversparadise.data.components.DoubleSidedClothingData;
import xox.labvorty.weaversparadise.data.registries.utilities.WeaversUtilities;
import xox.labvorty.weaversparadise.items.defined.DoubleSidedClothingItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DoubleSidedClothingListPage implements BookPage {
    private final JsonObject definition;
    private final ItemstackPage page;
    private final List<ItemStack> variants = new ArrayList<>();

    private final int interval;

    private int ticks;
    private int currentIndex;
    private boolean dirty = true;

    public DoubleSidedClothingListPage(JsonObject definition) {
        this.definition = definition.deepCopy();

        this.interval = definition.has("dye_interval")
                ? Math.max(1, definition.get("dye_interval").getAsInt())
                : 40;

        if (definition.has("item")) {
            ResourceLocation itemId = ResourceLocation.tryParse(
                    definition.get("item").getAsString()
            );

            if (itemId != null) {
                Item item = BuiltInRegistries.ITEM.get(itemId);

                if (item instanceof DoubleSidedClothingItem clothingItem) {
                    for (String dyeType : WeaversUtilities.dyeTypes) {
                        ItemStack stack = new ItemStack(clothingItem);

                        stack.set(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(), makeClothingData(dyeType));
                        //stack.set(DataComponents.CUSTOM_NAME, Component.empty());

                        variants.add(stack);
                    }
                }
            }
        }

        Collections.shuffle(variants);

        this.page = new ItemstackPage(this.definition);
    }

    @Override
    public void onOpen() {
        ticks = 0;
        currentIndex = 0;
        dirty = true;

        page.onOpen();
    }

    @Override
    public void onClose() {
        page.onClose();
    }

    @Override
    public void tick() {
        page.tick();

        if (variants.size() <= 1) {
            return;
        }

        ticks++;

        if (ticks >= interval) {
            ticks = 0;
            currentIndex = (currentIndex + 1) % variants.size();
            dirty = true;
        }
    }

    @Override
    public void render(PageRenderContext context) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) {
            return;
        }

        if (variants.isEmpty()) {
            context.graphics().drawString(
                    context.font(),
                    "Invalid double-sided clothing item",
                    context.x(),
                    context.y(),
                    0xFFAA0000,
                    false
            );

            return;
        }

        if (dirty) {
            ItemStack stack = variants.get(currentIndex);

            definition.add(
                    "stack",
                    ItemStack.CODEC.encodeStart(
                            minecraft.level.registryAccess()
                                    .createSerializationContext(JsonOps.INSTANCE),
                            stack
                    ).getOrThrow()
            );

            dirty = false;
        }

        page.render(context);
    }

    @Override
    public boolean mouseClicked(
            double x, double y, int button
    ) {
        return page.mouseClicked(x, y, button);
    }

    @Override
    public boolean mouseReleased(
            double x, double y, int button
    ) {
        return page.mouseReleased(x, y, button);
    }

    @Override
    public boolean mouseDragged(
            double x, double y, int button, double dx, double dy
    ) {
        return page.mouseDragged(x, y, button, dx, dy);
    }

    @Override
    public boolean mouseScrolled(
            double x, double y, double horizontal, double vertical
    ) {
        return page.mouseScrolled(x, y, horizontal, vertical);
    }

    @Override
    public boolean keyPressed(
            int key, int scan, int modifiers
    ) {
        return page.keyPressed(key, scan, modifiers);
    }

    private static DoubleSidedClothingData makeClothingData(
            String dyeType
    ) {
        int color = 0xFFFFFFFF;

        if (dyeType.equals("polychromatic")
                || dyeType.equals("redstone")) {
            color = 0xFFFF0000;
        }

        ClothingSideData side = new ClothingSideData(
                "default",
                dyeType,
                dyeType,
                color,
                color,
                color,
                color,
                15,
                15
        );

        CompoundTag additionalData = new CompoundTag();
        additionalData.putBoolean("noBobbing", true);

        return new DoubleSidedClothingData(
                side,
                side,
                false,
                additionalData
        );
    }
}