package com.example.tickclicker.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class TickClickerScreen extends Screen {
    private Button captureButton;
    private Button intervalButton;
    private Button modeButton;
    private final Screen parent;

    public TickClickerScreen() {
        this(null);
    }

    public TickClickerScreen(Screen parent) {
        super(Component.literal("TickClicker Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 2 - 65;
        captureButton = addRenderableWidget(Button.builder(captureText(), b -> {
            ClientGameEvents.stop();
            TickClickerConfig.captureStarts = false;
            TickClickerConfig.capturing = true;
            b.setMessage(captureText());
        }).bounds(center - 105, top, 210, 20).build());

        addRenderableWidget(Button.builder(Component.literal("- 1 tick"), b -> {
            TickClickerConfig.intervalTicks = Math.max(1, TickClickerConfig.intervalTicks - 1);
            TickClickerConfig.save();
            updateLabels();
        }).bounds(center - 105, top + 27, 65, 20).build());

        intervalButton = addRenderableWidget(Button.builder(intervalText(), b -> {}).bounds(center - 35, top + 27, 140, 20).build());

        addRenderableWidget(Button.builder(Component.literal("+ 1 tick"), b -> {
            TickClickerConfig.intervalTicks = Math.min(1000, TickClickerConfig.intervalTicks + 1);
            TickClickerConfig.save();
            updateLabels();
        }).bounds(center + 40, top + 27, 65, 20).build());

        modeButton = addRenderableWidget(Button.builder(modeText(), b -> {
            TickClickerConfig.mode = TickClickerConfig.mode == TickClickerConfig.Mode.SEPARATE
                    ? TickClickerConfig.Mode.HELD : TickClickerConfig.Mode.SEPARATE;
            TickClickerConfig.save();
            updateLabels();
        }).bounds(center - 105, top + 54, 210, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(center - 50, top + 87, 100, 20).build());
    }

    private Component captureText() {
        return Component.literal(TickClickerConfig.capturing ? "Press a key or mouse button..." : "Target: " + TickClickerConfig.targetName() + " (Change)");
    }

    private Component intervalText() {
        return Component.literal("Interval: " + TickClickerConfig.intervalTicks + " ticks");
    }

    private Component modeText() {
        return Component.literal("Mode: " + (TickClickerConfig.mode == TickClickerConfig.Mode.SEPARATE
                ? "Separate press/release" : "Held continuously"));
    }

    private void updateLabels() {
        if (captureButton != null) captureButton.setMessage(captureText());
        if (intervalButton != null) intervalButton.setMessage(intervalText());
        if (modeButton != null) modeButton.setMessage(modeText());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 91, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Toggle: F8  |  Quick capture + start: F9  |  Settings: O", this.width / 2,
                this.height / 2 + 57, 0xB0B0B0);
        graphics.drawCenteredString(this.font, "Active: " + (TickClickerConfig.active ? "YES" : "NO"), this.width / 2,
                this.height / 2 + 70, TickClickerConfig.active ? 0x55FF55 : 0xFF7777);
        updateLabels();
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        TickClickerConfig.capturing = false;
        TickClickerConfig.save();
        this.minecraft.setScreen(parent);
    }
}
