/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Features;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.gen.Invoker;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_1657.class})
/*    */ public abstract class SafeWalkMixin
/*    */ {
/*    */   @Invoker(value = "method_21825", remap = false)
/*    */   protected abstract boolean meleclient$invokeVanillaStayingOnGroundSurface();
/*    */   
/*    */   @Redirect(method = {"method_18796"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_21825()Z", remap = false), remap = false, require = 1)
/*    */   private boolean meleclient$enableSafeWalkWithoutSneaking(class_1657 player) {
/* 28 */     class_310 minecraft = class_310.method_1551();
/* 29 */     if (minecraft.field_1724 == player && Features.SAFE_WALK.enabled) return true; 
/* 30 */     return ((SafeWalkMixin)player).meleclient$invokeVanillaStayingOnGroundSurface();
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\SafeWalkMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */