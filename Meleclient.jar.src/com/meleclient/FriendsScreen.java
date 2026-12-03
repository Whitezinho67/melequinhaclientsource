/*     */ package com.meleclient;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_11909;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_640;
/*     */ import net.minecraft.class_9296;
/*     */ import net.minecraft.class_9334;
/*     */ 
/*     */ public final class FriendsScreen
/*     */   extends class_437 {
/*     */   private static final int OVERLAY = 369098752;
/*     */   private static final int WHITE = -1;
/*     */   private static final int GRAY = -3091752;
/*     */   private static final int GREEN = -9051227;
/*     */   private static final int ROW_H = 24;
/*     */   private final class_437 parent;
/*  32 */   private final Map<String, class_1799> headCache = new HashMap<>();
/*  33 */   private Map<String, GameProfile> onlineProfiles = Map.of();
/*     */   private long nextOnlineRefresh;
/*     */   private class_342 nameBox;
/*     */   private int panelX;
/*  37 */   private String message = ""; private int panelY; private int panelW; private int panelH; private int scroll;
/*     */   private long messageUntil;
/*     */   
/*     */   public FriendsScreen(class_437 parent) {
/*  41 */     super((class_2561)class_2561.method_43470("Meleclient | Friends"));
/*  42 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  47 */     layout();
/*  48 */     int addButtonW = 64;
/*  49 */     this
/*  50 */       .nameBox = new class_342(this.field_22793, this.panelX + 8, this.panelY + 30, this.panelW - addButtonW - 24, 18, (class_2561)class_2561.method_43470("Nome do jogador"));
/*  51 */     this.nameBox.method_47404((class_2561)class_2561.method_43470("Nome do jogador"));
/*  52 */     this.nameBox.method_1880(16);
/*  53 */     this.nameBox.method_1858(true);
/*  54 */     this.nameBox.method_1868(-1);
/*  55 */     method_37063((class_364)this.nameBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  60 */     return false;
/*     */   }
/*     */   
/*     */   private void layout() {
/*  64 */     this.panelW = Math.min(330, Math.max(1, this.field_22789 - 16));
/*  65 */     this.panelH = Math.min(420, Math.max(1, this.field_22790 - 16));
/*  66 */     this.panelX = (this.field_22789 - this.panelW) / 2;
/*  67 */     this.panelY = (this.field_22790 - this.panelH) / 2;
/*     */   }
/*     */   
/*  70 */   private int addButtonX() { return this.panelX + this.panelW - 72; }
/*  71 */   private int addButtonY() { return this.panelY + 30; }
/*  72 */   private int listTop() { return this.panelY + 56; }
/*  73 */   private int listBottom() { return this.panelY + this.panelH - 20; } private int visibleRows() {
/*  74 */     return Math.max(1, (listBottom() - listTop()) / 24);
/*     */   }
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  77 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  81 */     g.method_25294(x, y, x + w, y + 1, color);
/*  82 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  83 */     g.method_25294(x, y, x + 1, y + h, color);
/*  84 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  88 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  89 */     int end = text.length();
/*  90 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  91 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */   
/*     */   private List<String> filteredFriends() {
/*  95 */     List<String> names = new ArrayList<>(FriendRegistry.names());
/*  96 */     names.sort(String.CASE_INSENSITIVE_ORDER);
/*  97 */     return names;
/*     */   }
/*     */   
/*     */   private void refreshOnlineProfiles() {
/* 101 */     long now = System.currentTimeMillis();
/* 102 */     if (now < this.nextOnlineRefresh)
/* 103 */       return;  class_310 mc = class_310.method_1551();
/* 104 */     Map<String, GameProfile> refreshed = new HashMap<>();
/* 105 */     if (mc.method_1562() != null) {
/* 106 */       for (class_640 info : mc.method_1562().method_2880()) {
/* 107 */         GameProfile profile = info.method_2966();
/* 108 */         if (profile.name() != null) {
/* 109 */           refreshed.put(profile.name().toLowerCase(Locale.ROOT), profile);
/*     */         }
/*     */       } 
/*     */     }
/* 113 */     this.onlineProfiles = Map.copyOf(refreshed);
/* 114 */     this.nextOnlineRefresh = now + 1000L;
/*     */   }
/*     */   
/*     */   private boolean isOnline(String name) {
/* 118 */     return this.onlineProfiles.containsKey(name.toLowerCase(Locale.ROOT));
/*     */   }
/*     */   
/*     */   private GameProfile onlineProfile(String name) {
/* 122 */     return this.onlineProfiles.get(name.toLowerCase(Locale.ROOT));
/*     */   }
/*     */   
/*     */   private class_1799 headFor(String name) {
/* 126 */     String key = name.toLowerCase(Locale.ROOT);
/* 127 */     GameProfile online = onlineProfile(name);
/* 128 */     String cacheKey = (online == null) ? key : (key + ":" + key);
/* 129 */     return this.headCache.computeIfAbsent(cacheKey, ignored -> {
/*     */           class_1799 head = new class_1799((class_1935)class_1802.field_8575);
/*     */           class_9296 profile = (online == null) ? class_9296.method_74889(name) : class_9296.method_73307(online);
/*     */           head.method_57379(class_9334.field_49617, profile);
/*     */           return head;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addFriend() {
/* 140 */     String name = (this.nameBox == null) ? "" : this.nameBox.method_1882().trim();
/* 141 */     if (FriendRegistry.add(name)) {
/* 142 */       this.nameBox.method_1852("");
/* 143 */       this.message = "Amigo adicionado";
/* 144 */       this.messageUntil = System.currentTimeMillis() + 2200L;
/* 145 */       this.scroll = 0;
/*     */     } else {
/* 147 */       this.message = "Nome inválido ou já cadastrado";
/* 148 */       this.messageUntil = System.currentTimeMillis() + 2500L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 154 */     layout();
/* 155 */     refreshOnlineProfiles();
/* 156 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/* 157 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/* 158 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 22, 
/* 159 */         VisualTheme.headerBackground());
/* 160 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/* 161 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/* 162 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 6);
/* 163 */     g.method_25303(this.field_22793, "👥 FRIENDS", this.panelX + 25, this.panelY + 8, VisualTheme.accent());
/* 164 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 15, this.panelY + 7, VisualTheme.accent());
/* 165 */     g.method_25303(this.field_22793, "ADICIONAR", this.panelX + 8, this.panelY + 20, VisualTheme.accent());
/*     */     
/* 167 */     boolean addHover = inside(mouseX, mouseY, addButtonX(), addButtonY(), 64, 18);
/* 168 */     g.method_25294(addButtonX(), addButtonY(), addButtonX() + 64, addButtonY() + 18, 
/* 169 */         addHover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 170 */     frame(g, addButtonX(), addButtonY(), 64, 18, VisualTheme.borderColor());
/* 171 */     g.method_25300(this.field_22793, "ADICIONAR", addButtonX() + 32, addButtonY() + 5, 
/* 172 */         VisualTheme.accent());
/*     */     
/* 174 */     List<String> friends = filteredFriends();
/* 175 */     int maxScroll = Math.max(0, friends.size() - visibleRows());
/* 176 */     this.scroll = Math.max(0, Math.min(this.scroll, maxScroll));
/* 177 */     int end = Math.min(friends.size(), this.scroll + visibleRows());
/* 178 */     if (friends.isEmpty()) {
/* 179 */       String empty = "Nenhum amigo cadastrado.";
/* 180 */       g.method_25303(this.field_22793, empty, this.panelX + 10, listTop() + 6, -3091752);
/*     */     } else {
/* 182 */       for (int i = this.scroll; i < end; i++) {
/* 183 */         String name = friends.get(i);
/* 184 */         int y = listTop() + (i - this.scroll) * 24;
/* 185 */         boolean online = isOnline(name);
/* 186 */         boolean hover = inside(mouseX, mouseY, this.panelX + 5, y, this.panelW - 10, 23);
/* 187 */         g.method_25294(this.panelX + 5, y, this.panelX + this.panelW - 5, y + 24 - 1, 
/* 188 */             hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 189 */         g.method_51445(headFor(name), this.panelX + 8, y + 3);
/*     */         
/* 191 */         int removeW = 24;
/* 192 */         int removeX = this.panelX + this.panelW - removeW - 8;
/* 193 */         boolean removeHover = inside(mouseX, mouseY, removeX, y + 3, removeW, 17);
/* 194 */         g.method_25294(removeX, y + 3, removeX + removeW, y + 24 - 4, 
/* 195 */             removeHover ? VisualTheme.hoverBackground() : 0);
/* 196 */         g.method_25300(this.field_22793, "×", removeX + removeW / 2, y + 5, 
/* 197 */             removeHover ? -30057 : VisualTheme.accent());
/*     */         
/* 199 */         String state = online ? "ONLINE" : "OFFLINE";
/* 200 */         int stateColor = online ? -9051227 : -6515288;
/* 201 */         int stateX = removeX - 8 - this.field_22793.method_1727(state);
/* 202 */         int nameMaxWidth = Math.max(1, stateX - this.panelX + 31 - 8);
/* 203 */         g.method_25303(this.field_22793, fit(name, nameMaxWidth), this.panelX + 31, y + 7, -1);
/* 204 */         g.method_25303(this.field_22793, state, stateX, y + 7, stateColor);
/*     */       } 
/*     */     } 
/*     */     
/* 208 */     if (!this.message.isEmpty() && System.currentTimeMillis() < this.messageUntil) {
/* 209 */       g.method_25303(this.field_22793, fit(this.message, this.panelW - 18), this.panelX + 8, this.panelY + this.panelH - 15, 
/* 210 */           this.message.startsWith("Amigo") ? -9051227 : -24152);
/*     */     } else {
/* 212 */       g.method_25303(this.field_22793, "Lista local · clique no × para remover · ESC volta", this.panelX + 8, this.panelY + this.panelH - 15, -3091752);
/*     */     } 
/*     */     
/* 215 */     super.method_25394(g, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 220 */     layout();
/* 221 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 222 */     if (event.method_74245() == 0) {
/* 223 */       if (inside(mx, my, this.panelX + this.panelW - 20, this.panelY + 3, 16, 17)) {
/* 224 */         class_310.method_1551().method_1507(this.parent);
/* 225 */         return true;
/*     */       } 
/* 227 */       if (inside(mx, my, addButtonX(), addButtonY(), 64, 18)) {
/* 228 */         addFriend();
/* 229 */         return true;
/*     */       } 
/* 231 */       List<String> friends = filteredFriends();
/* 232 */       int end = Math.min(friends.size(), this.scroll + visibleRows());
/* 233 */       for (int i = this.scroll; i < end; i++) {
/* 234 */         int y = listTop() + (i - this.scroll) * 24;
/* 235 */         int removeX = this.panelX + this.panelW - 32;
/* 236 */         if (inside(mx, my, removeX, y + 3, 24, 17)) {
/* 237 */           FriendRegistry.remove(friends.get(i));
/* 238 */           this.headCache.remove(((String)friends.get(i)).toLowerCase(Locale.ROOT));
/* 239 */           this.scroll = Math.min(this.scroll, Math.max(0, FriendRegistry.size() - visibleRows()));
/* 240 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 244 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 249 */     layout();
/* 250 */     if (inside(mouseX, mouseY, this.panelX + 5, listTop(), this.panelW - 10, 
/* 251 */         Math.max(1, listBottom() - listTop()))) {
/* 252 */       this.scroll = Math.max(0, Math.min(Math.max(0, filteredFriends().size() - visibleRows()), this.scroll - 
/* 253 */             (int)Math.signum(scrollY) * 2));
/* 254 */       return true;
/*     */     } 
/* 256 */     return super.method_25401(mouseX, mouseY, scrollX, scrollY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 261 */     if (event.comp_4795() == 256) {
/* 262 */       class_310.method_1551().method_1507(this.parent);
/* 263 */       return true;
/*     */     } 
/* 265 */     if (event.comp_4795() == 257 && this.nameBox != null && this.nameBox.method_25370()) {
/* 266 */       addFriend();
/* 267 */       return true;
/*     */     } 
/* 269 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 274 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\FriendsScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */