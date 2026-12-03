/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.BlockEsp;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_638;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_638.class})
/*    */ public abstract class BlockEspBlockUpdateMixin {
/*    */   @Inject(method = {"method_41928"}, at = {@At("TAIL")})
/*    */   private void meleclient$refreshBlockEsp(class_2338 position, class_2680 state, int flags, CallbackInfo callbackInfo) {
/* 16 */     BlockEsp.onServerBlockUpdate(position, state);
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\BlockEspBlockUpdateMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */