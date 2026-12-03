/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.GiroDeCabecaClient;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_10042;
/*    */ import net.minecraft.class_10055;
/*    */ import net.minecraft.class_1058;
/*    */ import net.minecraft.class_11659;
/*    */ import net.minecraft.class_11683;
/*    */ import net.minecraft.class_12075;
/*    */ import net.minecraft.class_1921;
/*    */ import net.minecraft.class_3879;
/*    */ import net.minecraft.class_3887;
/*    */ import net.minecraft.class_4587;
/*    */ import net.minecraft.class_922;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_922.class})
/*    */ public abstract class LivingEntityRendererEtMixin
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   protected List<class_3887> field_4738;
/*    */   @Unique
/*    */   private List<class_3887> meleclient$featureBackup;
/*    */   
/*    */   @Inject(method = {"render"}, at = {@At("HEAD")})
/*    */   private void meleclient$keepOnlyAlienFeatures(class_10042 state, class_4587 matrices, class_11659 queue, class_12075 cameraState, CallbackInfo ci) {
/* 40 */     if (state instanceof class_10055) { class_10055 playerState = (class_10055)state;
/* 41 */       if (GiroDeCabecaClient.shouldRenderAlien(playerState)) {
/*    */ 
/*    */         
/* 44 */         this.meleclient$featureBackup = new ArrayList<>(this.field_4738);
/* 45 */         this.field_4738.removeIf(feature -> !(feature instanceof com.meleclient.alien.AlienFeatureRenderer));
/*    */         return;
/*    */       }  }
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Redirect(method = {"render"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V")})
/*    */   private void meleclient$skipVanillaPlayerModel(class_11659 queue, class_3879 model, Object state, class_4587 matrices, class_1921 layer, int light, int overlay, int color, class_1058 sprite, int outlineColor, class_11683.class_11792 crumblingOverlay) {
/* 68 */     if (state instanceof class_10055) { class_10055 playerState = (class_10055)state;
/* 69 */       if (GiroDeCabecaClient.shouldRenderAlien(playerState))
/*    */         return;  }
/*    */     
/* 72 */     queue.method_73490(model, state, matrices, layer, light, overlay, color, sprite, outlineColor, crumblingOverlay);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"render"}, at = {@At("TAIL")})
/*    */   private void meleclient$restoreHumanFeatures(class_10042 state, class_4587 matrices, class_11659 queue, class_12075 cameraState, CallbackInfo ci) {
/* 83 */     if (this.meleclient$featureBackup == null) {
/*    */       return;
/*    */     }
/* 86 */     this.field_4738.clear();
/* 87 */     this.field_4738.addAll(this.meleclient$featureBackup);
/* 88 */     this.meleclient$featureBackup = null;
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\LivingEntityRendererEtMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */