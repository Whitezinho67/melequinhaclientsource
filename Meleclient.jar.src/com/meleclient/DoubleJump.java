/*    */ package com.meleclient;
/*    */ 
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DoubleJump
/*    */ {
/*    */   private static final double JUMP_POWER = 0.42D;
/*    */   private static boolean prevJumpDown = false;
/*    */   private static boolean wasOnGround = true;
/*    */   
/*    */   public static void tick(class_310 mc) {
/* 16 */     class_746 p = mc.field_1724;
/* 17 */     if (p == null || mc.field_1687 == null) {
/* 18 */       prevJumpDown = false;
/* 19 */       wasOnGround = true;
/*    */       
/*    */       return;
/*    */     } 
/* 23 */     boolean jumpDown = mc.field_1690.field_1903.method_1434();
/*    */     
/* 25 */     boolean pressed = (jumpDown && !prevJumpDown);
/* 26 */     boolean onGround = p.method_24828();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     boolean grounded = (onGround || p.method_5799() || p.method_5771() || p.method_6101() || (p.method_31549()).field_7479 || p.method_6128());
/*    */     
/* 33 */     if (!grounded && Features.DOUBLE_JUMP.enabled && !Features.FLY.enabled && mc.field_1755 == null && pressed && !wasOnGround && 
/*    */       
/* 35 */       !p.method_5765()) {
/* 36 */       class_243 v = p.method_18798();
/* 37 */       p.method_18800(v.field_1352, 0.42D, v.field_1350);
/*    */     } 
/*    */     
/* 40 */     prevJumpDown = jumpDown;
/* 41 */     wasOnGround = onGround;
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\DoubleJump.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */