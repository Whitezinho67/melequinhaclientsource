/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.FreeCam;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_852;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_852.class})
/*    */ public abstract class FreeCamVisGraphMixin
/*    */ {
/*    */   @Inject(method = {"method_3682"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private void meleclient$keepOccludedChunksVisible(class_2338 pos, CallbackInfo ci) {
/* 16 */     if (FreeCam.isActive()) ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\FreeCamVisGraphMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */