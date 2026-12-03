/*     */ package com.meleclient;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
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
/*     */ public final class TpPlayerScreen
/*     */   extends class_437
/*     */ {
/*     */   private static final int OVERLAY = 369098752;
/*     */   private static final int PANEL = -972224488;
/*     */   private static final int ROW_BG = 2031094039;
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
/*     */   private UUID selectedId;
/*  37 */   private String selectedName = ""; private int panelX; private int panelY; private int panelW; private int panelH;
/*     */   private int scroll;
/*     */   
/*     */   public TpPlayerScreen(class_437 parent) {
/*  41 */     super((class_2561)class_2561.method_43470("Meleclient | Tp Player"));
/*  42 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  47 */     layout();
/*  48 */     this
/*  49 */       .searchBox = new class_342(this.field_22793, this.panelX + 8, this.panelY + 29, this.panelW - 16, 18, (class_2561)class_2561.method_43470("Buscar"));
/*  50 */     this.searchBox.method_47404((class_2561)class_2561.method_43470("Buscar jogador online..."));
/*  51 */     this.searchBox.method_1880(32);
/*  52 */     this.searchBox.method_1858(true);
/*  53 */     this.searchBox.method_1868(-1);
/*  54 */     method_37063((class_364)this.searchBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  59 */     return false;
/*     */   }
/*     */   
/*     */   private void layout() {
/*  63 */     this.panelW = Math.min(310, Math.max(1, this.field_22789 - 16));
/*  64 */     this.panelH = Math.min(420, Math.max(1, this.field_22790 - 16));
/*  65 */     this.panelX = Math.max(8, (this.field_22789 - this.panelW) / 2);
/*  66 */     this.panelY = Math.max(8, (this.field_22790 - this.panelH) / 2);
/*     */   }
/*     */   
/*  69 */   private int listTop() { return this.panelY + 70; }
/*  70 */   private int actionY() { return this.panelY + this.panelH - 24; }
/*  71 */   private int listBottom() { return actionY() - 18; } private int visibleRows() {
/*  72 */     return Math.max(1, (listBottom() - listTop()) / 16);
/*     */   }
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  75 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  79 */     g.method_25294(x, y, x + w, y + 1, color);
/*  80 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  81 */     g.method_25294(x, y, x + 1, y + h, color);
/*  82 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  86 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  87 */     int end = text.length();
/*  88 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  89 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */   
/*     */   private List<OnlinePlayer> filteredPlayers() {
/*  93 */     class_310 mc = class_310.method_1551();
/*  94 */     if (mc.method_1562() == null) return List.of(); 
/*  95 */     String query = (this.searchBox == null) ? "" : this.searchBox.method_1882().trim().toLowerCase(Locale.ROOT);
/*  96 */     List<OnlinePlayer> players = new ArrayList<>();
/*  97 */     for (class_640 info : mc.method_1562().method_2880()) {
/*  98 */       GameProfile profile = info.method_2966();
/*  99 */       String name = profile.name();
/* 100 */       if (profile.id() == null || name == null || (mc.field_1724 != null && profile
/* 101 */         .id().equals(mc.field_1724.method_5667())) || (
/* 102 */         !query.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(query)))
/* 103 */         continue;  players.add(new OnlinePlayer(profile.id(), name));
/*     */     } 
/* 105 */     players.sort(Comparator.comparing(OnlinePlayer::name, String.CASE_INSENSITIVE_ORDER));
/* 106 */     return players;
/*     */   }
/*     */   
/*     */   private static boolean isLoaded(UUID uuid) {
/* 110 */     return Spectate.isLoaded(uuid);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 115 */     layout();
/* 116 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/* 117 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/* 118 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 22, 
/* 119 */         VisualTheme.headerBackground());
/* 120 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/* 121 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/* 122 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 6);
/* 123 */     g.method_25303(this.field_22793, "TP PLAYER  /  JOGADORES", this.panelX + 25, this.panelY + 8, VisualTheme.accent());
/* 124 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 15, this.panelY + 7, VisualTheme.accent());
/* 125 */     g.method_25303(this.field_22793, "BUSCAR", this.panelX + 8, this.panelY + 19, VisualTheme.accent());
/* 126 */     g.method_25303(this.field_22793, fit("Até 512 blocos; requer entidade carregada; servidor pode negar.", this.panelW - 16), this.panelX + 8, this.panelY + 51, -3091752);
/*     */ 
/*     */     
/* 129 */     List<OnlinePlayer> players = filteredPlayers();
/* 130 */     int maxScroll = Math.max(0, players.size() - visibleRows());
/* 131 */     this.scroll = Math.max(0, Math.min(this.scroll, maxScroll));
/* 132 */     int end = Math.min(players.size(), this.scroll + visibleRows());
/* 133 */     if (players.isEmpty()) {
/* 134 */       g.method_25303(this.field_22793, (class_310.method_1551().method_1562() == null) ? 
/* 135 */           "Entre em um servidor primeiro." : "Nenhum jogador encontrado.", this.panelX + 10, 
/* 136 */           listTop() + 4, -3091752);
/*     */     } else {
/* 138 */       for (int i = this.scroll; i < end; i++) {
/* 139 */         OnlinePlayer player = players.get(i);
/* 140 */         int y = listTop() + (i - this.scroll) * 16;
/* 141 */         boolean loaded = isLoaded(player.uuid());
/* 142 */         boolean selected = player.uuid().equals(this.selectedId);
/* 143 */         boolean hover = inside(mouseX, mouseY, this.panelX + 5, y, this.panelW - 10, 15);
/*     */         
/* 145 */         int rowColor = selected ? VisualTheme.hoverBackground() : (hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 146 */         g.method_25294(this.panelX + 5, y, this.panelX + this.panelW - 5, y + 16 - 1, rowColor);
/* 147 */         if (selected) g.method_25294(this.panelX + 5, y, this.panelX + 7, y + 16 - 1, VisualTheme.accent()); 
/* 148 */         g.method_25294(this.panelX + 10, y + 4, this.panelX + 18, y + 12, 
/* 149 */             loaded ? -9051227 : VisualTheme.borderColor());
/* 150 */         frame(g, this.panelX + 10, y + 4, 8, 8, 
/* 151 */             loaded ? -9051227 : VisualTheme.borderColor());
/* 152 */         g.method_25303(this.field_22793, fit(player.name(), this.panelW - 112), this.panelX + 24, y + 4, 
/* 153 */             selected ? VisualTheme.accent() : (loaded ? -1 : -3091752));
/*     */         
/* 155 */         double distance = loaded ? TpPlayer.distanceToLoadedPlayer(class_310.method_1551(), player.uuid()) : -1.0D;
/* 156 */         String status = loaded ? ("" + Math.round(distance) + " blocos") : "NÃO CARREGADO";
/* 157 */         g.method_25303(this.field_22793, status, this.panelX + this.panelW - 9 - this.field_22793.method_1727(status), y + 4, 
/* 158 */             loaded ? -9051227 : -3091752);
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     boolean selectedLoaded = (this.selectedId != null && isLoaded(this.selectedId));
/*     */     
/* 164 */     double selectedDistance = selectedLoaded ? TpPlayer.distanceToLoadedPlayer(class_310.method_1551(), this.selectedId) : -1.0D;
/*     */ 
/*     */     
/* 167 */     String selectedText = (this.selectedId == null) ? "Selecionado: nenhum" : ("Selecionado: " + this.selectedName + (selectedLoaded ? (" · " + Math.round(selectedDistance) + " blocos") : " (não carregado)"));
/* 168 */     g.method_25303(this.field_22793, fit(selectedText, this.panelW - 16), this.panelX + 8, actionY() - 12, 
/* 169 */         (this.selectedId == null) ? -3091752 : VisualTheme.accent());
/* 170 */     boolean buttonHover = inside(mouseX, mouseY, this.panelX + 8, actionY(), this.panelW - 16, 17);
/* 171 */     g.method_25294(this.panelX + 8, actionY(), this.panelX + this.panelW - 8, actionY() + 17, 
/* 172 */         (this.selectedId == null) ? VisualTheme.rowBackground() : (
/* 173 */         buttonHover ? VisualTheme.hoverBackground() : VisualTheme.headerBackground()));
/* 174 */     frame(g, this.panelX + 8, actionY(), this.panelW - 16, 17, 
/* 175 */         (this.selectedId == null) ? VisualTheme.borderColor() : VisualTheme.accent());
/* 176 */     String buttonText = (this.selectedId == null) ? "SELECIONE UM JOGADOR" : ("TELEPORTAR ATÉ " + this.selectedName);
/* 177 */     buttonText = fit(buttonText, this.panelW - 28);
/* 178 */     g.method_25303(this.field_22793, buttonText, this.panelX + (this.panelW - this.field_22793
/* 179 */         .method_1727(buttonText)) / 2, actionY() + 5, 
/* 180 */         (this.selectedId == null) ? -3091752 : VisualTheme.accent());
/* 181 */     super.method_25394(g, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 186 */     layout();
/* 187 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 188 */     if (event.method_74245() == 0) {
/* 189 */       if (inside(mx, my, this.panelX + this.panelW - 20, this.panelY + 3, 16, 17)) {
/* 190 */         class_310.method_1551().method_1507(this.parent);
/* 191 */         return true;
/*     */       } 
/* 193 */       if (inside(mx, my, this.panelX + 8, actionY(), this.panelW - 16, 17)) {
/* 194 */         if (this.selectedId == null) return true; 
/* 195 */         if (TpPlayer.teleport(class_310.method_1551(), this.selectedId, this.selectedName)) {
/* 196 */           class_310.method_1551().method_1507(this.parent);
/*     */         }
/* 198 */         return true;
/*     */       } 
/* 200 */       List<OnlinePlayer> players = filteredPlayers();
/* 201 */       int end = Math.min(players.size(), this.scroll + visibleRows());
/* 202 */       for (int i = this.scroll; i < end; i++) {
/* 203 */         int y = listTop() + (i - this.scroll) * 16;
/* 204 */         if (inside(mx, my, this.panelX + 5, y, this.panelW - 10, 15)) {
/* 205 */           OnlinePlayer target = players.get(i);
/* 206 */           this.selectedId = target.uuid();
/* 207 */           this.selectedName = target.name();
/* 208 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 212 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 217 */     layout();
/* 218 */     if (inside(mouseX, mouseY, this.panelX + 5, listTop(), this.panelW - 10, 
/* 219 */         Math.max(1, listBottom() - listTop()))) {
/* 220 */       this.scroll = Math.max(0, Math.min(Math.max(0, filteredPlayers().size() - visibleRows()), this.scroll - 
/* 221 */             (int)Math.signum(scrollY)));
/* 222 */       return true;
/*     */     } 
/* 224 */     return super.method_25401(mouseX, mouseY, scrollX, scrollY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 229 */     if (event.comp_4795() == 256) {
/* 230 */       class_310.method_1551().method_1507(this.parent);
/* 231 */       return true;
/*     */     } 
/* 233 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 238 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */   private static final class OnlinePlayer extends Record { private final UUID uuid; private final String name;
/* 241 */     private OnlinePlayer(UUID uuid, String name) { this.uuid = uuid; this.name = name; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/TpPlayerScreen$OnlinePlayer;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #241	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 241 */       //   0	7	0	this	Lcom/meleclient/TpPlayerScreen$OnlinePlayer; } public UUID uuid() { return this.uuid; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/TpPlayerScreen$OnlinePlayer;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #241	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/TpPlayerScreen$OnlinePlayer; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/TpPlayerScreen$OnlinePlayer;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #241	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/TpPlayerScreen$OnlinePlayer;
/* 241 */       //   0	8	1	o	Ljava/lang/Object; } public String name() { return this.name; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\TpPlayerScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */