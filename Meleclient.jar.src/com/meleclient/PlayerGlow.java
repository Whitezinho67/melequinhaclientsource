/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_1657;
/*    */ 
/*    */ 
/*    */ public final class PlayerGlow
/*    */ {
/* 12 */   private static final String[] COLOR_NAMES = new String[] { "Magenta", "Ciano", "Amarelo", "Verde", "Azul", "Branco" };
/*    */   
/* 14 */   private static final int[] COLOR_RGB = new int[] { 16733624, 3792075, 16766046, 7725962, 8300543, 16052474 };
/* 15 */   private static final Set<UUID> SELECTED = new LinkedHashSet<>();
/* 16 */   private static int colorIndex = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean shouldGlow(class_1657 player) {
/* 21 */     return (Features.PLAYER_GLOW.enabled && (!Features.PLAYER_GLOW.manual || SELECTED
/* 22 */       .contains(player.method_5667())));
/*    */   }
/*    */   
/*    */   public static int colorRgb() {
/* 26 */     return COLOR_RGB[Math.max(0, Math.min(colorIndex, COLOR_RGB.length - 1))];
/*    */   }
/*    */   
/*    */   public static String colorName() {
/* 30 */     return COLOR_NAMES[Math.max(0, Math.min(colorIndex, COLOR_NAMES.length - 1))];
/*    */   }
/*    */   
/*    */   public static int colorIndex() {
/* 34 */     return colorIndex;
/*    */   }
/*    */   
/*    */   public static void cycleColor() {
/* 38 */     colorIndex = (colorIndex + 1) % COLOR_NAMES.length;
/* 39 */     Config.save();
/*    */   }
/*    */   
/*    */   public static void toggleSelected(UUID uuid) {
/* 43 */     if (!SELECTED.add(uuid)) SELECTED.remove(uuid); 
/* 44 */     Config.save();
/*    */   }
/*    */   
/*    */   public static boolean isSelected(UUID uuid) {
/* 48 */     return SELECTED.contains(uuid);
/*    */   }
/*    */   
/*    */   public static int selectedCount() {
/* 52 */     return SELECTED.size();
/*    */   }
/*    */   
/*    */   public static void clearSelected() {
/* 56 */     if (SELECTED.isEmpty())
/* 57 */       return;  SELECTED.clear();
/* 58 */     Config.save();
/*    */   }
/*    */   
/*    */   public static void selectVisible(List<UUID> uuids, boolean selected) {
/* 62 */     if (selected) { SELECTED.addAll(uuids); }
/* 63 */     else { SELECTED.removeAll(uuids); }
/* 64 */      Config.save();
/*    */   }
/*    */   
/*    */   public static String serializeSelected() {
/* 68 */     return SELECTED.stream().map(UUID::toString).sorted().reduce((a, b) -> a + "," + a).orElse("");
/*    */   }
/*    */   
/*    */   public static void load(String serialized, String savedColor) {
/* 72 */     SELECTED.clear();
/* 73 */     if (serialized != null && !serialized.isBlank()) {
/* 74 */       for (String value : serialized.split(",")) {
/*    */         try {
/* 76 */           SELECTED.add(UUID.fromString(value.trim()));
/* 77 */         } catch (IllegalArgumentException illegalArgumentException) {}
/*    */       } 
/*    */     }
/*    */     
/*    */     try {
/* 82 */       colorIndex = Math.max(0, Math.min(Integer.parseInt(savedColor), COLOR_NAMES.length - 1));
/* 83 */     } catch (NumberFormatException ignored) {
/* 84 */       colorIndex = 0;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\PlayerGlow.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */