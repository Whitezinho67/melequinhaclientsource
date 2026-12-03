/*    */ package com.meleclient;
/*    */ 
/*    */ import net.minecraft.class_10255;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ public final class BoatFlight
/*    */ {
/*    */   private static final double MOVEMENT_SPEED = 0.045D;
/*    */   private static final double VERTICAL_SPEED = 0.16D;
/*    */   private static final double VELOCITY_DRAG = 0.82D;
/*    */   private static volatile class_10255 controlledBoat;
/*    */   private static volatile boolean smoothServerCorrections = true;
/*    */   private static boolean originalNoGravity;
/*    */   
/*    */   public static void tick(class_310 mc) {
/*    */     class_10255 boat;
/* 21 */     class_746 player = mc.field_1724;
/* 22 */     class_1297 vehicle = (player == null) ? null : player.method_5854();
/*    */     
/* 24 */     if (controlledBoat != null && (!Features.BOAT_FLIGHT.enabled || vehicle != controlledBoat))
/*    */     {
/* 26 */       restoreGravity();
/*    */     }
/*    */     
/* 29 */     if (Features.BOAT_FLIGHT.enabled && player != null && vehicle instanceof class_10255) {
/* 30 */       boat = (class_10255)vehicle;
/*    */     } else {
/*    */       return;
/*    */     } 
/* 34 */     if (controlledBoat != boat) {
/* 35 */       restoreGravity();
/* 36 */       controlledBoat = boat;
/* 37 */       originalNoGravity = boat.method_5740();
/*    */     } 
/*    */ 
/*    */     
/* 41 */     boat.method_5875(true);
/*    */ 
/*    */     
/* 44 */     double forward = (mc.field_1690.field_1894.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1881.method_1434() ? 1.0D : 0.0D);
/*    */     
/* 46 */     double strafe = (mc.field_1690.field_1849.method_1434() ? 1.0D : 0.0D) - (mc.field_1690.field_1913.method_1434() ? 1.0D : 0.0D);
/*    */ 
/*    */     
/* 49 */     double verticalKeys = (mc.field_1690.field_1903.method_1434() ? 1.0D : 0.0D) - ((MeleclientClient.BOAT_FLIGHT_DESCEND != null && MeleclientClient.BOAT_FLIGHT_DESCEND.method_1434()) ? 1.0D : 0.0D);
/*    */ 
/*    */     
/* 52 */     class_243 look = player.method_5720();
/* 53 */     double yaw = Math.toRadians(player.method_36454());
/* 54 */     class_243 right = new class_243(Math.cos(yaw), 0.0D, Math.sin(yaw));
/*    */ 
/*    */     
/* 57 */     class_243 input = look.method_1021(forward).method_1019(right.method_1021(strafe)).method_1031(0.0D, verticalKeys, 0.0D);
/*    */     
/* 59 */     double inputLength = input.method_1033();
/* 60 */     if (inputLength > 1.0D) {
/* 61 */       input = input.method_1021(1.0D / inputLength);
/*    */     }
/*    */     
/* 64 */     double speedMultiplier = Features.BOAT_FLIGHT.speedMultiplier();
/* 65 */     class_243 velocity = boat.method_18798();
/* 66 */     double x = velocity.field_1352 * 0.82D + input.field_1352 * 0.045D * speedMultiplier;
/* 67 */     double y = velocity.field_1351 * 0.82D + input.field_1351 * 0.16D * speedMultiplier;
/* 68 */     double z = velocity.field_1350 * 0.82D + input.field_1350 * 0.045D * speedMultiplier;
/* 69 */     boat.method_18800(x, y, z);
/*    */   }
/*    */   
/*    */   public static boolean smoothServerCorrections() {
/* 73 */     return smoothServerCorrections;
/*    */   }
/*    */   
/*    */   public static void setSmoothServerCorrections(boolean smooth) {
/* 77 */     smoothServerCorrections = smooth;
/*    */   }
/*    */   
/*    */   public static void toggleSmoothServerCorrections() {
/* 81 */     smoothServerCorrections = !smoothServerCorrections;
/* 82 */     Config.save();
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean shouldIgnoreServerCorrections() {
/* 87 */     return (smoothServerCorrections && controlledBoat != null);
/*    */   }
/*    */   
/*    */   private static void restoreGravity() {
/* 91 */     if (controlledBoat != null) {
/* 92 */       controlledBoat.method_5875(originalNoGravity);
/* 93 */       controlledBoat = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\BoatFlight.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */