/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3675;
/*     */ import net.minecraft.class_437;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MeleMenuScreen
/*     */   extends class_437
/*     */ {
/*     */   private static final int PINK = -45158;
/*     */   private static final int PINK_SOFT = -23607;
/*     */   private static final int YELLOW = -10166;
/*     */   private static final int CYAN = -11675152;
/*     */   private static final int GREEN = -9051227;
/*     */   private static final int ORANGE = -23731;
/*     */   private static final int WHITE = -1;
/*     */   private static final int GRAY = -3091752;
/*     */   private static final int START_X = 8;
/*     */   private static final int START_Y = 8;
/*     */   private static final int MIN_COL_W = 104;
/*     */   private static final int GAP = 6;
/*     */   private static final int HEAD_H = 18;
/*     */   private static final int ROW_H = 12;
/*     */   private static final int OPACITY_PANEL_W = 142;
/*     */   private static final int OPACITY_PANEL_H = 32;
/*     */   private static final int MIN_POP_W = 138;
/*     */   private static final int POP_ROW_H = 17;
/*     */   private static final int R_STATE = 0;
/*     */   private static final int R_MODE = 1;
/*     */   private static final int R_SPEED = 2;
/*     */   private static final int R_FLY_SPEED_SLIDER = 13;
/*     */   private static final String DISABLE_ALL_TEXT = "Desativar tudo";
/*     */   private static final String FAVORITES_TEXT = "★ Favoritos";
/*     */   private static final String FRIENDS_BUTTON_TEXT = "👥 Friends";
/*     */   private static final int DISABLE_ALL_H = 15;
/*     */   private static final int R_KEY = 3;
/*     */   private static final int R_DESC = 4;
/*     */   private static final int R_HELP = 5;
/*     */   private static final int R_GLOW_COLOR = 6;
/*     */   private static final int R_GLOW_PLAYERS = 7;
/*     */   private static final int R_BOAT_SMOOTH = 8;
/*     */   private static final int R_SPECTATE_SELECT = 9;
/*     */   private static final int R_TP_PLAYER = 10;
/*     */   private static final int R_MLG_MENU = 11;
/*     */   private static final int R_FREECAM_TP = 14;
/*     */   private static final int R_ESP_BOX = 15;
/*     */   private static final int R_ESP_HEALTH = 16;
/*     */   private static final int R_BLOCKESP_SELECT = 26;
/*     */   private static final int R_FRIENDS_LIST = 27;
/*     */   private static final int R_AURA_RANGE = 28;
/*     */   private static final String BUILD_TAG = "MELECLIENT v124";
/*  66 */   private final List<String> categories = new ArrayList<>();
/*     */   
/*  68 */   private int colW = 104;
/*  69 */   private int popW = 138;
/*  70 */   private Feature settings = null; private int popX; private int popY;
/*     */   private boolean waitingKey = false;
/*     */   private boolean draggingFlySpeed = false;
/*     */   private boolean draggingOpacity;
/*     */   private boolean prevLeft = true;
/*     */   private boolean prevRight = true;
/*     */   private boolean prevMiddle = true;
/*     */   private boolean favoritesOpen;
/*     */   private boolean uiOptionsOpen;
/*     */   private int anchorX;
/*     */   private int anchorY;
/*  81 */   private final long openedAt = System.currentTimeMillis();
/*     */   
/*     */   public MeleMenuScreen() {
/*  84 */     super((class_2561)class_2561.method_43470("Meleclient"));
/*  85 */     for (Feature f : Features.ALL) {
/*  86 */       if (f != Features.FRIENDS && !f.category.equals("MLGs") && !this.categories.contains(f.category)) {
/*  87 */         this.categories.add(f.category);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  94 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  98 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private int colX(int index) {
/* 102 */     return 8 + index * (this.colW + 6);
/*     */   }
/*     */   
/*     */   private int contentY() {
/* 106 */     return 29;
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/* 110 */     g.method_25294(x, y, x + w, y + 1, color);
/* 111 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/* 112 */     g.method_25294(x, y, x + 1, y + h, color);
/* 113 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private static void glassFill(class_332 g, int x, int y, int w, int h, int color) {
/* 117 */     if (w < 5 || h < 5) { g.method_25294(x, y, x + w, y + h, color); return; }
/* 118 */      g.method_25294(x + 2, y, x + w - 2, y + h, color);
/* 119 */     g.method_25294(x + 1, y + 1, x + w - 1, y + h - 1, color);
/* 120 */     g.method_25294(x, y + 2, x + w, y + h - 2, color);
/*     */   }
/*     */   
/*     */   private static void glassFrame(class_332 g, int x, int y, int w, int h, int color) {
/* 124 */     g.method_25294(x + 2, y, x + w - 2, y + 1, color);
/* 125 */     g.method_25294(x + 1, y + 1, x + w - 1, y + 2, color);
/* 126 */     g.method_25294(x, y + 2, x + 1, y + h - 2, color);
/* 127 */     g.method_25294(x + w - 1, y + 2, x + w, y + h - 2, color);
/* 128 */     g.method_25294(x + 1, y + h - 2, x + w - 1, y + h - 1, color);
/* 129 */     g.method_25294(x + 2, y + h - 1, x + w - 2, y + h, color);
/*     */   }
/*     */ 
/*     */   
/*     */   private int computeColW() {
/* 134 */     int naturalWidth = 104;
/* 135 */     for (Feature f : Features.ALL) {
/* 136 */       int need = 6 + this.field_22793.method_1727(f.name) + 10 + this.field_22793.method_1727(keyText(f)) + 5;
/* 137 */       if (f.hasModes) need += 6 + this.field_22793.method_1727(modeTag(f)); 
/* 138 */       naturalWidth = Math.max(naturalWidth, need);
/*     */     } 
/* 140 */     int columns = Math.max(1, this.categories.size());
/* 141 */     int available = Math.max(1, this.field_22789 - 8 - 8 - 6 * (columns - 1));
/* 142 */     int responsiveWidth = Math.max(60, available / columns);
/* 143 */     return Math.min(Math.min(naturalWidth, 236), responsiveWidth);
/*     */   }
/*     */   private int menuPanelLeft() {
/* 146 */     return 4;
/*     */   }
/*     */   private int menuPanelRight() {
/* 149 */     return colX(Math.max(0, this.categories.size() - 1)) + this.colW + 4;
/*     */   }
/*     */   
/*     */   private int headerBrandEnd() {
/* 153 */     return menuPanelLeft() + 34 + this.field_22793.method_1727("MELECLIENT") + 10;
/*     */   }
/*     */   
/*     */   private int headerButtonsSpace() {
/* 157 */     return Math.max(56, menuPanelRight() - headerBrandEnd() - 10);
/*     */   }
/*     */   private int headerButtonsGap() {
/* 160 */     return (headerButtonsSpace() < 125) ? 3 : 6;
/*     */   }
/*     */   private boolean compactHeaderButtons() {
/* 163 */     return 
/*     */ 
/*     */       
/* 166 */       (this.field_22793.method_1727("Desativar tudo") + 12 + this.field_22793.method_1727("★ Favoritos") + 12 + this.field_22793.method_1727("👥 Friends") + 12 + headerButtonsGap() * 2 > headerButtonsSpace());
/*     */   }
/*     */   
/*     */   private int disableAllWidth() {
/* 170 */     int preferred = this.field_22793.method_1727("Desativar tudo") + 12;
/* 171 */     if (!compactHeaderButtons()) return preferred; 
/* 172 */     return Math.max(28, (headerButtonsSpace() - headerButtonsGap() * 2) / 3);
/*     */   }
/*     */   private int disableAllX() {
/* 175 */     return menuPanelRight() - 6 - disableAllWidth();
/*     */   }
/*     */   private int favoritesButtonWidth() {
/* 178 */     int preferred = this.field_22793.method_1727("★ Favoritos") + 12;
/* 179 */     if (!compactHeaderButtons()) return preferred; 
/* 180 */     return Math.max(28, (headerButtonsSpace() - headerButtonsGap() * 2) / 3);
/*     */   }
/*     */   
/*     */   private int favoritesButtonX() {
/* 184 */     return disableAllX() - headerButtonsGap() - favoritesButtonWidth();
/*     */   }
/*     */   
/*     */   private int friendsButtonWidth() {
/* 188 */     int preferred = this.field_22793.method_1727("👥 Friends") + 12;
/* 189 */     if (!compactHeaderButtons()) return preferred;
/*     */     
/* 191 */     int remainder = headerButtonsSpace() - headerButtonsGap() * 2 - disableAllWidth() - favoritesButtonWidth();
/* 192 */     return Math.max(28, remainder);
/*     */   }
/*     */   
/*     */   private int friendsButtonX() {
/* 196 */     return favoritesButtonX() - headerButtonsGap() - friendsButtonWidth();
/*     */   }
/*     */   
/* 199 */   private int uiButtonWidth() { return 34; }
/* 200 */   private int uiButtonX() { return this.field_22789 - uiButtonWidth() - 8; }
/* 201 */   private int uiButtonY() { return this.field_22790 - 20; }
/* 202 */   private int uiPanelWidth() { return 150; }
/* 203 */   private int uiPanelHeight() { return 58; }
/* 204 */   private int uiPanelX() { return Math.max(6, this.field_22789 - uiPanelWidth() - 8); }
/* 205 */   private int uiPanelY() { return Math.max(6, uiButtonY() - uiPanelHeight() - 5); }
/* 206 */   private int opacityPanelWidth() { return Math.min(142, Math.max(70, this.field_22789 - 60)); }
/* 207 */   private int opacityPanelX() { return 8; }
/* 208 */   private int opacityPanelY() { return Math.max(6, this.field_22790 - 32 - 6); }
/* 209 */   private int opacityTrackX() { return opacityPanelX() + 8; }
/* 210 */   private int opacityTrackWidth() { return Math.max(1, opacityPanelWidth() - 16); } private int opacityTrackY() {
/* 211 */     return opacityPanelY() + 22;
/*     */   }
/*     */   private float revealProgress(int categoryIndex) {
/* 214 */     if (!VisualTheme.animationsEnabled()) return 1.0F; 
/* 215 */     long elapsed = System.currentTimeMillis() - this.openedAt - categoryIndex * 30L;
/* 216 */     return easeOut(elapsed, 88L);
/*     */   }
/*     */   
/*     */   private static float easeOut(long elapsed, long duration) {
/* 220 */     float t = Math.max(0.0F, Math.min(1.0F, (float)elapsed / (float)duration));
/* 221 */     return 1.0F - (1.0F - t) * (1.0F - t) * (1.0F - t);
/*     */   }
/*     */   
/*     */   private int favoritesPanelWidth() {
/* 225 */     return Math.min(Math.max(104, this.colW), Math.max(104, this.field_22789 / 3));
/*     */   }
/*     */   
/*     */   private int favoritesCount() {
/* 229 */     int count = 0;
/* 230 */     for (Feature f : Features.ALL) { if (f.favorite) count++;  }
/* 231 */      return count;
/*     */   }
/*     */   
/*     */   private List<Feature> favoriteFeatures() {
/* 235 */     List<Feature> favorites = new ArrayList<>();
/* 236 */     for (Feature f : Features.ALL) { if (f.favorite) favorites.add(f);  }
/* 237 */      return favorites;
/*     */   }
/*     */   
/*     */   private void positionPopup() {
/* 241 */     int total = 18 + 17 * (popRowKinds()).length;
/* 242 */     int maxWidth = Math.max(1, this.field_22789 - 16);
/* 243 */     this.popW = Math.min(computePopW(), maxWidth);
/* 244 */     int rightX = this.anchorX + this.colW + 4;
/* 245 */     int maxX = Math.max(8, this.field_22789 - this.popW - 8);
/* 246 */     this.popX = Math.max(8, Math.min(rightX, maxX));
/* 247 */     int maxY = Math.max(8, this.field_22790 - total - 8);
/* 248 */     this.popY = Math.max(8, Math.min(this.anchorY, maxY));
/*     */   }
/*     */   
/*     */   private String fitPopupText(String text, int maxWidth) {
/* 252 */     int limit = Math.max(1, maxWidth);
/* 253 */     if (this.field_22793.method_1727(text) <= limit) return text; 
/* 254 */     String ellipsis = "…";
/* 255 */     int end = text.length();
/* 256 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + text.substring(0, end)) > limit; end--);
/* 257 */     return (end == 0) ? ellipsis : (text.substring(0, end) + text.substring(0, end));
/*     */   }
/*     */   
/*     */   private static String modeTag(Feature f) {
/* 261 */     return "[" + f.modeName() + "]";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int[] popRowKinds() {
/* 267 */     List<Integer> rows = new ArrayList<>();
/* 268 */     if (this.settings.isAction) {
/* 269 */       rows.add(Integer.valueOf((this.settings == Features.MLG_GROUP) ? 11 : (
/* 270 */             (this.settings == Features.FRIENDS) ? 27 : 10)));
/* 271 */       return rows.stream().mapToInt(Integer::intValue).toArray();
/*     */     } 
/* 273 */     rows.add(Integer.valueOf(0));
/* 274 */     if (this.settings == Features.KILL_AURA) rows.add(Integer.valueOf(28)); 
/* 275 */     if (this.settings == Features.ESP) {
/* 276 */       rows.add(Integer.valueOf(15));
/* 277 */       rows.add(Integer.valueOf(16));
/* 278 */       rows.add(Integer.valueOf(3));
/* 279 */       return rows.stream().mapToInt(Integer::intValue).toArray();
/*     */     } 
/* 281 */     if (this.settings == Features.BLOCK_ESP) {
/* 282 */       rows.add(Integer.valueOf(26));
/* 283 */       rows.add(Integer.valueOf(3));
/* 284 */       return rows.stream().mapToInt(Integer::intValue).toArray();
/*     */     } 
/* 286 */     if (this.settings.hasModes) rows.add(Integer.valueOf(1)); 
/* 287 */     if (this.settings.hasSpeed) {
/* 288 */       if (this.settings == Features.FLY || this.settings == Features.FREECAM) {
/* 289 */         rows.add(Integer.valueOf(13));
/*     */       } else {
/* 291 */         rows.add(Integer.valueOf(2));
/*     */       } 
/*     */     }
/* 294 */     if (this.settings == Features.FREECAM) rows.add(Integer.valueOf(14)); 
/* 295 */     if (this.settings == Features.BOAT_FLIGHT) rows.add(Integer.valueOf(8)); 
/* 296 */     if (this.settings == Features.PLAYER_GLOW) {
/* 297 */       if (this.settings.manual) rows.add(Integer.valueOf(7)); 
/* 298 */       rows.add(Integer.valueOf(6));
/*     */     } 
/* 300 */     if (this.settings == Features.SPECTATE) rows.add(Integer.valueOf(9)); 
/* 301 */     rows.add(Integer.valueOf(3));
/* 302 */     return rows.stream().mapToInt(Integer::intValue).toArray();
/*     */   }
/*     */   
/*     */   private String rowText(int kind) {
/* 306 */     switch (kind) { case 0:
/* 307 */         return "Estado";
/* 308 */       case 1: return "Modo";
/*     */       case 2: case 13:
/* 310 */         return "Velocidade";
/* 311 */       case 8: return "Suave";
/* 312 */       case 3: return this.waitingKey ? "Pressione tecla" : "Atalho";
/* 313 */       case 6: return "Cor do glow";
/* 314 */       case 7: return "Jogadores";
/* 315 */       case 9: return "Alvo";
/* 316 */       case 10: return "Selecionar jogador";
/* 317 */       case 27: return "Lista de amigos";
/* 318 */       case 28: return "Alcance";
/* 319 */       case 11: return "Tipos de MLG";
/* 320 */       case 14: return "Ir até a câmera";
/* 321 */       case 15: return "Caixa";
/* 322 */       case 16: return "Vida";
/* 323 */       case 26: return "Blocos";
/*     */       case 4:
/* 325 */         return "";
/*     */       case 5:
/* 327 */         return ""; }
/*     */     
/* 329 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   private String rowValue(int kind) {
/* 334 */     switch (kind) { case 0:
/* 335 */         return this.settings.enabled ? "Ligado" : "Desligado";
/* 336 */       case 1: return this.settings.modeName();
/* 337 */       case 2: return this.settings.speedName();
/* 338 */       case 13: return this.settings.sliderSpeedName();
/* 339 */       case 8: return BoatFlight.smoothServerCorrections() ? "Ligado" : "Desligado";
/* 340 */       case 3: return this.waitingKey ? "..." : keyText(this.settings);
/* 341 */       case 6: return PlayerGlow.colorName();
/*     */       case 7: case 9:
/*     */       case 10:
/*     */       case 11:
/*     */       case 26:
/*     */       case 27:
/* 347 */         return "Abrir  ›";
/* 348 */       case 28: return KillAura.rangeName();
/* 349 */       case 14: return "Executar  ›";
/* 350 */       case 15: return EntityEsp.showBoxes() ? "Ligado" : "Desligado";
/* 351 */       case 16: return EntityEsp.showHealth() ? "Ligado" : "Desligado"; }
/* 352 */      return "";
/*     */   }
/*     */ 
/*     */   
/*     */   private int computePopW() {
/* 357 */     int w = Math.max(138, 172);
/* 358 */     for (int kind : popRowKinds()) {
/* 359 */       w = Math.max(w, 20 + this.field_22793.method_1727(rowText(kind)) + this.field_22793.method_1727(rowValue(kind)));
/*     */     }
/* 361 */     if (this.settings == Features.FLY || this.settings == Features.FREECAM) w = Math.max(w, 238); 
/* 362 */     return w;
/*     */   }
/*     */   
/*     */   private int flySliderX() {
/* 366 */     return this.popX + 112;
/*     */   }
/*     */   
/*     */   private int flySliderWidth() {
/* 370 */     return Math.max(1, this.popW - 124);
/*     */   }
/*     */   
/*     */   private void setFlySpeedFromMouse(int mouseX) {
/* 374 */     double ratio = (mouseX - flySliderX()) / flySliderWidth();
/* 375 */     ratio = Math.max(0.0D, Math.min(1.0D, ratio));
/* 376 */     double value = 0.5D + ratio * 7.5D;
/*     */     
/* 378 */     this.settings.setSliderSpeed(value);
/* 379 */     if (this.settings == Features.FREECAM) FreeCam.applySpeed(this.settings.sliderSpeed); 
/*     */   }
/*     */   
/*     */   private void setOpacityFromMouse(int mouseX) {
/* 383 */     int trackStart = opacityTrackX() + 2;
/* 384 */     int trackRange = Math.max(1, opacityTrackWidth() - 5);
/* 385 */     double ratio = (mouseX - trackStart) / trackRange;
/* 386 */     ratio = Math.max(0.0D, Math.min(1.0D, ratio));
/* 387 */     VisualTheme.setOuterOpacityPercent((int)Math.round(ratio * 40.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void pollMouse(int mx, int my) {
/* 393 */     long win = GLFW.glfwGetCurrentContext();
/* 394 */     boolean left = (GLFW.glfwGetMouseButton(win, 0) == 1);
/* 395 */     boolean right = (GLFW.glfwGetMouseButton(win, 1) == 1);
/* 396 */     boolean middle = (GLFW.glfwGetMouseButton(win, 2) == 1);
/* 397 */     if (left && !this.prevLeft) handleClick(mx, my, 0); 
/* 398 */     if (right && !this.prevRight) handleClick(mx, my, 1); 
/* 399 */     if (middle && !this.prevMiddle) handleClick(mx, my, 2); 
/* 400 */     if (this.draggingOpacity) {
/* 401 */       if (left) { setOpacityFromMouse(mx); }
/*     */       else
/* 403 */       { this.draggingOpacity = false;
/* 404 */         Config.save(); }
/*     */     
/*     */     }
/* 407 */     if (this.draggingFlySpeed)
/* 408 */       if (left && (this.settings == Features.FLY || this.settings == Features.FREECAM)) { setFlySpeedFromMouse(mx); }
/*     */       else
/* 410 */       { this.draggingFlySpeed = false;
/* 411 */         Config.save();
/* 412 */         if (this.settings == Features.FREECAM) FreeCam.saveOfficialSpeed();
/*     */          }
/*     */        
/* 415 */     this.prevLeft = left;
/* 416 */     this.prevRight = right;
/* 417 */     this.prevMiddle = middle;
/*     */   }
/*     */   
/*     */   private void handleClick(int mx, int my, int button) {
/* 421 */     if (this.waitingKey) {
/* 422 */       this.waitingKey = false;
/*     */       
/*     */       return;
/*     */     } 
/* 426 */     if (button == 0 && inside(mx, my, opacityPanelX(), opacityPanelY(), 
/* 427 */         opacityPanelWidth(), 32)) {
/* 428 */       this.draggingOpacity = true;
/* 429 */       setOpacityFromMouse(mx);
/*     */       
/*     */       return;
/*     */     } 
/* 433 */     if (button == 0 && inside(mx, my, uiButtonX(), uiButtonY(), uiButtonWidth(), 15)) {
/* 434 */       this.uiOptionsOpen = !this.uiOptionsOpen;
/*     */       return;
/*     */     } 
/* 437 */     if (this.uiOptionsOpen && inside(mx, my, uiPanelX(), uiPanelY(), uiPanelWidth(), uiPanelHeight())) {
/* 438 */       if (button == 0)
/* 439 */         if (inside(mx, my, uiPanelX() + 5, uiPanelY() + 17, uiPanelWidth() - 10, 17)) {
/* 440 */           VisualTheme.cycleColor();
/* 441 */           Config.save();
/* 442 */         } else if (inside(mx, my, uiPanelX() + 5, uiPanelY() + 36, 
/* 443 */             uiPanelWidth() - 10, 16)) {
/* 444 */           VisualTheme.toggleAnimations();
/* 445 */           Config.save();
/*     */         }  
/*     */       return;
/*     */     } 
/* 449 */     if (this.uiOptionsOpen) {
/* 450 */       this.uiOptionsOpen = false;
/*     */     }
/*     */     
/* 453 */     if (button == 0 && inside(mx, my, disableAllX(), 8, disableAllWidth(), 15)) {
/* 454 */       Features.disableAll();
/* 455 */       this.settings = null;
/*     */       
/*     */       return;
/*     */     } 
/* 459 */     if (button == 0 && inside(mx, my, favoritesButtonX(), 8, 
/* 460 */         favoritesButtonWidth(), 15)) {
/* 461 */       this.favoritesOpen = !this.favoritesOpen;
/* 462 */       this.settings = null;
/*     */       
/*     */       return;
/*     */     } 
/* 466 */     if (button == 0 && inside(mx, my, friendsButtonX(), 8, 
/* 467 */         friendsButtonWidth(), 15)) {
/* 468 */       this.favoritesOpen = false;
/* 469 */       this.settings = null;
/* 470 */       class_310.method_1551().method_1507(new FriendsScreen(this));
/*     */       
/*     */       return;
/*     */     } 
/* 474 */     if (this.favoritesOpen) {
/* 475 */       int panelX = Math.max(8, this.field_22789 - favoritesPanelWidth() - 8);
/* 476 */       int panelY = contentY();
/* 477 */       int panelH = 18 + Math.max(1, favoritesCount()) * 12;
/* 478 */       if (inside(mx, my, panelX, panelY, favoritesPanelWidth(), panelH)) {
/* 479 */         int index = (my - panelY - 18) / 12;
/* 480 */         List<Feature> favorites = favoriteFeatures();
/* 481 */         if (index >= 0 && index < favorites.size()) {
/* 482 */           handleFeatureClick(favorites.get(index), mx, my, button, panelX, panelY + 18 + index * 12);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/* 489 */     if (this.settings != null) {
/* 490 */       int[] kinds = popRowKinds();
/* 491 */       int rowsY = this.popY + 18;
/* 492 */       int total = 18 + 17 * kinds.length;
/* 493 */       if (button == 0 && inside(mx, my, this.popX, rowsY, this.popW, 17 * kinds.length)) {
/* 494 */         int kind = kinds[(my - rowsY) / 17];
/* 495 */         if (kind == 0) {
/* 496 */           if (this.settings == Features.SPECTATE)
/* 497 */           { if (Spectate.isActive()) { Spectate.stop(class_310.method_1551()); }
/* 498 */             else { class_310.method_1551().method_1507(new SpectateScreen(this)); }
/*     */              }
/* 500 */           else { this.settings.toggle(); }
/*     */         
/* 502 */         } else if (kind == 1) {
/* 503 */           this.settings.toggleMode();
/* 504 */         } else if (kind == 2) {
/* 505 */           this.settings.cycleSpeed();
/* 506 */         } else if (kind == 13) {
/* 507 */           if (mx >= flySliderX() && mx <= flySliderX() + flySliderWidth()) {
/* 508 */             this.draggingFlySpeed = true;
/* 509 */             setFlySpeedFromMouse(mx);
/*     */           } 
/* 511 */         } else if (kind == 8) {
/* 512 */           BoatFlight.toggleSmoothServerCorrections();
/* 513 */         } else if (kind == 6) {
/* 514 */           PlayerGlow.cycleColor();
/* 515 */         } else if (kind == 7) {
/* 516 */           class_310.method_1551().method_1507(new GlowSettingsScreen(this));
/* 517 */         } else if (kind == 9) {
/* 518 */           class_310.method_1551().method_1507(new SpectateScreen(this));
/* 519 */         } else if (kind == 10) {
/* 520 */           class_310.method_1551().method_1507(new TpPlayerScreen(this));
/* 521 */         } else if (kind == 11) {
/* 522 */           class_310.method_1551().method_1507(new MlgMenuScreen(this));
/* 523 */         } else if (kind == 14) {
/* 524 */           FreeCam.teleportToCamera(class_310.method_1551());
/* 525 */         } else if (kind == 15) {
/* 526 */           EntityEsp.toggleBoxes();
/* 527 */         } else if (kind == 16) {
/* 528 */           EntityEsp.toggleHealth();
/* 529 */         } else if (kind == 26) {
/* 530 */           class_310.method_1551().method_1507(new BlockEspScreen(this));
/* 531 */         } else if (kind == 27) {
/* 532 */           class_310.method_1551().method_1507(new FriendsScreen(this));
/* 533 */         } else if (kind == 28) {
/* 534 */           KillAura.cycleRange();
/* 535 */         } else if (kind == 3) {
/* 536 */           this.waitingKey = true;
/*     */         } 
/*     */         return;
/*     */       } 
/* 540 */       if (inside(mx, my, this.popX, this.popY, this.popW, total)) {
/*     */         return;
/*     */       }
/* 543 */       this.settings = null;
/*     */     } 
/*     */     
/* 546 */     for (int ci = 0; ci < this.categories.size(); ci++) {
/* 547 */       int x = colX(ci);
/* 548 */       int ry = contentY() + 18;
/* 549 */       for (Feature f : Features.ALL) {
/* 550 */         if (!inCategory(f, this.categories.get(ci)))
/* 551 */           continue;  if (inside(mx, my, x, ry, this.colW, 12)) {
/* 552 */           handleFeatureClick(f, mx, my, button, x, ry);
/*     */           return;
/*     */         } 
/* 555 */         ry += 12;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void handleFeatureClick(Feature f, int mx, int my, int button, int x, int y) {
/* 561 */     if (button == 0) {
/* 562 */       if (f == Features.SPECTATE) {
/* 563 */         if (Spectate.isActive()) { Spectate.stop(class_310.method_1551()); }
/* 564 */         else { class_310.method_1551().method_1507(new SpectateScreen(this)); } 
/* 565 */       } else if (f == Features.TP_PLAYER) {
/* 566 */         class_310.method_1551().method_1507(new TpPlayerScreen(this));
/* 567 */       } else if (f == Features.MLG_GROUP) {
/* 568 */         class_310.method_1551().method_1507(new MlgMenuScreen(this));
/* 569 */       } else if (f == Features.FRIENDS) {
/* 570 */         class_310.method_1551().method_1507(new FriendsScreen(this));
/*     */       } else {
/* 572 */         f.toggle();
/*     */       } 
/* 574 */     } else if (button == 1) {
/* 575 */       this.settings = f;
/* 576 */       this.anchorX = x;
/* 577 */       this.anchorY = y;
/* 578 */       positionPopup();
/* 579 */     } else if (button == 2) {
/* 580 */       f.toggleFavorite();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean inCategory(Feature feature, String category) {
/* 585 */     return feature.category.equals(category);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 592 */     if (this.waitingKey && this.settings != null) {
/* 593 */       int code = event.comp_4795();
/* 594 */       class_304 km = this.settings.key;
/* 595 */       if (km != null) {
/* 596 */         km.method_1422((code == 256) ? 
/* 597 */             class_3675.field_16237 : 
/* 598 */             class_3675.class_307.field_1668.method_1447(code));
/* 599 */         class_304.method_1426();
/* 600 */         (class_310.method_1551()).field_1690.method_1640();
/*     */       } 
/* 602 */       this.waitingKey = false;
/* 603 */       return true;
/*     */     } 
/* 605 */     if (event.comp_4795() == 261) {
/* 606 */       method_25419();
/* 607 */       return true;
/*     */     } 
/* 609 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 616 */     this.colW = computeColW();
/* 617 */     pollMouse(mouseX, mouseY);
/*     */ 
/*     */     
/* 620 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752); beginMenuAnimation(g);
/* 621 */     int windowLeft = menuPanelLeft();
/* 622 */     int windowRight = menuPanelRight();
/* 623 */     int maxRows = 0;
/* 624 */     for (String category : this.categories) {
/* 625 */       int count = 0;
/* 626 */       for (Feature feature : Features.ALL) { if (inCategory(feature, category)) count++;  }
/* 627 */        maxRows = Math.max(maxRows, count);
/*     */     } 
/* 629 */     int windowBottom = Math.min(this.field_22790 - 3, contentY() + 18 + maxRows * 12 + 4);
/* 630 */     g.method_25294(windowLeft + 2, 10, windowRight + 2, windowBottom + 2, 671088640);
/* 631 */     glassFill(g, windowLeft, contentY() - 3, windowRight - windowLeft, windowBottom - 
/* 632 */         contentY() - 3, VisualTheme.outerBackground());
/* 633 */     glassFrame(g, windowLeft, contentY() - 3, windowRight - windowLeft, windowBottom - 
/* 634 */         contentY() - 3, VisualTheme.borderColor());
/* 635 */     int brandBarBottom = 23;
/* 636 */     glassFill(g, windowLeft, 4, windowRight - windowLeft, brandBarBottom - 4, 
/* 637 */         VisualTheme.headerBackground());
/* 638 */     glassFrame(g, windowLeft, 4, windowRight - windowLeft, brandBarBottom - 4, 
/* 639 */         VisualTheme.borderColor());
/* 640 */     drawClown(g, windowLeft + 5, 5, 2);
/* 641 */     g.method_25303(this.field_22793, "MELECLIENT", windowLeft + 34, 7, VisualTheme.accent());
/*     */     
/* 643 */     for (int ci = 0; ci < this.categories.size(); ci++) {
/* 644 */       String cat = this.categories.get(ci);
/* 645 */       int x = colX(ci);
/*     */       
/* 647 */       int count = 0;
/* 648 */       for (Feature f : Features.ALL) { if (inCategory(f, cat)) count++;  }
/* 649 */        int totalH = 18 + count * 12;
/* 650 */       int categoryY = contentY();
/*     */       
/* 652 */       float progress = revealProgress(ci);
/* 653 */       if (progress > 0.0F) {
/* 654 */         boolean categoryClipped = (VisualTheme.animationsEnabled() && progress < 1.0F);
/* 655 */         if (categoryClipped) {
/* 656 */           int clipW = Math.max(1, Math.round(this.colW * progress));
/* 657 */           g.method_44379(x, categoryY, x + clipW, categoryY + totalH);
/*     */         } 
/*     */         
/* 660 */         g.method_25294(x, categoryY, x + this.colW, categoryY + 18, VisualTheme.headerBackground());
/* 661 */         g.method_25294(x, categoryY + 18 - 2, x + this.colW, categoryY + 18 - 1, 
/* 662 */             VisualTheme.accent());
/* 663 */         int titleColor = cat.equals("Player") ? VisualTheme.accent() : -1;
/* 664 */         g.method_25303(this.field_22793, cat, x + (this.colW - this.field_22793.method_1727(cat)) / 2, categoryY + 4, titleColor);
/*     */ 
/*     */         
/* 667 */         int ry = categoryY + 18;
/* 668 */         for (Feature f : Features.ALL) {
/* 669 */           if (!inCategory(f, cat))
/* 670 */             continue;  boolean hover = inside(mouseX, mouseY, x, ry, this.colW, 12);
/* 671 */           int accent = VisualTheme.accent();
/*     */           
/* 673 */           g.method_25294(x, ry, x + this.colW, ry + 12, f.enabled ? VisualTheme.activeRowBackground() : (
/* 674 */               hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground()));
/* 675 */           if (f.enabled) g.method_25294(x, ry, x + 2, ry + 12, accent);
/*     */           
/* 677 */           int tc = f.enabled ? -1 : (hover ? VisualTheme.accent() : -3091752);
/* 678 */           String fullKey = keyText(f);
/* 679 */           String k = fitPopupText(fullKey, Math.min(this.field_22793.method_1727(fullKey), Math.max(20, this.colW / 3)));
/* 680 */           int keyX = x + this.colW - 5 - this.field_22793.method_1727(k);
/* 681 */           String mode = f.hasModes ? modeTag(f) : "";
/* 682 */           int modeWidth = mode.isEmpty() ? 0 : (this.field_22793.method_1727(mode) + 6);
/* 683 */           int nameX = x + 6;
/* 684 */           if (f.favorite) {
/* 685 */             g.method_25303(this.field_22793, "★", nameX, ry + 1, VisualTheme.accent());
/* 686 */             nameX += 9;
/*     */           } 
/* 688 */           int nameLimit = Math.max(12, keyX - nameX - modeWidth - 3);
/* 689 */           String shownName = fitPopupText(f.name, nameLimit);
/* 690 */           g.method_25303(this.field_22793, shownName, nameX, ry + 1, tc);
/*     */           
/* 692 */           if (f.hasModes) {
/* 693 */             int tx = nameX + this.field_22793.method_1727(shownName) + 6;
/* 694 */             int chipW = this.field_22793.method_1727(mode) + 4;
/* 695 */             g.method_25294(tx - 2, ry + 1, tx + chipW, ry + 12 - 1, VisualTheme.rowBackground());
/* 696 */             frame(g, tx - 2, ry + 1, chipW + 2, 10, VisualTheme.mutedAccent());
/* 697 */             g.method_25303(this.field_22793, mode, tx, ry + 1, 
/* 698 */                 f.enabled ? VisualTheme.accent() : -23607);
/*     */           } 
/*     */           
/* 701 */           g.method_25294(keyX - 3, ry + 1, x + this.colW - 2, ry + 12 - 1, 1998592297);
/* 702 */           g.method_25303(this.field_22793, k, keyX, ry + 1, f.enabled ? accent : -6518096);
/* 703 */           ry += 12;
/*     */         } 
/*     */         
/* 706 */         frame(g, x, categoryY, this.colW, totalH, VisualTheme.borderColor());
/* 707 */         if (categoryClipped) g.method_44380(); 
/*     */       } 
/*     */     } 
/* 710 */     if (this.favoritesOpen) drawFavoritesPanel(g, mouseX, mouseY);
/*     */     
/* 712 */     if (this.settings != null) {
/* 713 */       positionPopup();
/* 714 */       drawSettings(g, mouseX, mouseY);
/*     */     } 
/*     */     
/* 717 */     drawDisableAll(g, mouseX, mouseY);
/* 718 */     drawFavoritesButton(g, mouseX, mouseY);
/* 719 */     drawFriendsButton(g, mouseX, mouseY);
/* 720 */     drawUiOptions(g, mouseX, mouseY);
/* 721 */     drawOpacityControl(g, mouseX, mouseY);
/* 722 */     int footerX = opacityPanelX() + opacityPanelWidth() + 8;
/* 723 */     int footerWidth = this.field_22789 - footerX - uiButtonWidth() - 16;
/* 724 */     if (footerWidth > 10) {
/* 725 */       String footer = fitPopupText("MELECLIENT v124 · Esq: ligar · Dir: submenu · Scroll: favorito", footerWidth);
/*     */       
/* 727 */       g.method_25303(this.field_22793, footer, footerX, this.field_22790 - 10, -3091752);
/*     */     } 
/* 729 */     g.method_51448().popMatrix();
/*     */   }
/*     */   private void drawOpacityControl(class_332 g, int mouseX, int mouseY) {
/* 732 */     int x = opacityPanelX();
/* 733 */     int y = opacityPanelY();
/* 734 */     int width = opacityPanelWidth();
/* 735 */     boolean hover = inside(mouseX, mouseY, x, y, width, 32);
/* 736 */     glassFill(g, x, y, width, 32, 
/* 737 */         hover ? VisualTheme.hoverBackground() : VisualTheme.panelBackground());
/* 738 */     glassFrame(g, x, y, width, 32, VisualTheme.borderColor());
/* 739 */     String label = "Opacidade";
/* 740 */     String percent = "" + VisualTheme.outerOpacityPercent() + "%";
/* 741 */     g.method_25303(this.field_22793, label, x + 7, y + 4, -1578772);
/* 742 */     g.method_25303(this.field_22793, percent, x + width - 7 - this.field_22793.method_1727(percent), y + 4, 
/* 743 */         VisualTheme.accent());
/*     */     
/* 745 */     int trackX = opacityTrackX();
/* 746 */     int trackY = opacityTrackY();
/* 747 */     int trackWidth = opacityTrackWidth();
/* 748 */     int thumbX = trackX + Math.round((trackWidth - 5) * 
/* 749 */         VisualTheme.outerOpacityPercent() / 40.0F);
/* 750 */     g.method_25294(trackX, trackY, trackX + trackWidth, trackY + 3, VisualTheme.rowBackground());
/* 751 */     if (thumbX > trackX) {
/* 752 */       g.method_25294(trackX, trackY, thumbX + 2, trackY + 3, VisualTheme.accent());
/*     */     }
/* 754 */     glassFill(g, thumbX, trackY - 2, 5, 7, VisualTheme.accent());
/* 755 */     glassFrame(g, thumbX, trackY - 2, 5, 7, VisualTheme.borderColor());
/*     */   }
/*     */   
/*     */   private void drawUiOptions(class_332 g, int mouseX, int mouseY) {
/* 759 */     int x = uiButtonX();
/* 760 */     int y = uiButtonY();
/* 761 */     boolean hover = inside(mouseX, mouseY, x, y, uiButtonWidth(), 15);
/* 762 */     glassFill(g, x, y, uiButtonWidth(), 15, (
/* 763 */         hover || this.uiOptionsOpen) ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 764 */     glassFrame(g, x, y, uiButtonWidth(), 15, VisualTheme.borderColor());
/* 765 */     g.method_25300(this.field_22793, "UI", x + uiButtonWidth() / 2, y + 4, VisualTheme.accent());
/*     */     
/* 767 */     if (!this.uiOptionsOpen)
/* 768 */       return;  int px = uiPanelX();
/* 769 */     int py = uiPanelY();
/* 770 */     g.method_25294(px + 2, py + 2, px + uiPanelWidth() + 2, py + uiPanelHeight() + 2, 671088640);
/* 771 */     glassFill(g, px, py, uiPanelWidth(), uiPanelHeight(), VisualTheme.panelBackground());
/* 772 */     glassFrame(g, px, py, uiPanelWidth(), uiPanelHeight(), VisualTheme.borderColor());
/* 773 */     g.method_25303(this.field_22793, "APARÊNCIA", px + 8, py + 3, VisualTheme.accent());
/* 774 */     g.method_25294(px + 7, py + 14, px + uiPanelWidth() - 7, py + 15, 822083583);
/*     */     
/* 776 */     boolean colorHover = inside(mouseX, mouseY, px + 5, py + 17, uiPanelWidth() - 10, 17);
/* 777 */     g.method_25294(px + 5, py + 16, px + uiPanelWidth() - 5, py + 33, 
/* 778 */         colorHover ? VisualTheme.hoverBackground() : 0);
/* 779 */     g.method_25303(this.field_22793, "Cor", px + 9, py + 21, -1578772);
/* 780 */     String colorName = VisualTheme.colorName();
/* 781 */     g.method_25303(this.field_22793, colorName, px + uiPanelWidth() - 9 - this.field_22793.method_1727(colorName), py + 21, 
/* 782 */         VisualTheme.accent());
/*     */     
/* 784 */     boolean animationHover = inside(mouseX, mouseY, px + 5, py + 36, uiPanelWidth() - 10, 16);
/* 785 */     g.method_25294(px + 5, py + 35, px + uiPanelWidth() - 5, py + 52, 
/* 786 */         animationHover ? VisualTheme.hoverBackground() : 0);
/* 787 */     g.method_25303(this.field_22793, "Animação", px + 9, py + 40, -1578772);
/* 788 */     String animationState = VisualTheme.animationsEnabled() ? "Ligada" : "Desligada";
/* 789 */     g.method_25303(this.field_22793, animationState, px + 
/* 790 */         uiPanelWidth() - 9 - this.field_22793.method_1727(animationState), py + 40, 
/* 791 */         VisualTheme.animationsEnabled() ? VisualTheme.accent() : -3091752);
/*     */   }
/*     */   
/*     */   private void drawFavoritesButton(class_332 g, int mouseX, int mouseY) {
/* 795 */     int x = favoritesButtonX();
/* 796 */     int width = favoritesButtonWidth();
/* 797 */     boolean hover = inside(mouseX, mouseY, x, 8, width, 15);
/* 798 */     g.method_25294(x, 8, x + width, 23, (
/* 799 */         hover || this.favoritesOpen) ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 800 */     frame(g, x, 8, width, 15, VisualTheme.borderColor());
/* 801 */     String label = "★ Favoritos" + ((favoritesCount() > 0) ? (" " + favoritesCount()) : "");
/* 802 */     g.method_25303(this.field_22793, fitPopupText(label, width - 10), x + 5, 12, 
/* 803 */         VisualTheme.accent());
/*     */   }
/*     */   
/*     */   private void drawFriendsButton(class_332 g, int mouseX, int mouseY) {
/* 807 */     int x = friendsButtonX();
/* 808 */     int width = friendsButtonWidth();
/* 809 */     boolean hover = inside(mouseX, mouseY, x, 8, width, 15);
/* 810 */     g.method_25294(x, 8, x + width, 23, 
/* 811 */         hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 812 */     frame(g, x, 8, width, 15, VisualTheme.borderColor());
/* 813 */     g.method_25303(this.field_22793, fitPopupText("👥 Friends", width - 10), x + 5, 12, 
/* 814 */         VisualTheme.accent());
/*     */   }
/*     */   
/*     */   private void drawFavoritesPanel(class_332 g, int mouseX, int mouseY) {
/* 818 */     List<Feature> favorites = favoriteFeatures();
/* 819 */     int x = Math.max(8, this.field_22789 - favoritesPanelWidth() - 8);
/* 820 */     int y = contentY();
/* 821 */     int width = favoritesPanelWidth();
/* 822 */     int rows = Math.max(1, favorites.size());
/* 823 */     int height = 18 + rows * 12;
/*     */     
/* 825 */     g.method_25294(x, y, x + width, y + 18, VisualTheme.headerBackground());
/* 826 */     g.method_25294(x, y + 18 - 2, x + width, y + 18 - 1, VisualTheme.accent());
/* 827 */     g.method_25303(this.field_22793, "★ Favoritos", x + 6, y + 4, VisualTheme.accent());
/*     */     
/* 829 */     if (favorites.isEmpty()) {
/* 830 */       g.method_25294(x, y + 18, x + width, y + 18 + 12, VisualTheme.rowBackground());
/* 831 */       g.method_25303(this.field_22793, fitPopupText("Use o scroll para marcar", width - 12), x + 6, y + 18 + 1, -3091752);
/*     */     } else {
/*     */       
/* 834 */       int rowY = y + 18;
/* 835 */       for (Feature f : favorites) {
/* 836 */         boolean hover = inside(mouseX, mouseY, x, rowY, width, 12);
/* 837 */         g.method_25294(x, rowY, x + width, rowY + 12, 
/* 838 */             hover ? VisualTheme.hoverBackground() : (f.enabled ? VisualTheme.activeRowBackground() : 
/* 839 */             VisualTheme.rowBackground()));
/* 840 */         int stateColor = f.enabled ? -9051227 : -3091752;
/* 841 */         g.method_25303(this.field_22793, f.enabled ? "●" : "○", x + 5, rowY + 1, stateColor);
/* 842 */         String row = f.name + f.name;
/* 843 */         g.method_25303(this.field_22793, fitPopupText(row, width - 24), x + 16, rowY + 1, 
/* 844 */             f.enabled ? -1 : -3091752);
/* 845 */         rowY += 12;
/*     */       } 
/*     */     } 
/* 848 */     frame(g, x, y, width, height, VisualTheme.borderColor());
/*     */   }
/*     */   
/*     */   private void drawSettings(class_332 g, int mouseX, int mouseY) {
/* 852 */     int[] kinds = popRowKinds();
/* 853 */     int total = 18 + 17 * kinds.length;
/*     */     
/* 855 */     g.method_25294(this.popX + 2, this.popY + 2, this.popX + this.popW + 2, this.popY + total + 2, 671088640);
/* 856 */     glassFill(g, this.popX, this.popY, this.popW, total, VisualTheme.panelBackground());
/* 857 */     glassFrame(g, this.popX, this.popY, this.popW, total, VisualTheme.borderColor());
/* 858 */     g.method_25294(this.popX, this.popY, this.popX + this.popW, this.popY + 18, VisualTheme.headerBackground());
/* 859 */     drawClown(g, this.popX + 5, this.popY + 3, 1);
/* 860 */     g.method_25303(this.field_22793, fitPopupText(this.settings.name, this.popW - 27), this.popX + 22, this.popY + 5, 
/* 861 */         VisualTheme.accent());
/* 862 */     g.method_25294(this.popX + 7, this.popY + 18 - 1, this.popX + this.popW - 7, this.popY + 18, 
/* 863 */         VisualTheme.mutedAccent());
/*     */     
/* 865 */     int ry = this.popY + 18;
/* 866 */     for (int kind : kinds) {
/* 867 */       boolean clickable = (kind == 0 || kind == 1 || kind == 2 || kind == 13 || kind == 8 || kind == 3 || kind == 10 || kind == 28 || kind == 27 || kind == 11 || kind == 14 || kind == 15 || kind == 16 || kind == 26);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 875 */       int i = clickable | ((kind == 6 || kind == 7 || kind == 9) ? 1 : 0);
/* 876 */       boolean hover = (i != 0 && inside(mouseX, mouseY, this.popX, ry, this.popW, 17));
/*     */       
/* 878 */       g.method_25294(this.popX, ry, this.popX + this.popW, ry + 17, 
/* 879 */           hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 880 */       if (kind == 13) {
/* 881 */         g.method_25303(this.field_22793, rowText(kind), this.popX + 8, ry + 2, -1776150);
/* 882 */         int sx = flySliderX();
/* 883 */         int sw = flySliderWidth();
/* 884 */         String value = rowValue(kind);
/* 885 */         g.method_25303(this.field_22793, value, this.popX + this.popW - 8 - this.field_22793.method_1727(value), ry + 2, 
/* 886 */             VisualTheme.accent());
/* 887 */         int trackY = ry + 12;
/* 888 */         g.method_25294(sx, trackY, sx + sw, trackY + 2, 1392508927);
/* 889 */         double ratio = (this.settings.sliderSpeed - 0.5D) / 7.5D;
/*     */         
/* 891 */         int filled = (int)Math.round(ratio * sw);
/* 892 */         g.method_25294(sx, trackY, sx + filled, trackY + 3, VisualTheme.accent());
/* 893 */         int knobX = Math.max(sx, Math.min(sx + sw - 4, sx + filled - 2));
/* 894 */         g.method_25294(knobX, ry + 10, knobX + 4, ry + 16, VisualTheme.accent());
/*     */       } else {
/* 896 */         String label = rowText(kind);
/* 897 */         String value = rowValue(kind);
/* 898 */         switch (kind) { case 0:
/* 899 */             if (this.settings.enabled);
/* 900 */           case 8: if (BoatFlight.smoothServerCorrections());
/*     */           case 15:
/* 902 */             if (EntityEsp.showBoxes());
/* 903 */           case 16: if (EntityEsp.showHealth());
/* 904 */           default: break; }  int valueColor = VisualTheme.accent();
/*     */         
/* 906 */         g.method_25303(this.field_22793, fitPopupText(label, this.popW / 2), this.popX + 8, ry + 4, -1776150);
/* 907 */         g.method_25303(this.field_22793, fitPopupText(value, this.popW / 2 - 15), this.popX + this.popW - 8 - this.field_22793
/* 908 */             .method_1727(fitPopupText(value, this.popW / 2 - 15)), ry + 4, valueColor);
/*     */       } 
/*     */       
/* 911 */       ry += 17;
/*     */     } 
/*     */     
/* 914 */     frame(g, this.popX, this.popY, this.popW, total, VisualTheme.borderColor());
/*     */   }
/*     */   
/*     */   private void drawDisableAll(class_332 g, int mouseX, int mouseY) {
/* 918 */     int x = disableAllX();
/* 919 */     boolean hover = inside(mouseX, mouseY, x, 8, disableAllWidth(), 15);
/* 920 */     g.method_25294(x, 8, x + disableAllWidth(), 23, 
/* 921 */         hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 922 */     frame(g, x, 8, disableAllWidth(), 15, VisualTheme.borderColor());
/* 923 */     g.method_25303(this.field_22793, fitPopupText("Desativar tudo", disableAllWidth() - 8), x + 4, 12, 
/* 924 */         VisualTheme.accent());
/*     */   }
/*     */   
/*     */   public static void drawMiniClown(class_332 g, int x, int y) {
/* 928 */     drawClown(g, x, y, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void drawClown(class_332 g, int x, int y, int scale) {
/* 933 */     g.method_25294(x + 3 * scale, y, x + 8 * scale, y + 2 * scale, -10166);
/* 934 */     g.method_25294(x, y + 2 * scale, x + 3 * scale, y + 6 * scale, -11675152);
/* 935 */     g.method_25294(x + 3 * scale, y + 2 * scale, x + 9 * scale, y + 8 * scale, -5934);
/* 936 */     g.method_25294(x + 9 * scale, y + 2 * scale, x + 12 * scale, y + 6 * scale, -45158);
/* 937 */     g.method_25294(x + 4 * scale, y + 4 * scale, x + 5 * scale, y + 5 * scale, -13887946);
/* 938 */     g.method_25294(x + 7 * scale, y + 4 * scale, x + 8 * scale, y + 5 * scale, -13887946);
/* 939 */     g.method_25294(x + 5 * scale, y + 5 * scale, x + 7 * scale, y + 7 * scale, -45158);
/* 940 */     g.method_25294(x + 2 * scale, y + 8 * scale, x + 10 * scale, y + 10 * scale, -9051227);
/* 941 */     g.method_25294(x + 4 * scale, y + 10 * scale, x + 8 * scale, y + 12 * scale, -23731);
/*     */   }
/*     */   
/*     */   private static String keyText(Feature f) {
/* 945 */     if (f.isAction) return "ABRIR"; 
/* 946 */     if (f.key == null || f.key.method_1415()) return "Sem bind"; 
/* 947 */     return f.key.method_16007().getString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 952 */     if (this.draggingFlySpeed) {
/* 953 */       Config.save();
/* 954 */       if (this.settings == Features.FREECAM) FreeCam.saveOfficialSpeed(); 
/*     */     } 
/* 956 */     this.draggingFlySpeed = false;
/* 957 */     super.method_25419();
/*     */   }
/*     */   
/*     */   private void beginMenuAnimation(class_332 paramclass_332) {
/*     */     float f3 = VisualTheme.animationsEnabled();
/*     */     float f1 = Math.min(1.0F, Math.max(0.0F, (float)(System.currentTimeMillis() - this.openedAt) / 320.0F * f3 + 1.0F - f3));
/*     */     float f2 = 1.0F - (1.0F - f1) * (1.0F - f1) * (1.0F - f1);
/*     */     paramclass_332.method_51448().pushMatrix();
/*     */     paramclass_332.method_51448().translate(0.0F, (1.0F - f2) * 16.0F);
/*     */     paramclass_332.method_51448().translate(this.field_22789 / 2.0F, this.field_22790 / 2.0F);
/*     */     paramclass_332.method_51448().scale(0.92F + 0.08F * f2, 0.92F + 0.08F * f2);
/*     */     paramclass_332.method_51448().translate(this.field_22789 / -2.0F, this.field_22790 / -2.0F);
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\MeleMenuScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */