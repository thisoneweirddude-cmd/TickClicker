package com.example.tickclicker;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(TickClicker.MOD_ID)
public final class TickClicker {
    public static final String MOD_ID = "tickclicker";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public TickClicker() {
        // This is a client-side utility; client events are registered in client-only classes.
    }
}
