package dev.worldw1.hittint;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;

public final class HitTint implements ClientModInitializer {
  private static final Config C = new Config("vanilla", "0", "rgb", "0xFF4778", "opacity", "45");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "vanilla" -> C.number(key, fallback, 0, 1);
      case "rgb" -> C.number(key, fallback, 0, 16777215);
      case "opacity" -> C.number(key, fallback, 0, 100);
      default -> fallback;
    };
  }

  public void onInitializeClient() {}
}
