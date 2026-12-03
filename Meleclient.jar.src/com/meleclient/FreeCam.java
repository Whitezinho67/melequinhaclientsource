/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1132;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_238;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_2828;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_5498;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public final class FreeCam {
/*     */   private static volatile boolean active;
/*     */   private static final int MAX_STATUS_PACKETS = 19;
/*     */   private static class_1937 startedLevel;
/*  31 */   private static class_243 position = class_243.field_1353;
/*  32 */   private static class_243 previousPosition = class_243.field_1353;
/*     */   private static float yaw;
/*     */   private static float pitch;
/*     */   private static float previousYaw;
/*     */   private static float previousPitch;
/*     */   private static class_5498 previousCameraType;
/*  38 */   private static double previousFovEffectScale = 1.0D;
/*     */   
/*     */   private static boolean previousBobView;
/*     */   
/*     */   private static float previousHealth;
/*     */   private static long lastFrameNanos;
/*     */   
/*     */   public static boolean isActive() {
/*  46 */     return active;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean applyMouseRotation(double deltaYaw, double deltaPitch) {
/*  51 */     if (!active) return false; 
/*  52 */     previousYaw = yaw;
/*  53 */     previousPitch = pitch;
/*  54 */     yaw = class_3532.method_15393(yaw + (float)deltaYaw * 0.15F);
/*  55 */     pitch = class_3532.method_15363(pitch + (float)deltaPitch * 0.15F, -90.0F, 90.0F);
/*  56 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tick(class_310 mc) {
/*  61 */     if (Features.FREECAM.enabled && !active) start(mc); 
/*  62 */     if (!Features.FREECAM.enabled && active) {
/*  63 */       stop(mc);
/*     */       return;
/*     */     } 
/*  66 */     if (!active)
/*     */       return; 
/*  68 */     if (mc == null || mc.field_1724 == null || mc.field_1687 == null || mc.field_1690 == null || mc.field_1687 != startedLevel) {
/*     */       
/*  70 */       stop(mc);
/*     */       return;
/*     */     } 
/*  73 */     if (mc.field_1724.method_6032() < previousHealth) {
/*  74 */       stop(mc);
/*     */       return;
/*     */     } 
/*  77 */     previousHealth = mc.field_1724.method_6032();
/*  78 */     if (mc.field_1690.method_31044() != class_5498.field_26664) {
/*  79 */       mc.field_1690.method_31043(class_5498.field_26664);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void start(class_310 mc) {
/*  84 */     if (mc == null || mc.field_1724 == null || mc.field_1687 == null || mc.field_1690 == null) {
/*  85 */       Features.FREECAM.enabled = false;
/*  86 */       Config.save();
/*     */       return;
/*     */     } 
/*  89 */     class_746 player = mc.field_1724;
/*  90 */     if (player.method_5854() != null) {
/*  91 */       Features.FREECAM.enabled = false;
/*  92 */       player.method_7353(ClientNotice.literal("FreeCam: saia do veículo antes de ativar."), true);
/*     */       
/*  94 */       Config.save();
/*     */       return;
/*     */     } 
/*  97 */     if (Spectate.isActive()) Spectate.stop(mc);
/*     */     
/*  99 */     previousCameraType = mc.field_1690.method_31044();
/* 100 */     previousFovEffectScale = ((Double)mc.field_1690.method_42454().method_41753()).doubleValue();
/* 101 */     previousBobView = ((Boolean)mc.field_1690.method_42448().method_41753()).booleanValue();
/* 102 */     previousHealth = player.method_6032();
/* 103 */     startedLevel = (class_1937)mc.field_1687;
/*     */     
/* 105 */     yaw = player.method_36454();
/* 106 */     pitch = player.method_36455();
/* 107 */     if (previousCameraType == class_5498.field_26666) {
/* 108 */       yaw = class_3532.method_15393(yaw + 180.0F);
/* 109 */       pitch = -pitch;
/*     */     } 
/* 111 */     position = player.method_33571();
/* 112 */     previousPosition = position;
/* 113 */     previousYaw = yaw;
/* 114 */     previousPitch = pitch;
/* 115 */     lastFrameNanos = System.nanoTime();
/*     */ 
/*     */     
/* 118 */     mc.field_1690.method_42454().method_41748(Double.valueOf(0.0D));
/* 119 */     mc.field_1690.method_42448().method_41748(Boolean.valueOf(false));
/* 120 */     active = true;
/* 121 */     mc.field_1690.method_31043(class_5498.field_26664);
/* 122 */     if (mc.field_1769 != null) mc.field_1769.method_3279(); 
/* 123 */     player.method_7353(ClientNotice.literal("FreeCam: câmera ativa · WASD move · Espaço/Shift sobe/desce · Sprint acelera"), true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void onGameRender() {
/* 129 */     class_310 mc = class_310.method_1551();
/* 130 */     if (!active || mc.field_1690 == null || mc.field_1724 == null || mc.field_1687 != startedLevel)
/*     */       return; 
/* 132 */     long now = System.nanoTime();
/* 133 */     double deltaSeconds = (now - lastFrameNanos) / 1.0E9D;
/* 134 */     lastFrameNanos = now;
/* 135 */     if (deltaSeconds > 0.1D) deltaSeconds = 0.1D; 
/* 136 */     if (deltaSeconds < 0.001D) deltaSeconds = 0.016D;
/*     */     
/* 138 */     previousPosition = position;
/* 139 */     previousYaw = yaw;
/* 140 */     previousPitch = pitch;
/* 141 */     if (mc.field_1755 != null) {
/*     */       return;
/*     */     }
/* 144 */     double forwardInput = (mc.field_1690.field_1894.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1881.method_1434() ? 1.0D : 0.0D);
/*     */     
/* 146 */     double sideInput = (mc.field_1690.field_1849.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1913.method_1434() ? 1.0D : 0.0D);
/*     */     
/* 148 */     double verticalInput = (mc.field_1690.field_1903.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1832.method_1434() ? 1.0D : 0.0D);
/*     */     
/* 150 */     class_243 forward = class_243.method_1030(0.0F, yaw);
/* 151 */     class_243 right = class_243.method_1030(0.0F, yaw + 90.0F);
/*     */ 
/*     */     
/* 154 */     class_243 movement = forward.method_1021(forwardInput).method_1019(right.method_1021(sideInput)).method_1031(0.0D, verticalInput, 0.0D);
/* 155 */     double length = movement.method_1033();
/* 156 */     if (length < 1.0E-6D)
/*     */       return; 
/* 158 */     double speed = 8.0D * Features.FREECAM.sliderSpeed;
/* 159 */     if (mc.field_1690.field_1867.method_1434()) speed *= 2.0D; 
/* 160 */     position = position.method_1019(movement.method_1021(speed * deltaSeconds / Math.max(1.0D, length)));
/*     */   }
/*     */   
/*     */   public static void stop(class_310 mc) {
/* 164 */     boolean wasActive = (active || Features.FREECAM.enabled);
/* 165 */     active = false;
/* 166 */     if (mc != null && mc.field_1690 != null) {
/* 167 */       if (previousCameraType != null) mc.field_1690.method_31043(previousCameraType); 
/* 168 */       mc.field_1690.method_42454().method_41748(Double.valueOf(previousFovEffectScale));
/* 169 */       mc.field_1690.method_42448().method_41748(Boolean.valueOf(previousBobView));
/* 170 */       if (mc.field_1769 != null) { Objects.requireNonNull(mc.field_1769); mc.execute(mc.field_1769::method_3279); }
/*     */     
/*     */     } 
/* 173 */     startedLevel = null;
/* 174 */     position = class_243.field_1353;
/* 175 */     previousPosition = class_243.field_1353;
/* 176 */     yaw = pitch = previousYaw = previousPitch = 0.0F;
/* 177 */     previousHealth = 0.0F;
/* 178 */     previousCameraType = null;
/* 179 */     lastFrameNanos = 0L;
/* 180 */     Features.FREECAM.enabled = false;
/* 181 */     if (wasActive) Config.save(); 
/*     */   }
/*     */   
/*     */   public static class_243 interpolatedPosition(float partialTick) {
/* 185 */     return new class_243(
/* 186 */         class_3532.method_16436(partialTick, previousPosition.field_1352, position.field_1352), 
/* 187 */         class_3532.method_16436(partialTick, previousPosition.field_1351, position.field_1351), 
/* 188 */         class_3532.method_16436(partialTick, previousPosition.field_1350, position.field_1350));
/*     */   }
/*     */   
/*     */   public static float interpolatedYaw(float partialTick) {
/* 192 */     return previousYaw + class_3532.method_15393(yaw - previousYaw) * partialTick;
/*     */   }
/*     */   
/*     */   public static float interpolatedPitch(float partialTick) {
/* 196 */     return class_3532.method_16439(partialTick, previousPitch, pitch);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_239 bodyHitResult(class_310 mc, float partialTick) {
/* 201 */     if (!active || mc == null || mc.field_1724 == null) return null; 
/* 202 */     return mc.field_1724.method_5745(4.5D, partialTick, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_239 cameraBlockHitResult(class_310 mc, float partialTick) {
/* 207 */     if (!active || mc == null || mc.field_1724 == null || mc.field_1687 == null) return null; 
/* 208 */     class_243 start = interpolatedPosition(partialTick);
/* 209 */     class_243 look = class_243.method_1030(interpolatedPitch(partialTick), 
/* 210 */         interpolatedYaw(partialTick));
/* 211 */     class_243 end = start.method_1019(look.method_1021(4.5D));
/* 212 */     return (class_239)mc.field_1687.method_17742(new class_3959(start, end, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)mc.field_1724));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void teleportToCamera(class_310 mc) {
/* 218 */     teleportDirectToCamera(mc);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void teleportDirectToCamera(class_310 mc) {
/* 223 */     if (!active || mc == null || mc.field_1724 == null || mc.field_1687 == null) {
/* 224 */       if (mc != null && mc.field_1724 != null) {
/* 225 */         mc.field_1724.method_7353(ClientNotice.literal("FreeCam: ative antes do TP."), true);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 231 */     class_746 player = mc.field_1724;
/* 232 */     class_243 cameraEye = interpolatedPosition(1.0F);
/* 233 */     class_243 desiredFeet = new class_243(cameraEye.field_1352, cameraEye.field_1351 - player.method_5751(), cameraEye.field_1350);
/* 234 */     class_243 destination = findSafePosition(mc, player, desiredFeet);
/* 235 */     if (destination == null) {
/* 236 */       player.method_7353(ClientNotice.literal("FreeCam: posição indisponível."), true);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 241 */     float targetYaw = yaw;
/* 242 */     float targetPitch = pitch;
/* 243 */     class_310 client = mc;
/* 244 */     class_5321<class_1937> dimension = mc.field_1687.method_27983();
/* 245 */     UUID playerId = player.method_5667();
/* 246 */     class_1132 integratedServer = mc.method_1576();
/*     */     
/* 248 */     if (integratedServer != null) {
/*     */       try {
/* 250 */         integratedServer.execute(() -> {
/*     */               class_3222 serverPlayer = integratedServer.method_3760().method_14602(playerId);
/*     */ 
/*     */ 
/*     */               
/*     */               class_3218 serverLevel = integratedServer.method_3847(dimension);
/*     */ 
/*     */ 
/*     */               
/*     */               if (serverPlayer == null || serverLevel == null) {
/*     */                 client.execute(());
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */ 
/*     */               
/*     */               class_238 serverBox = serverPlayer.method_5829().method_997(destination.method_1020(serverPlayer.method_73189()));
/*     */ 
/*     */               
/*     */               if (!serverLevel.method_8587((class_1297)serverPlayer, serverBox)) {
/*     */                 client.execute(());
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */ 
/*     */               
/*     */               boolean moved = serverPlayer.method_48105(serverLevel, destination.field_1352, destination.field_1351, destination.field_1350, Set.of(), targetYaw, targetPitch, true);
/*     */ 
/*     */               
/*     */               client.execute(());
/*     */             });
/*     */ 
/*     */         
/*     */         return;
/* 286 */       } catch (RuntimeException exception) {
/* 287 */         player.method_7353(ClientNotice.literal("FreeCam: tentando TP."), true);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 292 */     if (player.field_3944 == null) {
/* 293 */       player.method_7353(ClientNotice.literal("FreeCam: sem conexão."), true);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 298 */     double distance = player.method_73189().method_1022(destination);
/* 299 */     int packetsRequired = (int)Math.ceil(distance / 10.0D) - 1;
/* 300 */     if (packetsRequired > 19) packetsRequired = 0;
/*     */ 
/*     */     
/* 303 */     for (int i = 0; i < packetsRequired; i++) {
/* 304 */       player.field_3944.method_52787((class_2596)new class_2828.class_5911(true, true));
/*     */     }
/* 306 */     player.field_3944.method_52787((class_2596)new class_2828.class_2829(destination.field_1352, destination.field_1351, destination.field_1350, true, true));
/*     */ 
/*     */     
/* 309 */     stop(mc);
/* 310 */     player.method_5814(destination.field_1352, destination.field_1351, destination.field_1350);
/* 311 */     player.method_18799(class_243.field_1353);
/* 312 */     player.field_6017 = 0.0D;
/* 313 */     player.method_7353(ClientNotice.literal("FreeCam: TP enviado."), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_243 findSafePosition(class_310 mc, class_746 player, class_243 desired) {
/* 320 */     List<class_243> candidates = new ArrayList<>();
/* 321 */     for (int x = -4; x <= 4; x++) {
/* 322 */       for (int z = -4; z <= 4; z++) {
/* 323 */         for (int y = -4; y <= 8; y++) {
/* 324 */           candidates.add(desired.method_1031(x * 0.25D, y * 0.25D, z * 0.25D));
/*     */         }
/*     */       } 
/*     */     } 
/* 328 */     candidates.sort(Comparator.comparingDouble(candidate -> candidate.method_1025(desired)));
/* 329 */     for (class_243 candidate : candidates) {
/* 330 */       class_243 safe = safeCandidate(mc, player, candidate);
/* 331 */       if (safe != null) return safe; 
/*     */     } 
/* 333 */     return null;
/*     */   }
/*     */   
/*     */   private static class_243 safeCandidate(class_310 mc, class_746 player, class_243 candidate) {
/* 337 */     class_2338 feet = class_2338.method_49637(candidate.field_1352, candidate.field_1351, candidate.field_1350);
/* 338 */     if (mc.field_1687.method_31606(feet) || mc.field_1687.method_31606(feet.method_10086(2))) return null; 
/* 339 */     class_238 box = player.method_5829().method_997(candidate.method_1020(player.method_73189()));
/* 340 */     return mc.field_1687.method_8587((class_1297)player, box) ? candidate : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void applySpeed(double speed) {
/* 345 */     Features.FREECAM.setSliderSpeed(speed);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void saveOfficialSpeed() {
/* 350 */     Config.save();
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\FreeCam.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */