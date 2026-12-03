/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import net.minecraft.class_12247;
/*    */ import net.minecraft.class_1921;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.gen.Invoker;
/*    */ 
/*    */ @Mixin({class_1921.class})
/*    */ public interface RenderTypeInvoker {
/*    */   @Invoker(value = "method_75940", remap = false)
/*    */   static class_1921 meleclient$create(String name, class_12247 setup) {
/* 12 */     throw new AssertionError();
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\RenderTypeInvoker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */