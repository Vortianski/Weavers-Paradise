package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.lwjgl.glfw.GLFW;
import xox.labvorty.weaversparadise.data.network.PlushieSkinPacket;
import xox.labvorty.weaversparadise.gui.menu.PlushieSkinMenu;

import java.util.function.Consumer;

public class PlushieSkinScreen extends AbstractContainerScreen<PlushieSkinMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/screens/plushie_rename_ui.png"
    );

    private static final ResourceLocation BUTTON_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/screens/plushie_rename_button.png"
    );

    private static final ResourceLocation BUTTON_HOVER_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/screens/plushie_rename_button_hover.png"
    );

    private static final ResourceLocation BUTTON_PRESSED_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaversparadise", "textures/screens/plushie_rename_button_pressed.png"
    );

    private static Consumer<PlushieSkinPacket> sender = packet -> {};

    private EditBox username;
    private Button apply;

    public static void setSender(Consumer<PlushieSkinPacket> value) {
        sender = value;
    }

    public PlushieSkinScreen(PlushieSkinMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 202;
        imageHeight = 100;
    }

    @Override
    protected void init() {
        String previous = username == null ? "" : username.getValue();

        super.init();

        username = new EditBox(
                font,
                leftPos + 20,
                topPos + 31,
                120,
                20,
                Component.translatable("weaversparadise.plushie.username")
        );

        username.setMaxLength(16);
        username.setValue(previous);
        username.setHint(Component.translatable("weaversparadise.plushie.username"));

        addRenderableWidget(username);
        setInitialFocus(username);

        apply = addRenderableWidget(
                new RenameButton(
                        leftPos + 10,
                        topPos + 70,
                        Component.translatable("weaversparadise.plushie.apply"),
                        button -> {
                            sender.accept(new PlushieSkinPacket(
                                    menu.containerId,
                                    username.getValue()
                            ));
                            button.active = false;
                        }
                )
        );

        apply.active = menu.status() != 1
                && username.getValue().matches("[A-Za-z0-9_]{3,16}");

        addRenderableWidget(
                new RenameButton(
                        leftPos + 103,
                        topPos + 70,
                        Component.translatable("gui.cancel"),
                        button -> onClose()
                )
        );
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_TAB) {
            return super.keyPressed(keyCode, scanCode, modifiers);
        }

        if (username != null && username.isFocused()) {
            if (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER) {
                if (apply.active) {
                    apply.onPress();
                }
            } else {
                username.keyPressed(keyCode, scanCode, modifiers);
            }

            return true;
        }

        if (minecraft != null && minecraft.options.keyInventory.matches(keyCode, scanCode)) {
            return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void containerTick() {
        super.containerTick();

        apply.active = menu.status() != 1
                && username.getValue().matches("[A-Za-z0-9_]{3,16}");

        username.setEditable(menu.status() != 1);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        graphics.blit(
                TEXTURE,
                leftPos,
                topPos,
                0,
                0,
                imageWidth,
                imageHeight,
                imageWidth,
                imageHeight
        );

        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawCenteredString(font, title, imageWidth / 2, 8, 0xFFFFFFFF);

        String status = switch (menu.status()) {
            case 1 -> "weaversparadise.plushie.lookup";
            case 2 -> "weaversparadise.plushie.failed";
            default -> "weaversparadise.plushie.cost";
        };

        graphics.drawString(
                font,
                Component.translatable(status),
                12,
                57,
                menu.status() == 2 ? 0xAA2020 : 0x404040,
                false
        );
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private static class RenameButton extends Button {
        private boolean pressed;

        public RenameButton(int x, int y, Component message, OnPress onPress) {
            super(x, y, 89, 26, message, onPress, DEFAULT_NARRATION);
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            pressed = true;
        }

        @Override
        public void onRelease(double mouseX, double mouseY) {
            boolean wasPressed = pressed;
            pressed = false;

            if (wasPressed && active && visible && isMouseOver(mouseX, mouseY)) {
                onPress();
            }
        }

        @Override
        protected void renderWidget(
                GuiGraphics graphics,
                int mouseX,
                int mouseY,
                float partialTick
        ) {
            Minecraft minecraft = Minecraft.getInstance();

            if (GLFW.glfwGetMouseButton(
                    minecraft.getWindow().getWindow(),
                    GLFW.GLFW_MOUSE_BUTTON_LEFT
            ) != GLFW.GLFW_PRESS) {
                pressed = false;
            }

            ResourceLocation texture = active && pressed && isHovered()
                    ? BUTTON_PRESSED_TEXTURE
                    : BUTTON_TEXTURE;

            float brightness = active ? 1.0F : 0.6F;

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(brightness, brightness, brightness, alpha);

            graphics.blit(
                    texture,
                    getX(),
                    getY(),
                    0, 0,
                    89, 26,
                    89, 26
            );

            if (active && isHoveredOrFocused()) {
                graphics.blit(
                        BUTTON_HOVER_TEXTURE,
                        getX() - 1,
                        getY() - 1,
                        0, 0,
                        91, 28,
                        91, 28
                );
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();

            renderString(
                    graphics,
                    minecraft.font,
                    active ? 0xFFFFFFFF : 0xFFA0A0A0
            );
        }
    }
}