package com.example.tickclicker.client;

import com.example.tickclicker.TickClicker;
import com.mojang.blaze3d.platform.InputConstants;
import net.neoforged.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class TickClickerConfig {
    public enum Mode { SEPARATE, HELD }

    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("tickclicker-client.properties");
    public static InputConstants.Key target = InputConstants.Type.KEYSYM.getOrCreate(82); // R
    public static int intervalTicks = 2;
    public static Mode mode = Mode.SEPARATE;
    public static boolean capturing = false;
    public static boolean captureStarts = false;
    public static boolean active = false;
    public static int tickCounter = 0;

    private TickClickerConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            String type = p.getProperty("targetType", "KEYSYM");
            int value = Integer.parseInt(p.getProperty("targetCode", "82"));
            InputConstants.Type inputType = switch (type) {
                case "MOUSE" -> InputConstants.Type.MOUSE;
                case "SCANCODE" -> InputConstants.Type.SCANCODE;
                default -> InputConstants.Type.KEYSYM;
            };
            target = inputType.getOrCreate(value);
            intervalTicks = Math.max(1, Math.min(1000, Integer.parseInt(p.getProperty("intervalTicks", "2"))));
            mode = Mode.valueOf(p.getProperty("mode", "SEPARATE"));
        } catch (Exception e) {
            TickClicker.LOGGER.warn("Could not load TickClicker config; using defaults", e);
        }
    }

    public static void save() {
        Properties p = new Properties();
        String type = target.getType() == InputConstants.Type.MOUSE ? "MOUSE" :
                target.getType() == InputConstants.Type.SCANCODE ? "SCANCODE" : "KEYSYM";
        p.setProperty("targetType", type);
        p.setProperty("targetCode", Integer.toString(target.getValue()));
        p.setProperty("intervalTicks", Integer.toString(intervalTicks));
        p.setProperty("mode", mode.name());
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "TickClicker client settings");
            }
        } catch (IOException e) {
            TickClicker.LOGGER.warn("Could not save TickClicker config", e);
        }
    }

    public static String targetName() {
        return target.getDisplayName().getString();
    }
}
