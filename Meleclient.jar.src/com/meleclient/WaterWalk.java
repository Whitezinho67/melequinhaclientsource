/*    */ package com.meleclient;
/*    */ 
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3486;
/*    */ import net.minecraft.class_3610;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WaterWalk
/*    */ {
/*    */   private static final double SURFACE_TOLERANCE = 0.46D;
/*    */   private static final double SURFACE_CLEARANCE = 0.025D;
/*    */   private static final double JUMP_POWER = 0.42D;
/*    */   private static boolean previousJumpDown;
/*    */   
/*    */   public static void tick(class_310 mc) {
/* 21 */     if (mc == null)
/* 22 */       return;  boolean jumpDown = mc.field_1690.field_1903.method_1434();
/* 23 */     boolean jumpPressed = (jumpDown && !previousJumpDown);
/* 24 */     previousJumpDown = jumpDown;
/*    */     
/* 26 */     if (!Features.WATER_WALK.enabled || mc.field_1724 == null || mc.field_1687 == null || mc.field_1755 != null) {
/*    */       return;
/*    */     }
/* 29 */     class_746 player = mc.field_1724;
/* 30 */     if (player.method_29504() || player.method_7325() || player.method_5777(class_3486.field_15517) || player
/* 31 */       .method_5777(class_3486.field_15518) || (player.method_31549()).field_7479 || player
/* 32 */       .method_6128() || player.method_5765()) {
/*    */       return;
/*    */     }
/*    */     
/* 36 */     class_2338 waterPos = class_2338.method_49637(player.method_23317(), player.method_23318() - 0.25D, player.method_23321());
/* 37 */     class_3610 fluid = mc.field_1687.method_8316(waterPos);
/* 38 */     if (!fluid.method_15767(class_3486.field_15517))
/*    */       return; 
/* 40 */     double surfaceY = (waterPos.method_10264() + fluid.method_15763((class_1922)mc.field_1687, waterPos));
/* 41 */     double surfaceGap = surfaceY - player.method_23318();
/* 42 */     if (surfaceGap < -0.46D || surfaceGap > 0.46D)
/*    */       return; 
/* 44 */     class_243 velocity = player.method_18798();
/* 45 */     if (jumpPressed) {
/*    */       
/* 47 */       player.method_5814(player.method_23317(), surfaceY + 0.025D, player.method_23321());
/* 48 */       player.method_18800(velocity.field_1352, 0.42D, velocity.field_1350);
/* 49 */       player.method_24830(false);
/* 50 */       player.field_6017 = 0.0D;
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 55 */     if (velocity.field_1351 > 0.02D) {
/*    */       return;
/*    */     }
/*    */     
/* 59 */     player.method_5814(player.method_23317(), surfaceY + 0.025D, player.method_23321());
/* 60 */     player.method_18800(velocity.field_1352, 0.0D, velocity.field_1350);
/* 61 */     player.method_24830(true);
/* 62 */     player.field_6017 = 0.0D;
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\WaterWalk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */