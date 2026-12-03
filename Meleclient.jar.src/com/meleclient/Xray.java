/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Xray
/*    */ {
/*    */   public static final int NON_ORE_ALPHA = 38;
/* 14 */   private static final Set<class_2248> ORES = Set.of(new class_2248[] { class_2246.field_10418, class_2246.field_29219, class_2246.field_10212, class_2246.field_29027, class_2246.field_27120, class_2246.field_29221, class_2246.field_10571, class_2246.field_29026, class_2246.field_10080, class_2246.field_29030, class_2246.field_10090, class_2246.field_29028, class_2246.field_10442, class_2246.field_29029, class_2246.field_10013, class_2246.field_29220, class_2246.field_23077, class_2246.field_10213, class_2246.field_22109 });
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
/*    */   public static boolean isActive() {
/* 30 */     return Features.XRAY.enabled;
/*    */   }
/*    */   
/*    */   public static boolean isOre(class_2248 block) {
/* 34 */     return ORES.contains(block);
/*    */   }
/*    */ 
/*    */   
/*    */   public static int alphaFor(class_2680 state) {
/* 39 */     if (!isActive()) return -1; 
/* 40 */     return isOre(state.method_26204()) ? 255 : 38;
/*    */   }
/*    */   
/*    */   public static void refresh() {
/* 44 */     class_310 mc = class_310.method_1551();
/* 45 */     if (mc.field_1769 != null) mc.field_1769.method_3279(); 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Xray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */