/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.EntityEsp;
/*    */ import com.meleclient.FriendRegistry;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin(value = {EntityEsp.class}, remap = false)
/*    */ public abstract class EntityEspFriendMixin {
/*    */   private static final int MELECLIENT_FRIEND_RED = -53200;
/*    */   
/*    */   @Inject(method = {"entityColor"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private static void meleclient$friendEspColor(class_1297 entity, class_310 client, CallbackInfoReturnable<Integer> cir) {
/* 19 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity; if (FriendRegistry.contains(player.method_5477().getString()))
/* 20 */         cir.setReturnValue(Integer.valueOf(-53200));  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"isTarget"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private static void meleclient$keepFriendRed(class_1297 entity, class_310 client, CallbackInfoReturnable<Boolean> cir) {
/* 26 */     if (entity instanceof class_1657) { class_1657 player = (class_1657)entity; if (FriendRegistry.contains(player.method_5477().getString()))
/* 27 */         cir.setReturnValue(Boolean.valueOf(false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\EntityEspFriendMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */