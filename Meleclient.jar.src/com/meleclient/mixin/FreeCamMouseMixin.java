/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.FreeCam;
/*    */ import net.minecraft.class_312;
/*    */ import net.minecraft.class_746;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_312.class})
/*    */ public abstract class FreeCamMouseMixin
/*    */ {
/*    */   @Redirect(method = {"method_1606"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_5872(DD)V", remap = false), remap = false)
/*    */   private void meleclient$rotateFreeCamera(class_746 player, double deltaYaw, double deltaPitch) {
/* 20 */     if (!FreeCam.applyMouseRotation(deltaYaw, deltaPitch))
/* 21 */       player.method_5872(deltaYaw, deltaPitch); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\FreeCamMouseMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */