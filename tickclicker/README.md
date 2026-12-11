# TickClicker (NeoForge 1.21.1)

A client-side key repeater mod for Minecraft Java 1.21.1 / NeoForge 21.1.x.

## Features

- Choose a keyboard key or mouse button as the target.
- Set an interval from 1 to 1000 game ticks (20 ticks = 1 second).
- **Separate** mode sends a discrete Minecraft key-mapping click at each interval.
- **Held** mode keeps the selected keybinding pressed until the mod is stopped.
- Settings are saved to `config/tickclicker-client.properties`.
- A quick-capture keybind lets you choose a new target without opening the settings screen.

## Default controls

- **F8**: Toggle TickClicker on/off.
- **F9**: Stop, then capture the next keyboard key or mouse button and immediately start using it.
- **O**: Open settings.

All three controls can be rebound in Minecraft's Controls menu under the TickClicker category.

In the settings screen, use **Target** to capture a key, the +/- buttons to change the interval, and **Mode** to switch between Separate and Held.

## Build

Requires Java 21 and Gradle 8.8 or newer.

From this folder, run:

```bash
gradle build
```

The built mod jar will be in `build/libs/`.

## Install

1. Build the jar, or open this Gradle project in IntelliJ IDEA and run the Gradle `build` task.
2. Put the resulting `tickclicker-1.0.0.jar` in your Minecraft `mods` folder.
3. Launch Minecraft 1.21.1 with NeoForge 21.1.172 or a compatible NeoForge 21.1.x release.

## Important behavior notes

This mod drives Minecraft's `KeyMapping` system. It activates Minecraft actions that are bound to the chosen keyboard/mouse input; it does not generate operating-system-wide input and does not move the mouse cursor. Some keys with no Minecraft keybinding may appear to do nothing. Separate mode uses Minecraft’s click queue (best for actions that respond to a key click); Held mode sets the keybinding down continuously (best for actions that respond to a held key). The mod automatically stops when a screen opens or the player is not in-world, and releases a held target when stopping.
