/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.EntityEsp;
/*    */ import net.minecraft.class_1007;
/*    */ import net.minecraft.class_11890;
/*    */ import net.minecraft.class_1657;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_1007.class})
/*    */ public abstract class EspHealthVisibilityMixin<T extends class_11890>
/*    */ {
/*    */   @Inject(method = {"method_74935"}, at = {@At("RETURN")}, cancellable = true, remap = false)
/*    */   private void meleclient$showHealthBillboard(T entity, double distance, CallbackInfoReturnable<Boolean> cir) {
/* 17 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity;
/* 18 */       if (EntityEsp.forceHealthNameTag(player, ((Boolean)cir.getReturnValue()).booleanValue()))
/* 19 */         cir.setReturnValue(Boolean.valueOf(true));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\EspHealthVisibilityMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */