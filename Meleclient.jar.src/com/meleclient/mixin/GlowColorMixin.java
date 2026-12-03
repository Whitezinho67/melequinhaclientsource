/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.PlayerGlow;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_1297.class})
/*    */ public abstract class GlowColorMixin
/*    */ {
/*    */   @Inject(method = {"method_22861"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private void meleclient$glowColor(CallbackInfoReturnable<Integer> callbackInfo) {
/* 16 */     class_1297 entity = (class_1297)this;
/* 17 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity; if (player.method_36361() && PlayerGlow.shouldGlow(player))
/* 18 */         callbackInfo.setReturnValue(Integer.valueOf(PlayerGlow.colorRgb()));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\GlowColorMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */