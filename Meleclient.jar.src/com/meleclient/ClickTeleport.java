/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2828;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public final class ClickTeleport
/*     */ {
/*     */   public static final double SINGLEPLAYER_REACH = 512.0D;
/*     */   private static final double MULTIPLAYER_RAY_REACH = 210.0D;
/*     */   private static final int MAX_STATUS_PACKETS = 19;
/*     */   
/*     */   public static boolean attemptFromAim(class_310 mc) {
/*  30 */     class_746 player = mc.field_1724;
/*  31 */     if (player == null || mc.field_1687 == null) return false;
/*     */     
/*  33 */     boolean singleplayer = (mc.method_1576() != null);
/*  34 */     double reach = singleplayer ? 512.0D : 210.0D;
/*  35 */     class_4184 camera = mc.field_1773.method_19418();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  40 */     class_243 cameraPos = FreeCam.isActive() ? FreeCam.interpolatedPosition(1.0F) : camera.method_71156();
/*     */ 
/*     */     
/*  43 */     float cameraPitch = FreeCam.isActive() ? FreeCam.interpolatedPitch(1.0F) : camera.method_19329();
/*     */ 
/*     */     
/*  46 */     float cameraYaw = FreeCam.isActive() ? FreeCam.interpolatedYaw(1.0F) : camera.method_19330();
/*  47 */     class_243 direction = class_243.method_1030(cameraPitch, cameraYaw).method_1021(reach);
/*  48 */     class_243 targetPos = cameraPos.method_1019(direction);
/*  49 */     class_3959 context = new class_3959(cameraPos, targetPos, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)player);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  56 */     class_3965 blockHit = mc.field_1687.method_17742(context);
/*  57 */     if (blockHit.method_17783() == class_239.class_240.field_1332) {
/*  58 */       return attempt(mc, blockHit, singleplayer, FreeCam.isActive());
/*     */     }
/*     */     
/*  61 */     player.method_7353(ClientNotice.literal("Click TP: mire em um bloco."), true);
/*  62 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean attempt(class_310 mc, class_3965 hit, boolean singleplayer, boolean fromFreeCam) {
/*  66 */     class_746 player = mc.field_1724;
/*  67 */     if (player == null || mc.field_1687 == null) return false;
/*     */     
/*  69 */     class_2338 clicked = hit.method_17777();
/*  70 */     class_2350 side = hit.method_17780();
/*  71 */     class_2680 state = mc.field_1687.method_8320(clicked);
/*  72 */     class_265 shape = state.method_26220((class_1922)mc.field_1687, clicked);
/*  73 */     if (shape.method_1110()) shape = state.method_26218((class_1922)mc.field_1687, clicked); 
/*  74 */     double height = shape.method_1110() ? 1.0D : shape.method_1105(class_2350.class_2351.field_11052);
/*     */ 
/*     */ 
/*     */     
/*  78 */     class_243 destination = new class_243(clicked.method_10263() + 0.5D + side.method_10148(), clicked.method_10264() + height, clicked.method_10260() + 0.5D + side.method_10165());
/*  79 */     if (fromFreeCam) {
/*  80 */       destination = findNearbySafePosition(mc, player, destination);
/*  81 */       if (destination == null) {
/*  82 */         player.method_7353(ClientNotice.literal("Click TP: posição bloqueada."), true);
/*  83 */         return false;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  88 */     boolean noFallOnDescendingTeleport = (Features.NO_FALL.enabled && !Features.NO_FALL.manual && destination.field_1351 < player.method_23318());
/*     */     
/*  90 */     if (player.field_3944 == null) {
/*  91 */       player.method_7353(ClientNotice.literal("Click TP: sem conexão ativa com o servidor."), false);
/*  92 */       return false;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  97 */     int packetsRequired = (int)Math.ceil(player.method_73189().method_1022(destination) / 10.0D) - 1;
/*  98 */     if (packetsRequired > 19) packetsRequired = 0; 
/*  99 */     for (int i = 0; i < packetsRequired; i++) {
/* 100 */       player.field_3944.method_52787((class_2596)new class_2828.class_5911(true, true));
/*     */     }
/* 102 */     player.field_3944.method_52787((class_2596)new class_2828.class_2829(destination.field_1352, destination.field_1351, destination.field_1350, true, true));
/*     */ 
/*     */     
/* 105 */     player.method_5814(destination.field_1352, destination.field_1351, destination.field_1350);
/* 106 */     player.method_18799(class_243.field_1353);
/* 107 */     player.field_6017 = 0.0D;
/* 108 */     if (noFallOnDescendingTeleport) {
/*     */ 
/*     */ 
/*     */       
/* 112 */       if (player.field_3944 != null) {
/* 113 */         player.field_3944.method_52787((class_2596)new class_2828.class_5911(true, true));
/*     */       }
/* 115 */       player.method_24830(true);
/*     */     } 
/* 117 */     player.method_7353(ClientNotice.literal("Click TP: enviado."), true);
/* 118 */     return true;
/*     */   }
/*     */   
/*     */   private static class_243 findNearbySafePosition(class_310 mc, class_746 player, class_243 desired) {
/* 122 */     List<class_243> candidates = new ArrayList<>();
/* 123 */     for (int x = -4; x <= 4; x++) {
/* 124 */       for (int z = -4; z <= 4; z++) {
/* 125 */         for (int y = -4; y <= 8; y++) {
/* 126 */           candidates.add(desired.method_1031(x * 0.25D, y * 0.25D, z * 0.25D));
/*     */         }
/*     */       } 
/*     */     } 
/* 130 */     candidates.sort(Comparator.comparingDouble(candidate -> candidate.method_1025(desired)));
/* 131 */     for (class_243 candidate : candidates) {
/* 132 */       class_2338 feet = class_2338.method_49637(candidate.field_1352, candidate.field_1351, candidate.field_1350);
/* 133 */       if (mc.field_1687.method_31606(feet) || !mc.field_1687.method_22340(feet))
/* 134 */         continue;  class_238 box = player.method_5829().method_997(candidate.method_1020(player.method_73189()));
/* 135 */       if (mc.field_1687.method_8587((class_1297)player, box)) return candidate; 
/*     */     } 
/* 137 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\ClickTeleport.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */