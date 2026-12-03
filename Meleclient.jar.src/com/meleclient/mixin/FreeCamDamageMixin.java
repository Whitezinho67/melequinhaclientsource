/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.FreeCam;
/*    */ import net.minecraft.class_1282;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @Mixin({class_1297.class})
/*    */ public abstract class FreeCamDamageMixin
/*    */ {
/*    */   @Inject(method = {"method_48922"}, at = {@At("HEAD")}, remap = false)
/*    */   private void meleclient$disableFreeCamOnDamage(class_1282 source, CallbackInfo ci) {
/* 18 */     class_310 client = class_310.method_1551();
/* 19 */     if (FreeCam.isActive() && client.field_1724 == this)
/* 20 */       FreeCam.stop(client); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\FreeCamDamageMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */