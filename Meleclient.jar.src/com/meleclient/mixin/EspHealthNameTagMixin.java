/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.EntityEsp;
/*    */ import net.minecraft.class_10017;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_897;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_897.class})
/*    */ public abstract class EspHealthNameTagMixin<T extends class_1297, S extends class_10017> {
/*    */   @Inject(method = {"method_62426"}, at = {@At("RETURN")}, cancellable = true, remap = false)
/*    */   private void meleclient$useVanillaHealthBillboard(T entity, CallbackInfoReturnable<class_2561> cir) {
/* 18 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity;
/* 19 */       cir.setReturnValue(EntityEsp.healthNameTag(player, (class_2561)cir.getReturnValue())); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\EspHealthNameTagMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */