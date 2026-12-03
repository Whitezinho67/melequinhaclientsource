/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Xray;
/*    */ import net.minecraft.class_11515;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_4696;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_4696.class})
/*    */ public abstract class XrayRenderTypeMixin
/*    */ {
/*    */   @Inject(method = {"method_23679"}, at = {@At("RETURN")}, cancellable = true, require = 0)
/*    */   private static void meleclient$useTranslucentChunkLayer(class_2680 state, CallbackInfoReturnable<class_11515> cir) {
/* 17 */     if (Xray.isActive()) cir.setReturnValue(class_11515.field_60926); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\XrayRenderTypeMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */