![HitTint](banner.svg)

# HitTint

Set hurt overlay RGB colour and opacity percentage for living entities.

![Animated illustration](preview.gif)

## Installation
Download [HitTint-1.0.0.jar](https://github.com/worldw1/HitTint/releases/latest) and place it alongside Fabric API in your mods folder. Requires Minecraft Java 1.21.11, Fabric Loader 0.18.4+ and Java 21.

## New in 1.1.0
Restore the native damage overlay without removing the mod. Existing installations can add the line below manually. Use true or false for switches, decimal numbers for counts and 0xRRGGBB for colours.

    vanilla=0

## Settings
After the first launch close Minecraft and edit config/hittint.properties. Restart to apply. Switches use 1 for on and 0 for off. HUD coordinates use scaled pixels from the upper left.

    rgb=0xFF4778
    opacity=45
## Build
Open settings.gradle in IntelliJ with Java 21 and Gradle 9.2.1. Run gradle clean build and find the remapped JAR under build/libs. Preview is illustrative. Gameplay testing pending.

© 2026 [worldw1](https://github.com/worldw1) · All rights reserved.
