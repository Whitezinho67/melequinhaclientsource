/*     */ package com.meleclient;
/*     */ 
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Fly
/*     */ {
/*     */   private static final int DOUBLE_TAP_WINDOW_TICKS = 7;
/*     */   private static final double FLY_SPEED = 0.2D;
/*     */   private static class_746 controlledPlayer;
/*     */   private static boolean originalNoGravity;
/*     */   private static boolean flying;
/*     */   private static boolean previousJumpDown;
/*     */   private static long tickCounter;
/*  19 */   private static long lastJumpTick = -4611686018427387904L;
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isFlying() {
/*  24 */     return flying;
/*     */   }
/*     */   
/*     */   public static void tick(class_310 mc) {
/*  28 */     class_746 player = mc.field_1724;
/*  29 */     boolean jumpDown = (mc.field_1690 != null && mc.field_1690.field_1903.method_1434());
/*     */     
/*  31 */     if (!Features.FLY.enabled || player == null || mc.field_1687 == null || 
/*  32 */       Spectate.isActive() || player.method_5765() || player.method_6128()) {
/*  33 */       stop(mc);
/*  34 */       previousJumpDown = jumpDown;
/*  35 */       tickCounter++;
/*     */       
/*     */       return;
/*     */     } 
/*  39 */     boolean jumpPressed = (jumpDown && !previousJumpDown);
/*  40 */     previousJumpDown = jumpDown;
/*  41 */     if (mc.field_1755 == null && jumpPressed) {
/*  42 */       if (tickCounter - lastJumpTick <= 7L) {
/*  43 */         setFlying(!flying, player);
/*  44 */         lastJumpTick = -4611686018427387904L;
/*     */       } else {
/*  46 */         lastJumpTick = tickCounter;
/*     */       } 
/*     */     }
/*  49 */     tickCounter++;
/*     */     
/*  51 */     if (!flying)
/*  52 */       return;  if (controlledPlayer != player) {
/*  53 */       restoreGravity();
/*  54 */       controlledPlayer = player;
/*  55 */       originalNoGravity = player.method_5740();
/*     */     } 
/*  57 */     player.method_5875(true);
/*  58 */     player.field_6017 = 0.0D;
/*     */ 
/*     */     
/*  61 */     if (mc.field_1755 != null) {
/*  62 */       player.method_18799(class_243.field_1353);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  67 */     double forward = (mc.field_1690.field_1894.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1881.method_1434() ? 1.0D : 0.0D);
/*     */     
/*  69 */     double strafe = (mc.field_1690.field_1849.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1913.method_1434() ? 1.0D : 0.0D);
/*  70 */     double yaw = Math.toRadians(player.method_36454());
/*  71 */     class_243 forwardVector = new class_243(-Math.sin(yaw), 0.0D, Math.cos(yaw));
/*     */     
/*  73 */     class_243 rightVector = new class_243(-Math.cos(yaw), 0.0D, -Math.sin(yaw));
/*  74 */     class_243 horizontal = forwardVector.method_1021(forward).method_1019(rightVector.method_1021(strafe));
/*  75 */     if (horizontal.method_1027() > 1.0D) horizontal = horizontal.method_1029();
/*     */ 
/*     */     
/*  78 */     double vertical = (mc.field_1690.field_1903.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1832.method_1434() ? 1.0D : 0.0D);
/*  79 */     double speed = 0.2D * Features.FLY.sliderSpeed;
/*  80 */     double response = 0.5D;
/*  81 */     class_243 current = player.method_18798();
/*  82 */     double targetX = horizontal.field_1352 * speed;
/*  83 */     double targetY = vertical * speed;
/*  84 */     double targetZ = horizontal.field_1350 * speed;
/*  85 */     player.method_18800(current.field_1352 + (targetX - current.field_1352) * response, current.field_1351 + (targetY - current.field_1351) * response, current.field_1350 + (targetZ - current.field_1350) * response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void stop(class_310 mc) {
/*  92 */     if (flying || controlledPlayer != null) {
/*  93 */       flying = false;
/*  94 */       restoreGravity();
/*  95 */       if (mc != null && mc.field_1724 != null) mc.field_1724.method_18799(class_243.field_1353); 
/*     */     } 
/*  97 */     lastJumpTick = -4611686018427387904L;
/*     */   }
/*     */   
/*     */   private static void setFlying(boolean enabled, class_746 player) {
/* 101 */     flying = enabled;
/* 102 */     if (enabled) {
/* 103 */       controlledPlayer = player;
/* 104 */       originalNoGravity = player.method_5740();
/* 105 */       player.method_5875(true);
/* 106 */       player.method_18799(class_243.field_1353);
/* 107 */       player.method_7353(ClientNotice.literal("Fly: voo ativado. Espaço sobe, agachar desce; duplo pulo desativa."), true);
/*     */     } else {
/*     */       
/* 110 */       restoreGravity();
/* 111 */       player.method_18799(class_243.field_1353);
/* 112 */       player.method_7353(ClientNotice.literal("Fly: voo desativado."), true);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void restoreGravity() {
/* 117 */     if (controlledPlayer != null) {
/* 118 */       controlledPlayer.method_5875(originalNoGravity);
/* 119 */       controlledPlayer = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Fly.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */