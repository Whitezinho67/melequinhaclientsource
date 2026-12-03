package com.meleclient.mixin;

import net.minecraft.class_2828;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2828.class})
public interface ServerboundMovePlayerPacketAccessor {
  @Mutable
  @Accessor("field_29179")
  void meleclient$setOnGround(boolean paramBoolean);
}


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\ServerboundMovePlayerPacketAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */