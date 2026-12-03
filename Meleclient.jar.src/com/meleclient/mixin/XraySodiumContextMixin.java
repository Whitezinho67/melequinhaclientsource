/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Xray;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2680;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Pseudo;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Pseudo
/*    */ @Mixin(targets = {"net/caffeinemc/mods/sodium/client/render/model/AbstractBlockRenderContext"}, remap = false)
/*    */ public abstract class XraySodiumContextMixin
/*    */ {
/*    */   @Shadow
/*    */   protected class_2680 state;
/*    */   
/*    */   @Inject(method = {"shouldDrawSide"}, at = {@At("HEAD")}, cancellable = true, remap = false, require = 0)
/*    */   private void meleclient$keepOreFaces(class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
/* 22 */     if (Xray.isActive() && Xray.isOre(this.state.method_26204())) cir.setReturnValue(Boolean.valueOf(true)); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\XraySodiumContextMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */