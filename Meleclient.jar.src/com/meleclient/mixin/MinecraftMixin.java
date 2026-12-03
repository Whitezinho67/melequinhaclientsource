/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.ClickTeleport;
/*    */ import com.meleclient.Features;
/*    */ import com.meleclient.Spectate;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_310.class})
/*    */ public abstract class MinecraftMixin
/*    */ {
/*    */   @Inject(method = {"method_1583"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private void meleclient$handleLongRangeClickTeleport(CallbackInfo callbackInfo) {
/* 18 */     class_310 client = (class_310)this;
/* 19 */     if (Spectate.isActive()) {
/* 20 */       callbackInfo.cancel();
/*    */       return;
/*    */     } 
/* 23 */     if (client.field_1724 == null || client.field_1755 != null)
/* 24 */       return;  if (Features.CLICK_TP.enabled) {
/* 25 */       ClickTeleport.attemptFromAim(client);
/* 26 */       callbackInfo.cancel();
/*    */     } 
/*    */   }
/*    */   
/*    */   @Inject(method = {"method_1536"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void meleclient$preventSpectatedAttack(CallbackInfoReturnable<Boolean> cir) {
/* 32 */     if (Spectate.isActive()) cir.setReturnValue(Boolean.valueOf(false)); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\MinecraftMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */