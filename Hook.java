package dev.worldw1.hittint.mixin;

import dev.worldw1.hittint.HitTint;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(net.minecraft.client.renderer.texture.OverlayTexture.class)
public class Hook {
  @ModifyConstant(method = "<init>", constant = @Constant(intValue = -1291911168))
  private int tint(int original) {
    if(HitTint.num("vanilla",0)==1)return original;
    int c = HitTint.num("rgb", 0xff4778);
    int a = 255 - Math.clamp(HitTint.num("opacity", 45), 0, 100) * 255 / 100;
    return (a << 24) | (c & 0xffffff);
  }
}
