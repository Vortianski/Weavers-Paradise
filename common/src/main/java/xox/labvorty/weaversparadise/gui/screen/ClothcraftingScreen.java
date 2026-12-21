package xox.labvorty.weaversparadise.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseKeyMappings;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseRecipes;
import xox.labvorty.weaversparadise.data.clothcrafting.ClothcraftingModifiers;
import xox.labvorty.weaversparadise.data.recipes.ClothcraftingRecipeInput;
import xox.labvorty.weaversparadise.gui.menu.ClothcraftingMenu;

import java.util.List;
import java.util.Optional;

public abstract class ClothcraftingScreen extends AbstractContainerScreen<ClothcraftingMenu> {
    public enum Action { REQUEST, START, SCORE, MISTAKE, CLAIM, FINISH }

    private enum Arrow {
        UP("u"), LEFT("l"), DOWN("d"), RIGHT("r");
        final String suffix;
        Arrow(String suffix) { this.suffix = suffix; }
        static Arrow random(RandomSource random) { return values()[random.nextInt(values().length)]; }
    }

    private static final ResourceLocation MAIN = texture("clothcrafting_main");
    private static final ResourceLocation GAME = texture("clothcrafting_minigame");
    private static final ResourceLocation BUTTON = texture("clothcrafting_button");
    private static final ResourceLocation FILLED = texture("clothcrafting_input_filled");
    private static final ResourceLocation EMPTY = texture("clothcrafting_input_empty");
    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/screens/" + name + ".png");
    }

    private final RandomSource random = RandomSource.create();
    private final Arrow[][] future = new Arrow[4][5];
    private final Arrow[] current = new Arrow[5];
    private int inputIndex;
    private int time;
    private int score;
    private int streak;
    private int mistakes;
    private ItemStack activeModifier = ItemStack.EMPTY;
    private boolean running;
    private boolean awaitingStart;
    private boolean receivedState;
    private int requestCooldown;
    private List<ItemStack> pendingRewards = List.of();
    private ImageButton startButton;
    private ImageButton claimButton;
    private ImageButton finishButton;
    private boolean awaitingFinish;

    protected ClothcraftingScreen(ClothcraftingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 209;
        generateAll();
    }

    private void generateAll() {
        for (int i = 0; i < 5; i++) current[i] = Arrow.random(random);
        for (int row = 0; row < 4; row++)
            for (int col = 0; col < 5; col++) future[row][col] = Arrow.random(random);
        inputIndex = 0;
        mistakes = 0;
    }

    private void nextSequence() {
        System.arraycopy(future[0], 0, current, 0, 5);
        for (int row = 0; row < 3; row++)
            System.arraycopy(future[row + 1], 0, future[row], 0, 5);
        for (int col = 0; col < 5; col++) future[3][col] = Arrow.random(random);
        inputIndex = 0;
        mistakes = 0;
    }

    protected abstract void send(Action action);

    public void applyServerState(boolean running, int time, int score, int streak, ItemStack modifier, List<ItemStack> rewards) {
        boolean wasRunning = this.running;
        this.running = running;
        this.time = time;
        this.score = score;
        this.streak = streak;
        activeModifier = modifier.copy();
        pendingRewards = rewards;
        awaitingStart = false;
        awaitingFinish = false;
        receivedState = true;
        if (running && !wasRunning) generateAll();
        updateButtons();
    }

    private boolean canStartGame() {
        if (minecraft == null || minecraft.level == null) {
            return false;
        }

        if (running || awaitingStart || !pendingRewards.isEmpty()) {
            return false;
        }

        ItemStack input = menu.getContainer().getItem(0);

        if (input.isEmpty()) {
            return false;
        }

        return minecraft.level.getRecipeManager()
                .getRecipeFor(
                        WeaversParadiseRecipes.CLOTHCRAFTING_RECIPE_TYPE.get(),
                        new ClothcraftingRecipeInput(input),
                        minecraft.level
                )
                .map(holder -> {
                    int cost = holder.value().getSpoolCost();

                    return cost > 0 && input.getCount() >= cost;
                })
                .orElse(false);
    }

    private void updateButtons() {
        if (startButton == null || claimButton == null || finishButton == null) {
            return;
        }

        startButton.visible = !running;
        claimButton.visible = !running;

        startButton.active = canStartGame();
        claimButton.active = !running && !pendingRewards.isEmpty();

        finishButton.visible = running;
        finishButton.active = running && !awaitingFinish;
    }

    @Override
    protected void init() {
        super.init();
        WidgetSprites sprites = new WidgetSprites(BUTTON, BUTTON);
        startButton = new ImageButton(leftPos + 3, topPos + 96, 72, 25, sprites, b -> {
            if (!running && !awaitingStart && !menu.getContainer().getItem(0).isEmpty()) {
                awaitingStart = true;
                send(Action.START);
            }
        }) {
            @Override
            public void renderWidget(@NotNull GuiGraphics guiGraphics, int mx, int my, float delta) {
                guiGraphics.blit(BUTTON, getX(), getY(), 0, 0, width, height, 72, 25);
                if (!active) guiGraphics.fill(getX(), getY(), getX() + width, getY() + height, 0x88000000);
            }
        };
        claimButton = new ImageButton(leftPos + 99, topPos + 96, 72, 25, sprites,
                b -> send(Action.CLAIM)) {
            @Override
            public void renderWidget(@NotNull GuiGraphics guiGraphics, int mx, int my, float delta) {
                guiGraphics.blit(BUTTON, getX(), getY(), 0, 0, width, height, 72, 25);
                if (!active) guiGraphics.fill(getX(), getY(), getX() + width, getY() + height, 0x88000000);
            }
        };
        addRenderableWidget(startButton);
        addRenderableWidget(claimButton);
        finishButton = new ImageButton(
                leftPos + (imageWidth - 52) / 2,
                topPos + 180,
                72,
                25,
                sprites,
                button -> {
                    if (!running || awaitingFinish) {
                        return;
                    }

                    awaitingFinish = true;
                    button.active = false;
                    send(Action.FINISH);
                }
        ) {
            @Override
            public void renderWidget(
                    @NotNull GuiGraphics graphics,
                    int mouseX,
                    int mouseY,
                    float partialTick
            ) {
                graphics.blit(
                        BUTTON,
                        getX(),
                        getY(),
                        0,
                        0,
                        width,
                        height,
                        72,
                        25
                );

                if (!active) {
                    graphics.fill(
                            getX(),
                            getY(),
                            getX() + width,
                            getY() + height,
                            0x88000000
                    );
                }

                drawScaledCenteredString(
                        graphics,
                        Component.translatable("weaversparadise.clothcrafting.end_early"),
                        getX() + width / 2,
                        getY() + height / 2,
                        width - 8,
                        0xFFFFFF
                );
            }
        };

        addRenderableWidget(finishButton);
        updateButtons();
        send(Action.REQUEST);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        if (++requestCooldown >= 20) {
            requestCooldown = 0;
            send(Action.REQUEST);
        }
        if (running && time > 0) time--;
        updateButtons();
        if (!receivedState && awaitingStart && requestCooldown == 0) awaitingStart = false;
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (running) {
            Arrow arrow = null;
            if (WeaversParadiseKeyMappings.MINIGAME_UP.get().matches(key, scanCode)) arrow = Arrow.UP;
            else if (WeaversParadiseKeyMappings.MINIGAME_DOWN.get().matches(key, scanCode)) arrow = Arrow.DOWN;
            else if (WeaversParadiseKeyMappings.MINIGAME_LEFT.get().matches(key, scanCode)) arrow = Arrow.LEFT;
            else if (WeaversParadiseKeyMappings.MINIGAME_RIGHT.get().matches(key, scanCode)) arrow = Arrow.RIGHT;
            if (arrow != null) {
                if (arrow != current[inputIndex]) {
                    mistakes++;
                    if (ClothcraftingModifiers.get(activeModifier).forgiveMistake(mistakes)) {
                        return true;
                    }
                    inputIndex = 0;
                    mistakes = 0;
                    send(Action.MISTAKE);
                    Minecraft.getInstance().getSoundManager().play(
                            SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_IRON_XYLOPHONE, 0.5f));
                } else {
                    inputIndex++;
                    if (inputIndex == 5) {
                        nextSequence();
                        Minecraft.getInstance().getSoundManager().play(
                                SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_CHIME, 2.0f));
                        send(Action.SCORE);
                    }
                }

                return true;
            }
        }

        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (running) {
            renderBackground(guiGraphics, mouseX, mouseY, partialTick);
            renderMinigame(guiGraphics);
            if (finishButton != null) finishButton.render(guiGraphics, mouseX, mouseY, partialTick);
        } else {
            super.render(guiGraphics, mouseX, mouseY, partialTick);
            renderTooltip(guiGraphics, mouseX, mouseY);
            drawScaledCenteredString(
                    guiGraphics,
                    Component.translatable("weaversparadise.clothcrafting.start_button"),
                    leftPos + 39,
                    topPos + 108,
                    64,
                    0xFFFFFF
            );

            drawScaledCenteredString(
                    guiGraphics,
                    Component.translatable("weaversparadise.clothcrafting.claim_items"),
                    leftPos + 135,
                    topPos + 108,
                    64,
                    0xFFFFFF
            );
            if (mouseX >= leftPos + 99 && mouseX < leftPos + 171 && mouseY >= topPos + 96 && mouseY < topPos + 121 && !pendingRewards.isEmpty()) {
                guiGraphics.renderTooltip(
                        font,
                        pendingRewards.stream().<Component>map(stack -> Component.literal(stack.getHoverName().getString() + " x" + stack.getCount())).toList(),
                        Optional.empty(),
                        mouseX,
                        mouseY
                );
            }
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        graphics.blit(MAIN, leftPos, topPos, 0, 0, 192, 209, 192, 209);
        RenderSystem.disableBlend();
    }

    private void renderMinigame(GuiGraphics graphics) {
        RenderSystem.enableBlend();
        graphics.blit(GAME, leftPos - 38, topPos - 26, 0, 0, 269, 255, 269, 255);
        int totalSeconds = Math.max(0, time / 20);
        graphics.drawString(
                font,
                Component.translatable(
                        "weaversparadise.clothcrafting.time",
                        String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60)
                ),
                leftPos + 10,
                topPos - 8,
                0x000000,
                false
        );
        graphics.drawString(
                font,
                Component.translatable(
                        "weaversparadise.clothcrafting.score",
                        score
                ),
                leftPos + 145,
                topPos - 6,
                0xFFFFFF,
                false
        );

        for (int i = 0; i < 5; i++) {
            int x = leftPos - 3 + 41 * i;
            int y = topPos + 135;
            graphics.blit(
                    inputIndex > i ? FILLED : EMPTY,
                    x,
                    y,
                    0,
                    0,
                    39,
                    39,
                    39,
                    39
            );
            graphics.blit(
                    texture("clothcrafting_input_support_" + current[i].suffix),
                    x,
                    y,
                    0,
                    0,
                    39,
                    39,
                    39,
                    39
            );
        }

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                graphics.blit(
                        texture("clothcrafting_input_future_" + future[row][col].suffix),
                        leftPos + 37 + 25 * col,
                        topPos + 102 - row * 25,
                        0,
                        0,
                        23,
                        23,
                        23,
                        23
                );
            }
        }

        graphics.drawCenteredString(
                font,
                WeaversParadiseKeyMappings.MINIGAME_RIGHT.get().getTranslatedKeyMessage(),
                leftPos,
                topPos + 211,
                0xFFFFFF
        );
        graphics.drawCenteredString(
                font,
                WeaversParadiseKeyMappings.MINIGAME_UP.get().getTranslatedKeyMessage(),
                leftPos + 50,
                topPos + 211,
                0xFFFFFF
        );
        graphics.drawCenteredString(
                font,
                WeaversParadiseKeyMappings.MINIGAME_LEFT.get().getTranslatedKeyMessage(),
                leftPos + 100,
                topPos + 211,
                0xFFFFFF
        );
        graphics.drawCenteredString(
                font,
                WeaversParadiseKeyMappings.MINIGAME_DOWN.get().getTranslatedKeyMessage(),
                leftPos + 150,
                topPos + 211,
                0xFFFFFF
        );
        RenderSystem.disableBlend();
    }

    private void drawScaledCenteredString(
            GuiGraphics graphics,
            Component text,
            int centerX,
            int centerY,
            int maxWidth,
            int color
    ) {
        int textWidth = font.width(text);

        if (textWidth <= 0) {
            return;
        }

        float scale = Math.min(1.0f, (float) maxWidth / textWidth);

        graphics.pose().pushPose();
        graphics.pose().translate(centerX, centerY, 0);
        graphics.pose().scale(scale, scale, 1.0f);

        graphics.drawCenteredString(
                font,
                text,
                0,
                -font.lineHeight / 2,
                color
        );

        graphics.pose().popPose();
    }

    @Override
    protected void renderLabels(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {}
}
