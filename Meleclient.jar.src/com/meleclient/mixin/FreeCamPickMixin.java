/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Features;
/*    */ import com.meleclient.FreeCam;
/*    */ import net.minecraft.class_239;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_757;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_757.class})
/*    */ public abstract class FreeCamPickMixin
/*    */ {
/*    */   @Inject(method = {"method_3190"}, at = {@At("TAIL")}, remap = false)
/*    */   private void meleclient$pickFromPlayerBody(float partialTick, CallbackInfo ci) {
/* 18 */     if (!FreeCam.isActive())
/* 19 */       return;  class_310 client = class_310.method_1551();
/* 20 */     if (client.field_1724 == null || client.field_1687 == null) {
/*    */       return;
/*    */     }
/* 23 */     class_239 target = Features.FREECAM.manual ? FreeCam.cameraBlockHitResult(client, partialTick) : FreeCam.bodyHitResult(client, partialTick);
/* 24 */     if (target != null) client.field_1765 = target; 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\FreeCamPickMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */