/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_2596;
/*    */ import net.minecraft.class_2828;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TpPlayer
/*    */ {
/*    */   private static final double MULTIPLAYER_MAX_DISTANCE = 512.0D;
/* 16 */   private static final ThreadLocal<Boolean> SENDING_TELEPORT_PACKET = ThreadLocal.withInitial(() -> Boolean.valueOf(false));
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static double distanceToLoadedPlayer(class_310 mc, UUID targetId) {
/* 22 */     if (mc == null || mc.field_1724 == null || mc.field_1687 == null || targetId == null) return -1.0D; 
/* 23 */     class_1657 target = findLoadedPlayer(mc, targetId);
/* 24 */     return (target == null) ? -1.0D : mc.field_1724.method_73189().method_1022(target.method_73189());
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean isSendingTeleportPacket() {
/* 29 */     return ((Boolean)SENDING_TELEPORT_PACKET.get()).booleanValue();
/*    */   }
/*    */   
/*    */   public static boolean teleport(class_310 mc, UUID targetId, String targetName) {
/* 33 */     class_746 player = mc.field_1724;
/* 34 */     if (player == null || mc.field_1687 == null || targetId == null) return false; 
/* 35 */     if (player.method_5854() != null) {
/* 36 */       player.method_7353(ClientNotice.literal("Tp Player: saia do veículo."), false);
/*    */       
/* 38 */       return false;
/*    */     } 
/*    */     
/* 41 */     class_1657 target = findLoadedPlayer(mc, targetId);
/* 42 */     if (target == null || target == player) {
/* 43 */       player.method_7353(ClientNotice.literal("Tp Player: jogador indisponível."), false);
/*    */       
/* 45 */       return false;
/*    */     } 
/* 47 */     if (player.field_3944 == null) {
/* 48 */       player.method_7353(ClientNotice.literal("Tp Player: sem conexão."), false);
/* 49 */       return false;
/*    */     } 
/*    */     
/* 52 */     class_243 destination = target.method_73189();
/* 53 */     double distance = player.method_73189().method_1022(destination);
/* 54 */     boolean integratedServer = (mc.method_1576() != null);
/* 55 */     if (!integratedServer && distance > 512.0D) {
/* 56 */       player.method_7353(ClientNotice.literal("Tp Player: alvo muito longe."), false);
/*    */       
/* 58 */       return false;
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 63 */     int packetsRequired = (int)Math.ceil(distance / 10.0D) - 1;
/* 64 */     if (packetsRequired > 19) packetsRequired = 0; 
/* 65 */     SENDING_TELEPORT_PACKET.set(Boolean.valueOf(true));
/*    */     try {
/* 67 */       for (int i = 0; i < packetsRequired; i++) {
/* 68 */         player.field_3944.method_52787((class_2596)new class_2828.class_5911(true, true));
/*    */       }
/* 70 */       player.field_3944.method_52787((class_2596)new class_2828.class_2829(destination.field_1352, destination.field_1351, destination.field_1350, true, true));
/*    */     }
/*    */     finally {
/*    */       
/* 74 */       SENDING_TELEPORT_PACKET.remove();
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 79 */     player.method_5814(destination.field_1352, destination.field_1351, destination.field_1350);
/* 80 */     player.method_18799(class_243.field_1353);
/* 81 */     player.field_6017 = 0.0D;
/*    */     
/* 83 */     player.method_7353(ClientNotice.literal("Tp Player: " + targetName), true);
/* 84 */     return true;
/*    */   }
/*    */   
/*    */   private static class_1657 findLoadedPlayer(class_310 mc, UUID uuid) {
/* 88 */     for (class_1657 candidate : mc.field_1687.method_18456()) {
/* 89 */       if (uuid.equals(candidate.method_5667())) return candidate; 
/*    */     } 
/* 91 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\TpPlayer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */