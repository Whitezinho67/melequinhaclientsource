/*     */ package com.meleclient;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_11909;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_640;
/*     */ 
/*     */ public final class GlowSettingsScreen extends class_437 {
/*     */   private static final int OVERLAY = 369098752;
/*     */   private static final int PANEL = -972224488;
/*     */   private static final int PANEL_ROW = 2031094039;
/*     */   private static final int ROW_HOVER = -1289086917;
/*     */   private static final int BORDER = -1202308504;
/*     */   private static final int PINK = -45158;
/*     */   private static final int CYAN = -11675152;
/*     */   private static final int YELLOW = -10166;
/*     */   private static final int GREEN = -9051227;
/*     */   private static final int WHITE = -1;
/*     */   private static final int GRAY = -3091752;
/*     */   private static final int ROW_H = 15;
/*     */   private final class_437 parent;
/*     */   private class_342 searchBox;
/*     */   private int panelX;
/*     */   private int panelY;
/*     */   private int panelW;
/*     */   private int panelH;
/*     */   private int scroll;
/*     */   
/*     */   public GlowSettingsScreen(class_437 parent) {
/*  39 */     super((class_2561)class_2561.method_43470("Meleclient | Glow players"));
/*  40 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  45 */     layout();
/*  46 */     this
/*  47 */       .searchBox = new class_342(this.field_22793, this.panelX + 8, this.panelY + 25, this.panelW - 16, 18, (class_2561)class_2561.method_43470("Buscar"));
/*  48 */     this.searchBox.method_47404((class_2561)class_2561.method_43470("Buscar jogador online..."));
/*  49 */     this.searchBox.method_1880(32);
/*  50 */     this.searchBox.method_1858(true);
/*  51 */     this.searchBox.method_1868(-1);
/*  52 */     method_37063((class_364)this.searchBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  57 */     return false;
/*     */   }
/*     */   
/*     */   private void layout() {
/*  61 */     this.panelW = Math.min(270, Math.max(1, this.field_22789 - 16));
/*  62 */     this.panelH = Math.min(420, Math.max(1, this.field_22790 - 16));
/*  63 */     this.panelX = 8;
/*  64 */     this.panelY = 8;
/*     */   }
/*     */   
/*  67 */   private int listTop() { return this.panelY + 60; }
/*  68 */   private int listBottom() { return this.panelY + this.panelH - 19; }
/*  69 */   private int visibleRows() { return Math.max(1, (listBottom() - listTop()) / 15); }
/*  70 */   private int clearButtonX() { return this.panelX + this.panelW - 93; } private int clearButtonY() {
/*  71 */     return this.panelY + 44;
/*     */   }
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  74 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  78 */     g.method_25294(x, y, x + w, y + 1, color);
/*  79 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  80 */     g.method_25294(x, y, x + 1, y + h, color);
/*  81 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  85 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  86 */     int end = text.length();
/*  87 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  88 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */   
/*     */   private List<OnlinePlayer> filteredPlayers() {
/*  92 */     class_310 mc = class_310.method_1551();
/*  93 */     if (mc.method_1562() == null) return List.of(); 
/*  94 */     String query = (this.searchBox == null) ? "" : this.searchBox.method_1882().trim().toLowerCase(Locale.ROOT);
/*  95 */     List<OnlinePlayer> players = new ArrayList<>();
/*  96 */     for (class_640 info : mc.method_1562().method_2880()) {
/*  97 */       GameProfile profile = info.method_2966();
/*  98 */       String name = profile.name();
/*  99 */       if (profile.id() == null || name == null || (
/* 100 */         !query.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(query)))
/* 101 */         continue;  players.add(new OnlinePlayer(profile.id(), name));
/*     */     } 
/* 103 */     players.sort(Comparator.<OnlinePlayer, Comparable>comparing(player -> Boolean.valueOf(!PlayerGlow.isSelected(player.uuid())))
/* 104 */         .thenComparing(OnlinePlayer::name, String.CASE_INSENSITIVE_ORDER));
/* 105 */     return players;
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 110 */     layout();
/* 111 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/* 112 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/* 113 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 22, 
/* 114 */         VisualTheme.headerBackground());
/* 115 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/* 116 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/* 117 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 6);
/* 118 */     g.method_25303(this.field_22793, "GLOW  /  JOGADORES", this.panelX + 25, this.panelY + 8, VisualTheme.accent());
/* 119 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 15, this.panelY + 7, VisualTheme.accent());
/* 120 */     g.method_25303(this.field_22793, "BUSCAR", this.panelX + 8, this.panelY + 18, VisualTheme.accent());
/*     */     
/* 122 */     List<OnlinePlayer> players = filteredPlayers();
/* 123 */     boolean clearHover = inside(mouseX, mouseY, clearButtonX(), clearButtonY(), 85, 12);
/* 124 */     g.method_25303(this.field_22793, "Marcados: " + PlayerGlow.selectedCount(), this.panelX + 8, this.panelY + 46, -9051227);
/* 125 */     g.method_25294(clearButtonX(), clearButtonY(), clearButtonX() + 85, clearButtonY() + 12, 
/* 126 */         clearHover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 127 */     frame(g, clearButtonX(), clearButtonY(), 85, 12, VisualTheme.borderColor());
/* 128 */     g.method_25303(this.field_22793, "LIMPAR TODOS", clearButtonX() + 5, clearButtonY() + 2, 
/* 129 */         VisualTheme.accent());
/* 130 */     int maxScroll = Math.max(0, players.size() - visibleRows());
/* 131 */     this.scroll = Math.max(0, Math.min(this.scroll, maxScroll));
/* 132 */     int end = Math.min(players.size(), this.scroll + visibleRows());
/* 133 */     if (players.isEmpty()) {
/* 134 */       g.method_25303(this.field_22793, (class_310.method_1551().method_1562() == null) ? 
/* 135 */           "Entre em um servidor primeiro." : 
/* 136 */           "Nenhum jogador encontrado.", this.panelX + 10, listTop() + 4, -3091752);
/*     */     } else {
/* 138 */       for (int i = this.scroll; i < end; i++) {
/* 139 */         OnlinePlayer player = players.get(i);
/* 140 */         int y = listTop() + (i - this.scroll) * 15;
/* 141 */         boolean selected = PlayerGlow.isSelected(player.uuid());
/* 142 */         boolean hover = inside(mouseX, mouseY, this.panelX + 5, y, this.panelW - 10, 14);
/* 143 */         g.method_25294(this.panelX + 5, y, this.panelX + this.panelW - 5, y + 15 - 1, 
/* 144 */             hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 145 */         g.method_25294(this.panelX + 9, y + 3, this.panelX + 18, y + 12, 
/* 146 */             selected ? VisualTheme.accent() : VisualTheme.panelBackground());
/* 147 */         frame(g, this.panelX + 9, y + 3, 9, 9, 
/* 148 */             selected ? VisualTheme.accent() : VisualTheme.borderColor());
/* 149 */         if (selected) g.method_25294(this.panelX + 12, y + 6, this.panelX + 16, y + 10, VisualTheme.accent()); 
/* 150 */         g.method_25303(this.field_22793, fit(player.name(), this.panelW - 44), this.panelX + 24, y + 4, 
/* 151 */             selected ? -1 : -3091752);
/*     */       } 
/*     */     } 
/*     */     
/* 155 */     int footerY = this.panelY + this.panelH - 14;
/* 156 */     g.method_25303(this.field_22793, "Clique nos nomes para marcar  •  ESC volta", this.panelX + 8, footerY + 3, -3091752);
/*     */     
/* 158 */     super.method_25394(g, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 163 */     layout();
/* 164 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 165 */     if (event.method_74245() == 0) {
/* 166 */       if (inside(mx, my, this.panelX + this.panelW - 20, this.panelY + 3, 16, 17)) {
/* 167 */         class_310.method_1551().method_1507(this.parent);
/* 168 */         return true;
/*     */       } 
/* 170 */       if (inside(mx, my, clearButtonX(), clearButtonY(), 85, 12)) {
/* 171 */         PlayerGlow.clearSelected();
/* 172 */         this.scroll = 0;
/* 173 */         return true;
/*     */       } 
/* 175 */       List<OnlinePlayer> players = filteredPlayers();
/* 176 */       int end = Math.min(players.size(), this.scroll + visibleRows());
/* 177 */       for (int i = this.scroll; i < end; i++) {
/* 178 */         int y = listTop() + (i - this.scroll) * 15;
/* 179 */         if (inside(mx, my, this.panelX + 5, y, this.panelW - 10, 14)) {
/* 180 */           PlayerGlow.toggleSelected(((OnlinePlayer)players.get(i)).uuid());
/* 181 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 185 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 190 */     layout();
/* 191 */     if (inside(mouseX, mouseY, this.panelX + 5, listTop(), this.panelW - 10, 
/* 192 */         Math.max(1, listBottom() - listTop()))) {
/* 193 */       this.scroll = Math.max(0, Math.min(Math.max(0, filteredPlayers().size() - visibleRows()), this.scroll - 
/* 194 */             (int)Math.signum(scrollY)));
/* 195 */       return true;
/*     */     } 
/* 197 */     return super.method_25401(mouseX, mouseY, scrollX, scrollY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 202 */     if (event.comp_4795() == 256 || event.comp_4795() == 261) {
/* 203 */       class_310.method_1551().method_1507(this.parent);
/* 204 */       return true;
/*     */     } 
/* 206 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 211 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */   private static final class OnlinePlayer extends Record { private final UUID uuid; private final String name;
/* 214 */     private OnlinePlayer(UUID uuid, String name) { this.uuid = uuid; this.name = name; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/GlowSettingsScreen$OnlinePlayer;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #214	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 214 */       //   0	7	0	this	Lcom/meleclient/GlowSettingsScreen$OnlinePlayer; } public UUID uuid() { return this.uuid; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/GlowSettingsScreen$OnlinePlayer;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #214	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/GlowSettingsScreen$OnlinePlayer; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/GlowSettingsScreen$OnlinePlayer;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #214	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/GlowSettingsScreen$OnlinePlayer;
/* 214 */       //   0	8	1	o	Ljava/lang/Object; } public String name() { return this.name; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\GlowSettingsScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */