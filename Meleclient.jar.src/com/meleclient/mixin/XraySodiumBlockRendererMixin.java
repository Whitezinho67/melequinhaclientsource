/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Xray;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Pseudo;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Coerce;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyArg;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Pseudo
/*    */ @Mixin(targets = {"net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer"}, remap = false)
/*    */ public abstract class XraySodiumBlockRendererMixin {
/*    */   @Unique
/* 19 */   private int meleclient$blockAlpha = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"renderModel"}, at = {@At("HEAD")}, remap = false, require = 0)
/*    */   private void meleclient$rememberAlpha(@Coerce Object model, class_2680 state, class_2338 pos, class_2338 origin, CallbackInfo ci) {
/* 25 */     this.meleclient$blockAlpha = Xray.alphaFor(state);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @ModifyArg(method = {"bufferQuad"}, at = @At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/api/util/ColorARGB;toABGR(I)I", remap = false), index = 0, remap = false, require = 0)
/*    */   private int meleclient$adjustVertexAlpha(int color) {
/* 36 */     int alpha = this.meleclient$blockAlpha;
/* 37 */     return (alpha >= 0) ? (alpha << 24 | color & 0xFFFFFF) : color;
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\XraySodiumBlockRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */