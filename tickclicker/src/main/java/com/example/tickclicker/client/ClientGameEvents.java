package com.example.tickclicker.client;

import com.example.tickclicker.TickClicker;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = TickClicker.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class ClientGameEvents {
    private static boolean loaded;

    private ClientGameEvents() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!loaded) {
            TickClickerConfig.load();
            loaded = true;
        }

        while (ClientModEvents.QUICK_CAPTURE.consumeClick()) {
            stop();
            TickClickerConfig.captureStarts = true;
            TickClickerConfig.capturing = true;
        }
        while (ClientModEvents.OPEN_CONFIG.consumeClick()) {
            stop();
            Minecraft.getInstance().setScreen(new TickClickerScreen());
        }
        while (ClientModEvents.TOGGLE.consumeClick()) {
            if (TickClickerConfig.active) stop(); else start();
        }

        if (!TickClickerConfig.active) return;
        if (Minecraft.getInstance().screen != null || Minecraft.getInstance().player == null) {
            stop();
            return;
        }

        if (TickClickerConfig.mode == TickClickerConfig.Mode.HELD) {
            KeyMapping.set(TickClickerConfig.target, true);
        } else {
            TickClickerConfig.tickCounter++;
            if (TickClickerConfig.tickCounter >= TickClickerConfig.intervalTicks) {
                KeyMapping.click(TickClickerConfig.target);
                TickClickerConfig.tickCounter = 0;
            }
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (!TickClickerConfig.capturing || event.getAction() != InputConstants.PRESS) return;
        if (event.getKey() == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) {
            TickClickerConfig.capturing = false;
            return;
        }
        TickClickerConfig.target = InputConstants.getKey(event.getKey(), event.getScanCode());
        TickClickerConfig.capturing = false;
        TickClickerConfig.save();
        if (TickClickerConfig.captureStarts) {
            TickClickerConfig.captureStarts = false;
            start();
        }
    }

    @SubscribeEvent
    public static void onMouseInput(InputEvent.MouseButton.Pre event) {
        if (!TickClickerConfig.capturing || event.getAction() != InputConstants.PRESS) return;
        TickClickerConfig.target = InputConstants.Type.MOUSE.getOrCreate(event.getButton());
        TickClickerConfig.capturing = false;
        TickClickerConfig.save();
        event.setCanceled(true);
        if (TickClickerConfig.captureStarts) {
            TickClickerConfig.captureStarts = false;
            start();
        }
    }

    public static void start() {
        if (TickClickerConfig.target == null) return;
        TickClickerConfig.active = true;
        TickClickerConfig.tickCounter = 0;
        if (TickClickerConfig.mode == TickClickerConfig.Mode.HELD) {
            KeyMapping.set(TickClickerConfig.target, true);
        }
    }

    public static void stop() {
        if (TickClickerConfig.active && TickClickerConfig.mode == TickClickerConfig.Mode.HELD) {
            KeyMapping.set(TickClickerConfig.target, false);
        }
        TickClickerConfig.active = false;
        TickClickerConfig.tickCounter = 0;
    }
}
