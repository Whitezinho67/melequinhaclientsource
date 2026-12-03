/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.FreeCam;
/*    */ import com.meleclient.Spectate;
/*    */ import net.minecraft.class_744;
/*    */ import net.minecraft.class_746;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_746.class})
/*    */ public abstract class LocalPlayerSpectateMixin {
/*    */   @Shadow
/*    */   public class_744 field_3913;
/*    */   
/*    */   @Inject(method = {"method_6007"}, at = {@At("HEAD")})
/*    */   private void meleclient$freezeSpectatedPlayer(CallbackInfo ci) {
/* 21 */     if ((Spectate.isActive() || FreeCam.isActive()) && this.field_3913 != null) {
/* 22 */       this.meleclient$inputBeforeSpectate = this.field_3913;
/* 23 */       this.field_3913 = new class_744();
/*    */     } 
/*    */   } @Unique
/*    */   private class_744 meleclient$inputBeforeSpectate;
/*    */   @Inject(method = {"method_6007"}, at = {@At("RETURN")})
/*    */   private void meleclient$restorePlayerInput(CallbackInfo ci) {
/* 29 */     if (this.meleclient$inputBeforeSpectate != null) {
/* 30 */       this.field_3913 = this.meleclient$inputBeforeSpectate;
/* 31 */       this.meleclient$inputBeforeSpectate = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\LocalPlayerSpectateMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */