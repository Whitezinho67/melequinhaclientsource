/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.GiroDeCabecaClient;
/*    */ import com.meleclient.MeleclientClient;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin(value = {MeleclientClient.class}, remap = false)
/*    */ public abstract class MeleclientBindMixin {
/*    */   @Inject(method = {"onInitializeClient"}, at = {@At("TAIL")}, remap = false)
/*    */   private void meleclient$registerSpin360Bind(CallbackInfo ci) {
/* 14 */     GiroDeCabecaClient.registerSpinKeyBinding();
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\MeleclientBindMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */