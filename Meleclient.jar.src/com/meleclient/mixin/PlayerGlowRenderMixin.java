/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.PlayerGlow;
/*    */ import net.minecraft.class_10017;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_897;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_897.class})
/*    */ public abstract class PlayerGlowRenderMixin<T extends class_1297, S extends class_10017>
/*    */ {
/*    */   @Inject(method = {"method_62354"}, at = {@At("TAIL")})
/*    */   private void meleclient$setLocalGlowOutline(T entity, S state, float tickDelta, CallbackInfo ci) {
/* 22 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity; if (PlayerGlow.shouldGlow(player))
/* 23 */         ((class_10017)state).field_61821 = PlayerGlow.colorRgb();  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"method_62406"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private void meleclient$keepMarkedPlayersRendered(T entity, CallbackInfoReturnable<Boolean> cir) {
/* 29 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity; if (PlayerGlow.shouldGlow(player))
/* 30 */         cir.setReturnValue(Boolean.valueOf(false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\PlayerGlowRenderMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */