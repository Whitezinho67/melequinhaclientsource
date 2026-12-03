/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.Xray;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_1920;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_4587;
/*    */ import net.minecraft.class_4588;
/*    */ import net.minecraft.class_778;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyArg;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_778.class})
/*    */ public abstract class XrayBlockRendererMixin
/*    */ {
/*    */   @Unique
/* 26 */   private static final ThreadLocal<Integer> MELECLIENT$BLOCK_ALPHA = ThreadLocal.withInitial(() -> Integer.valueOf(-1));
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"method_3374"}, at = {@At("HEAD")}, require = 0)
/*    */   private void meleclient$beginBlock(class_1920 level, List<?> parts, class_2680 state, class_2338 pos, class_4587 pose, class_4588 consumer, boolean checkSides, int packedLight, CallbackInfo ci) {
/* 32 */     MELECLIENT$BLOCK_ALPHA.set(Integer.valueOf(Xray.alphaFor(state)));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"method_3374"}, at = {@At("RETURN")}, require = 0)
/*    */   private void meleclient$endBlock(class_1920 level, List<?> parts, class_2680 state, class_2338 pos, class_4587 pose, class_4588 consumer, boolean checkSides, int packedLight, CallbackInfo ci) {
/* 39 */     MELECLIENT$BLOCK_ALPHA.remove();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @ModifyArg(method = {"method_3365"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4588;method_22919(Lnet/minecraft/class_4587$class_4665;Lnet/minecraft/class_777;FFFFII)V"), index = 5, require = 0)
/*    */   private static float meleclient$makeNonOreTranslucent(float existingAlpha) {
/* 49 */     int alpha = ((Integer)MELECLIENT$BLOCK_ALPHA.get()).intValue();
/* 50 */     return (alpha > 0 && alpha < 255) ? (existingAlpha * alpha / 255.0F) : existingAlpha;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"method_68826"}, at = {@At("RETURN")}, cancellable = true, require = 0)
/*    */   private static void meleclient$revealOreFaces(class_1920 level, class_2680 state, boolean checkSides, class_2350 direction, class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
/* 57 */     if (Xray.isActive() && Xray.isOre(state.method_26204())) cir.setReturnValue(Boolean.valueOf(true)); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\XrayBlockRendererMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */