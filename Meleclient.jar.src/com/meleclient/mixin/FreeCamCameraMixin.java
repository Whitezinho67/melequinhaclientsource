/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.FreeCam;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_4184;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyArgs;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyVariable;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
/*    */ 
/*    */ @Mixin({class_4184.class})
/*    */ public abstract class FreeCamCameraMixin {
/*    */   @Shadow(remap = false)
/*    */   private boolean field_18719;
/*    */   
/*    */   @Inject(method = {"method_19321"}, at = {@At("HEAD")}, remap = false)
/*    */   private void meleclient$moveDetachedCamera(class_1937 level, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
/* 24 */     if (FreeCam.isActive()) FreeCam.onGameRender();
/*    */   
/*    */   }
/*    */   
/*    */   @ModifyArgs(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19327(DDD)V"), remap = false)
/*    */   private void meleclient$setCameraPosition(Args args) {
/* 30 */     if (!FreeCam.isActive())
/* 31 */       return;  class_243 position = FreeCam.interpolatedPosition(1.0F);
/* 32 */     args.set(0, Double.valueOf(position.field_1352));
/* 33 */     args.set(1, Double.valueOf(position.field_1351));
/* 34 */     args.set(2, Double.valueOf(position.field_1350));
/*    */   }
/*    */ 
/*    */   
/*    */   @ModifyArgs(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V"), remap = false)
/*    */   private void meleclient$setCameraRotation(Args args) {
/* 40 */     if (!FreeCam.isActive())
/* 41 */       return;  args.set(0, Float.valueOf(FreeCam.interpolatedYaw(1.0F)));
/* 42 */     args.set(1, Float.valueOf(FreeCam.interpolatedPitch(1.0F)));
/*    */   }
/*    */ 
/*    */   
/*    */   @ModifyVariable(method = {"method_19318"}, at = @At("HEAD"), ordinal = 0, argsOnly = true, remap = false)
/*    */   private float meleclient$disableCameraPullback(float distance) {
/* 48 */     return FreeCam.isActive() ? 0.0F : distance;
/*    */   }
/*    */ 
/*    */   
/*    */   @Inject(method = {"method_19321"}, at = {@At("TAIL")}, remap = false)
/*    */   private void meleclient$keepAvatarVisible(class_1937 level, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
/* 54 */     if (FreeCam.isActive()) this.field_18719 = true; 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\FreeCamCameraMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */