/*    */ package com.meleclient.mixin;
/*    */ 
/*    */ import com.meleclient.NoFall;
/*    */ import com.meleclient.TpPlayer;
/*    */ import net.minecraft.class_2535;
/*    */ import net.minecraft.class_2596;
/*    */ import net.minecraft.class_2828;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @Mixin({class_2535.class})
/*    */ public abstract class ConnectionMixin
/*    */ {
/*    */   @Inject(method = {"method_10743(Lnet/minecraft/class_2596;)V"}, at = {@At("HEAD")})
/*    */   private void meleclient$applyNoFall(class_2596<?> packet, CallbackInfo callbackInfo) {
/* 20 */     class_310 client = class_310.method_1551();
/* 21 */     if (packet instanceof class_2828) { class_2828 movePacket = (class_2828)packet;
/* 22 */       if (!TpPlayer.isSendingTeleportPacket() && 
/* 23 */         NoFall.shouldSpoofGround(client))
/* 24 */         ((ServerboundMovePlayerPacketAccessor)movePacket)
/* 25 */           .meleclient$setOnGround(true);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\ConnectionMixin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */