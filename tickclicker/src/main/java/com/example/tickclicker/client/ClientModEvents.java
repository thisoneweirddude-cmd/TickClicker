package com.example.tickclicker.client;

import com.example.tickclicker.TickClicker;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = TickClicker.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class ClientModEvents {
    public static final KeyMapping TOGGLE = new KeyMapping(
            "key.tickclicker.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F8,
            "key.categories.tickclicker");
    public static final KeyMapping OPEN_CONFIG = new KeyMapping(
            "key.tickclicker.config", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_O,
            "key.categories.tickclicker");
    public static final KeyMapping QUICK_CAPTURE = new KeyMapping(
            "key.tickclicker.quick_capture", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F9,
            "key.categories.tickclicker");

    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE);
        event.register(OPEN_CONFIG);
        event.register(QUICK_CAPTURE);
    }
}
