/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.GiroDeCabecaClient;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_636;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_636.class})
/*    */ public abstract class ClientPlayerInteractionManagerSpinMixin {
/*    */   @Inject(method = {"attackEntity"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void meleclient$waitForSpin(class_1657 player, class_1297 target, CallbackInfo ci) {
/* 17 */     if (player == (class_310.method_1551()).field_1724 && GiroDeCabecaClient.isSpin360Active()) {
/* 18 */       ci.cancel();
/*    */     }
/*    */   }
/*    */   
/*    */   @Inject(method = {"attackEntity"}, at = {@At("TAIL")})
/*    */   private void meleclient$triggerSpinAfterPlayerAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
/* 24 */     GiroDeCabecaClient.triggerSpin360(player, target);
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\ClientPlayerInteractionManagerSpinMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */