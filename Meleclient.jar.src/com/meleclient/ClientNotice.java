/*    */ package com.meleclient;
/*    */ 
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_332;
/*    */ 
/*    */ public final class ClientNotice {
/*    */   private static final int YELLOW = -10166;
/*    */   private static final int GREEN = -9051227;
/*    */   private static final int RED = -34953;
/*    */   private static volatile Notice active;
/*    */   
/*    */   private static final class Notice extends Record {
/*    */     private final String label;
/*    */     private final String state;
/*    */     private final int stateColor;
/*    */     private final long expiresAt;
/*    */     
/* 19 */     private Notice(String label, String state, int stateColor, long expiresAt) { this.label = label; this.state = state; this.stateColor = stateColor; this.expiresAt = expiresAt; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/meleclient/ClientNotice$Notice;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 19 */       //   0	7	0	this	Lcom/meleclient/ClientNotice$Notice; } public String label() { return this.label; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/ClientNotice$Notice;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/meleclient/ClientNotice$Notice; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/meleclient/ClientNotice$Notice;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #19	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/meleclient/ClientNotice$Notice;
/* 19 */       //   0	8	1	o	Ljava/lang/Object; } public String state() { return this.state; } public int stateColor() { return this.stateColor; } public long expiresAt() { return this.expiresAt; }
/*    */   
/*    */   }
/*    */   
/*    */   public static void initialize() {
/* 24 */     HudElementRegistry.addLast(
/* 25 */         class_2960.method_60655("meleclient", "client_notice"), (graphics, tickCounter) -> render(graphics));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static class_2561 literal(String text) {
/* 31 */     String value = (text == null) ? "" : text;
/* 32 */     if (value.startsWith("Meleclient: ")) value = value.substring("Meleclient: ".length());
/*    */     
/* 34 */     int separator = value.indexOf(": ");
/* 35 */     if (separator <= 0) return (class_2561)styleState(class_2561.method_43470(value), value); 
/* 36 */     String title = value.substring(0, separator);
/* 37 */     String body = value.substring(separator + 2);
/* 38 */     return (class_2561)class_2561.method_43470(title).method_27692(class_124.field_1054)
/* 39 */       .method_10852((class_2561)class_2561.method_43470("  ·  ").method_27692(class_124.field_1063))
/* 40 */       .method_10852((class_2561)styleState(class_2561.method_43470(body), body));
/*    */   }
/*    */   
/*    */   public static void featureToggle(class_310 mc, Feature feature) {
/* 44 */     if (feature == null)
/* 45 */       return;  post(feature.name, feature.enabled ? "ON" : "OFF", feature.enabled ? -9051227 : -34953);
/*    */   }
/*    */   
/*    */   public static void featureToggle(class_1657 player, Feature feature) {
/* 49 */     if (player == null || feature == null)
/* 50 */       return;  post(feature.name, feature.enabled ? "ON" : "OFF", feature.enabled ? -9051227 : -34953);
/*    */   }
/*    */   
/*    */   public static void shortNotice(String label, boolean success) {
/* 54 */     post(label, success ? "OK" : "FALHOU", success ? -9051227 : -34953);
/*    */   }
/*    */   
/*    */   private static void post(String label, String state, int color) {
/* 58 */     if (label == null || label.isBlank())
/* 59 */       return;  active = new Notice(label, state, color, System.currentTimeMillis() + 1900L);
/*    */   }
/*    */   
/*    */   private static void render(class_332 graphics) {
/* 63 */     Notice notice = active;
/* 64 */     if (notice == null)
/* 65 */       return;  if (System.currentTimeMillis() > notice.expiresAt()) {
/* 66 */       active = null;
/*    */       return;
/*    */     } 
/* 69 */     class_310 mc = class_310.method_1551();
/* 70 */     if (mc.field_1772 == null || mc.method_22683() == null)
/*    */       return; 
/* 72 */     String separator = "  ·  ";
/* 73 */     int totalWidth = 16 + mc.field_1772.method_1727(notice.label() + notice.label() + separator);
/* 74 */     int x = (mc.method_22683().method_4486() - totalWidth) / 2;
/* 75 */     int y = mc.method_22683().method_4502() - 62;
/* 76 */     MeleMenuScreen.drawMiniClown(graphics, x, y - 2);
/* 77 */     int textX = x + 16;
/* 78 */     graphics.method_25303(mc.field_1772, notice.label(), textX, y, -10166);
/* 79 */     textX += mc.field_1772.method_1727(notice.label());
/* 80 */     graphics.method_25303(mc.field_1772, separator, textX, y, -4608057);
/* 81 */     textX += mc.field_1772.method_1727(separator);
/* 82 */     graphics.method_25303(mc.field_1772, notice.state(), textX, y, notice.stateColor());
/*    */   }
/*    */   
/*    */   private static class_5250 styleState(class_5250 component, String text) {
/* 86 */     String lower = text.toLowerCase(Locale.ROOT);
/* 87 */     if (lower.contains("falha") || lower.contains("falhou") || lower.contains("erro") || lower
/* 88 */       .contains("desativado") || lower.contains("desligado")) {
/* 89 */       return component.method_27692(class_124.field_1061);
/*    */     }
/* 91 */     if (lower.equals("on") || lower.contains("ligado") || lower.contains("ativado") || lower
/* 92 */       .contains("concluíd") || lower.contains("restaurada")) {
/* 93 */       return component.method_27692(class_124.field_1060);
/*    */     }
/* 95 */     return component.method_27692(class_124.field_1054);
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\ClientNotice.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */