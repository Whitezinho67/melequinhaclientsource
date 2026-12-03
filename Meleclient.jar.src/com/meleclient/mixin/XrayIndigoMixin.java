/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Xray;
/*    */ import net.fabricmc.fabric.api.renderer.v1.mesh.MutableQuadView;
/*    */ import net.minecraft.class_11515;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2680;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Pseudo;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Pseudo
/*    */ @Mixin(targets = {"net/fabricmc/fabric/impl/client/indigo/renderer/render/AltModelBlockRendererImpl"}, remap = false)
/*    */ public abstract class XrayIndigoMixin
/*    */ {
/*    */   @Shadow
/*    */   private class_2680 blockState;
/*    */   
/*    */   @Inject(method = {"shouldCullFace"}, at = {@At("RETURN")}, cancellable = true, remap = false, require = 0)
/*    */   private void meleclient$showOreSides(class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
/* 24 */     if (Xray.isActive() && Xray.isOre(this.blockState.method_26204())) cir.setReturnValue(Boolean.valueOf(false));
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"transform"}, at = {@At("RETURN")}, cancellable = true, remap = false, require = 0)
/*    */   private void meleclient$applyIndigoAlpha(MutableQuadView quad, CallbackInfoReturnable<Boolean> cir) {
/* 30 */     int alpha = Xray.alphaFor(this.blockState);
/* 31 */     if (alpha > 0 && alpha < 255) {
/* 32 */       quad.renderLayer(class_11515.field_60926);
/* 33 */       for (int vertex = 0; vertex < 4; vertex++) {
/* 34 */         int color = quad.color(vertex);
/* 35 */         quad.color(vertex, alpha << 24 | color & 0xFFFFFF);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\XrayIndigoMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */