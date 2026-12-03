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
/*     */ public final class SpectateScreen extends class_437 {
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
/*     */   private static final int ROW_H = 16;
/*     */   private final class_437 parent;
/*     */   private class_342 searchBox;
/*     */   private int panelX;
/*     */   private int panelY;
/*     */   private int panelW;
/*     */   private int panelH;
/*     */   private int scroll;
/*     */   
/*     */   public SpectateScreen(class_437 parent) {
/*  39 */     super((class_2561)class_2561.method_43470("Meleclient | Spectate"));
/*  40 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  45 */     layout();
/*  46 */     this
/*  47 */       .searchBox = new class_342(this.field_22793, this.panelX + 8, this.panelY + 27, this.panelW - 16, 18, (class_2561)class_2561.method_43470("Buscar"));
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
/*  61 */     this.panelW = Math.min(286, Math.max(1, this.field_22789 - 16));
/*  62 */     this.panelH = Math.min(420, Math.max(1, this.field_22790 - 16));
/*  63 */     this.panelX = 8;
/*  64 */     this.panelY = 8;
/*     */   }
/*     */   
/*  67 */   private int listTop() { return this.panelY + 59; }
/*  68 */   private int listBottom() { return this.panelY + this.panelH - 19; } private int visibleRows() {
/*  69 */     return Math.max(1, (listBottom() - listTop()) / 16);
/*     */   }
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  72 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  76 */     g.method_25294(x, y, x + w, y + 1, color);
/*  77 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  78 */     g.method_25294(x, y, x + 1, y + h, color);
/*  79 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  83 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  84 */     int end = text.length();
/*  85 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  86 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */   
/*     */   private List<OnlinePlayer> filteredPlayers() {
/*  90 */     class_310 mc = class_310.method_1551();
/*  91 */     if (mc.method_1562() == null) return List.of(); 
/*  92 */     String query = (this.searchBox == null) ? "" : this.searchBox.method_1882().trim().toLowerCase(Locale.ROOT);
/*  93 */     List<OnlinePlayer> players = new ArrayList<>();
/*  94 */     for (class_640 info : mc.method_1562().method_2880()) {
/*  95 */       GameProfile profile = info.method_2966();
/*  96 */       String name = profile.name();
/*  97 */       if (profile.id() == null || name == null || (mc.field_1724 != null && profile
/*  98 */         .id().equals(mc.field_1724.method_5667())) || (
/*  99 */         !query.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(query)))
/* 100 */         continue;  players.add(new OnlinePlayer(profile.id(), name));
/*     */     } 
/* 102 */     players.sort(Comparator.comparing(OnlinePlayer::name, String.CASE_INSENSITIVE_ORDER));
/* 103 */     return players;
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 108 */     layout();
/* 109 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/* 110 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/* 111 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 22, 
/* 112 */         VisualTheme.headerBackground());
/* 113 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/* 114 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/* 115 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 6);
/* 116 */     g.method_25303(this.field_22793, "SPECTATE  /  JOGADORES", this.panelX + 25, this.panelY + 8, VisualTheme.accent());
/* 117 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 15, this.panelY + 7, VisualTheme.accent());
/* 118 */     g.method_25303(this.field_22793, "BUSCAR", this.panelX + 8, this.panelY + 19, VisualTheme.accent());
/* 119 */     g.method_25303(this.field_22793, "Câmera local; movimento e ataque ficam bloqueados.", this.panelX + 8, this.panelY + 48, -3091752);
/*     */ 
/*     */     
/* 122 */     List<OnlinePlayer> players = filteredPlayers();
/* 123 */     int maxScroll = Math.max(0, players.size() - visibleRows());
/* 124 */     this.scroll = Math.max(0, Math.min(this.scroll, maxScroll));
/* 125 */     int end = Math.min(players.size(), this.scroll + visibleRows());
/* 126 */     if (players.isEmpty()) {
/* 127 */       g.method_25303(this.field_22793, (class_310.method_1551().method_1562() == null) ? 
/* 128 */           "Entre em um servidor primeiro." : 
/* 129 */           "Nenhum jogador encontrado.", this.panelX + 10, listTop() + 4, -3091752);
/*     */     } else {
/* 131 */       for (int i = this.scroll; i < end; i++) {
/* 132 */         OnlinePlayer player = players.get(i);
/* 133 */         int y = listTop() + (i - this.scroll) * 16;
/* 134 */         boolean loaded = Spectate.isLoaded(player.uuid());
/* 135 */         boolean hover = inside(mouseX, mouseY, this.panelX + 5, y, this.panelW - 10, 15);
/* 136 */         g.method_25294(this.panelX + 5, y, this.panelX + this.panelW - 5, y + 16 - 1, 
/* 137 */             hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 138 */         g.method_25294(this.panelX + 9, y + 4, this.panelX + 17, y + 12, 
/* 139 */             loaded ? -9051227 : VisualTheme.borderColor());
/* 140 */         frame(g, this.panelX + 9, y + 4, 8, 8, 
/* 141 */             loaded ? -9051227 : VisualTheme.borderColor());
/* 142 */         g.method_25303(this.field_22793, fit(player.name(), this.panelW - 104), this.panelX + 23, y + 4, 
/* 143 */             loaded ? -1 : -3091752);
/* 144 */         String status = loaded ? "VISÍVEL" : "LONGE";
/* 145 */         g.method_25303(this.field_22793, status, this.panelX + this.panelW - 8 - this.field_22793.method_1727(status), y + 4, 
/* 146 */             loaded ? -9051227 : -3091752);
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     int footerY = this.panelY + this.panelH - 14;
/* 151 */     g.method_25303(this.field_22793, "Só jogadores carregados podem ser acompanhados  •  ESC volta", this.panelX + 8, footerY + 3, -3091752);
/*     */     
/* 153 */     super.method_25394(g, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 158 */     layout();
/* 159 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 160 */     if (event.method_74245() == 0) {
/* 161 */       if (inside(mx, my, this.panelX + this.panelW - 20, this.panelY + 3, 16, 17)) {
/* 162 */         class_310.method_1551().method_1507(this.parent);
/* 163 */         return true;
/*     */       } 
/* 165 */       List<OnlinePlayer> players = filteredPlayers();
/* 166 */       int end = Math.min(players.size(), this.scroll + visibleRows());
/* 167 */       for (int i = this.scroll; i < end; i++) {
/* 168 */         int y = listTop() + (i - this.scroll) * 16;
/* 169 */         if (inside(mx, my, this.panelX + 5, y, this.panelW - 10, 15)) {
/* 170 */           OnlinePlayer target = players.get(i);
/* 171 */           if (Spectate.start(class_310.method_1551(), target.uuid(), target.name())) {
/* 172 */             class_310.method_1551().method_1507(null);
/*     */           }
/* 174 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 178 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 183 */     layout();
/* 184 */     if (inside(mouseX, mouseY, this.panelX + 5, listTop(), this.panelW - 10, 
/* 185 */         Math.max(1, listBottom() - listTop()))) {
/* 186 */       this.scroll = Math.max(0, Math.min(Math.max(0, filteredPlayers().size() - visibleRows()), this.scroll - 
/* 187 */             (int)Math.signum(scrollY)));
/* 188 */       return true;
/*     */     } 
/* 190 */     return super.method_25401(mouseX, mouseY, scrollX, scrollY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 195 */     if (event.comp_4795() == 256 || event.comp_4795() == 261) {
/* 196 */       class_310.method_1551().method_1507(this.parent);
/* 197 */       return true;
/*     */     } 
/* 199 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 204 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */   private static final class OnlinePlayer extends Record { private final UUID uuid; private final String name;
/* 207 */     private OnlinePlayer(UUID uuid, String name) { this.uuid = uuid; this.name = name; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/SpectateScreen$OnlinePlayer;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #207	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 207 */       //   0	7	0	this	Lcom/meleclient/SpectateScreen$OnlinePlayer; } public UUID uuid() { return this.uuid; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/SpectateScreen$OnlinePlayer;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #207	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/SpectateScreen$OnlinePlayer; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/SpectateScreen$OnlinePlayer;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #207	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/SpectateScreen$OnlinePlayer;
/* 207 */       //   0	8	1	o	Ljava/lang/Object; } public String name() { return this.name; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\SpectateScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */