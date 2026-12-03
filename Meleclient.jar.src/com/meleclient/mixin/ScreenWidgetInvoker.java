package com.meleclient.mixin;

import net.minecraft.class_364;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_437.class})
public interface ScreenWidgetInvoker {
  @Invoker("method_37063")
  <T extends class_364 & net.minecraft.class_4068 & net.minecraft.class_6379> T meleclient$addRenderableWidget(T paramT);
  
  @Invoker("method_37066")
  void meleclient$removeWidget(class_364 paramclass_364);
}


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\ScreenWidgetInvoker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */