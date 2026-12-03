/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.BoatFlight;
/*    */ import net.minecraft.class_2692;
/*    */ import net.minecraft.class_634;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @Mixin({class_634.class})
/*    */ public abstract class BoatCorrectionMixin
/*    */ {
/*    */   @Inject(method = {"method_11134"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void meleclient$smoothBoatCorrections(class_2692 packet, CallbackInfo ci) {
/* 17 */     if (BoatFlight.shouldIgnoreServerCorrections()) ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\BoatCorrectionMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */