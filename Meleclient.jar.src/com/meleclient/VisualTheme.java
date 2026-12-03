/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.Properties;
/*    */ 
/*    */ public final class VisualTheme
/*    */ {
/*  7 */   private static final String[] NAMES = new String[] { "Amarelo", "Roxo", "Vermelho", "Azul", "Verde" };
/*  8 */   private static final int[] COLORS = new int[] { -10166, -4752385, -39291, -12199704, -10167663 };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 15 */   private static int colorIndex = 0;
/*    */   private static boolean animationsEnabled = true;
/* 17 */   private static int outerOpacityPercent = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public static void load(Properties properties) {
/*    */     try {
/* 23 */       colorIndex = Math.floorMod(Integer.parseInt(properties.getProperty("ui.color", "0")), COLORS.length);
/* 24 */     } catch (NumberFormatException ignored) {
/* 25 */       colorIndex = 0;
/*    */     } 
/* 27 */     animationsEnabled = Boolean.parseBoolean(properties.getProperty("ui.animations", "true"));
/*    */     try {
/* 29 */       outerOpacityPercent = clampOpacity(Integer.parseInt(properties.getProperty("ui.opacity", "0")));
/* 30 */     } catch (NumberFormatException ignored) {
/* 31 */       outerOpacityPercent = 0;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void save(Properties properties) {
/* 36 */     properties.setProperty("ui.color", Integer.toString(colorIndex));
/* 37 */     properties.setProperty("ui.animations", Boolean.toString(animationsEnabled));
/* 38 */     properties.setProperty("ui.opacity", Integer.toString(outerOpacityPercent));
/*    */   }
/*    */   
/* 41 */   public static int colorIndex() { return colorIndex; }
/* 42 */   public static int colorCount() { return COLORS.length; }
/* 43 */   public static int accent() { return COLORS[colorIndex]; }
/* 44 */   public static String colorName() { return NAMES[colorIndex]; }
/* 45 */   public static boolean animationsEnabled() { return animationsEnabled; } public static int outerOpacityPercent() {
/* 46 */     return outerOpacityPercent;
/*    */   }
/*    */   public static void setOuterOpacityPercent(int percent) {
/* 49 */     outerOpacityPercent = clampOpacity(percent);
/*    */   }
/*    */   
/*    */   public static void cycleColor() {
/* 53 */     colorIndex = (colorIndex + 1) % COLORS.length;
/*    */   }
/*    */   
/*    */   public static void toggleAnimations() {
/* 57 */     animationsEnabled = !animationsEnabled;
/*    */   }
/*    */   
/*    */   public static int panelBackground() {
/* 61 */     return tint(-15725290, accent(), 0.12D, 200);
/*    */   } public static int outerBackground() {
/* 63 */     int alpha = Math.round(outerOpacityPercent * 255.0F / 100.0F);
/* 64 */     return alpha << 24 | accent() & 0xFFFFFF;
/*    */   }
/* 66 */   public static int rowBackground() { return tint(-15264995, accent(), 0.1D, 104); }
/* 67 */   public static int hoverBackground() { return tint(-14345427, accent(), 0.2D, 160); }
/* 68 */   public static int activeRowBackground() { return tint(-14411221, accent(), 0.2D, 152); }
/* 69 */   public static int headerBackground() { return tint(-15068128, accent(), 0.2D, 176); }
/* 70 */   public static int borderColor() { return withAlpha(accent(), 104); } public static int mutedAccent() {
/* 71 */     return withAlpha(accent(), 136);
/*    */   }
/*    */   private static int tint(int base, int accent, double amount, int alpha) {
/* 74 */     int r = mix(base >>> 16 & 0xFF, accent >>> 16 & 0xFF, amount);
/* 75 */     int g = mix(base >>> 8 & 0xFF, accent >>> 8 & 0xFF, amount);
/* 76 */     int b = mix(base & 0xFF, accent & 0xFF, amount);
/* 77 */     return alpha << 24 | r << 16 | g << 8 | b;
/*    */   }
/*    */   
/*    */   private static int mix(int base, int accent, double amount) {
/* 81 */     return (int)Math.round(base * (1.0D - amount) + accent * amount);
/*    */   }
/*    */   
/*    */   private static int withAlpha(int color, int alpha) {
/* 85 */     return color & 0xFFFFFF | alpha << 24;
/*    */   }
/*    */   
/*    */   private static int clampOpacity(int percent) {
/* 89 */     return Math.max(0, Math.min(40, percent));
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\VisualTheme.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */