/*     */ package com.meleclient;
/*     */ 
/*     */ import com.meleclient.mixin.ScreenWidgetInvoker;
/*     */ import java.time.Instant;
/*     */ import java.time.ZoneId;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.List;
/*     */ import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
/*     */ import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
/*     */ import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_11909;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_320;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ 
/*     */ final class OfflineAccountsOverlay {
/*     */   private static final int YELLOW = -10166;
/*     */   private static final int MUTED = -4017452;
/*     */   private static final int GREEN = -9051227;
/*     */   private static final int RED = -34953;
/*  27 */   private static final int[] HEAD_PALETTE = new int[] { -16777216, -1, -542933, -526345, -13108, -394759, -592138, -263173, -460552, -328966, -1630521, -65794, -16762117, -723724 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  33 */   private static final String[] HEAD_PIXELS = new String[] { "AAA0000551100000CC", "AAA0000551100000CC", "1111111663377555BB", "1111111663377555BB", "1111111663377555BB", "888000011660000011", "888000011660000011", "444441188995544444", "444441188995544444", "000113300001133300", "000113300001133300", "1110000DD110000066", "1110000DD110000066", "222771100001111122", "222771100001111122", "222223300009922222", "222223300009922222", "222223300009922222" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  43 */   private static final DateTimeFormatter HISTORY_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
/*     */   
/*     */   private boolean open;
/*     */   private boolean creating;
/*  47 */   private String input = "";
/*  48 */   private String status = "";
/*  49 */   private int statusColor = -4017452;
/*     */   private int scrollOffset;
/*     */   private boolean inputFocused;
/*     */   private boolean confirmClear;
/*     */   private boolean showHistory;
/*     */   private int historyScrollOffset;
/*     */   private class_342 nameField;
/*     */   
/*     */   void register(class_437 screen) {
/*  58 */     ScreenEvents.afterRender(screen).register((current, graphics, mouseX, mouseY, partialTick) -> {
/*     */           if (this.open)
/*     */             render(graphics, current, mouseX, mouseY); 
/*  61 */         }); ScreenMouseEvents.allowMouseClick(screen).register(this::allowMouseClick);
/*  62 */     ScreenMouseEvents.allowMouseScroll(screen).register((current, mouseX, mouseY, scrollX, scrollY) -> {
/*     */           if (!this.open)
/*     */             return true;  Layout layout = layout(current); if (!this.creating && inside(mouseX, mouseY, layout.x + 8, layout.listY, layout.width - 16, layout.maxRows * layout.rowHeight))
/*     */             if (this.showHistory) {
/*     */               int max = Math.max(0, OfflineProfileStore.history().size() - layout.maxRows); if (scrollY < 0.0D) {
/*     */                 this.historyScrollOffset = Math.min(max, this.historyScrollOffset + 1);
/*     */               } else if (scrollY > 0.0D) {
/*     */                 this.historyScrollOffset = Math.max(0, this.historyScrollOffset - 1);
/*     */               } 
/*     */             } else {
/*     */               int max = Math.max(0, OfflineProfileStore.profiles().size() - layout.maxRows); if (scrollY < 0.0D) {
/*     */                 this.scrollOffset = Math.min(max, this.scrollOffset + 1);
/*     */               } else if (scrollY > 0.0D) {
/*     */                 this.scrollOffset = Math.max(0, this.scrollOffset - 1);
/*     */               } 
/*     */             }   return false;
/*     */         });
/*  79 */     ScreenKeyboardEvents.allowKeyPress(screen).register((current, event) -> !this.open ? true : keyPressed(event, current));
/*     */ 
/*     */ 
/*     */     
/*  83 */     ScreenKeyboardEvents.allowKeyRelease(screen).register((current, event) -> (!this.open || this.inputFocused));
/*     */   }
/*     */   
/*     */   void attachInput(class_437 screen, int screenWidth, int screenHeight) {
/*  87 */     Layout layout = layout(screen, screenWidth, screenHeight);
/*  88 */     int fieldX = layout.x + 18;
/*  89 */     int fieldY = layout.y + 76;
/*  90 */     int fieldWidth = layout.width - 36;
/*  91 */     if (this.nameField == null || !screen.method_25396().contains(this.nameField)) {
/*  92 */       this
/*  93 */         .nameField = new class_342((class_310.method_1551()).field_1772, fieldX, fieldY, fieldWidth, 22, (class_2561)class_2561.method_43470("Nome"));
/*  94 */       this.nameField.method_1880(16);
/*  95 */       this.nameField.method_1858(false);
/*  96 */       this.nameField.method_47404((class_2561)class_2561.method_43470("Nome de jogador"));
/*  97 */       this.nameField.method_1890(value -> value.matches("[A-Za-z0-9_]{0,16}"));
/*  98 */       this.nameField.method_1863(value -> this.input = value);
/*  99 */       ((ScreenWidgetInvoker)screen).meleclient$addRenderableWidget((class_364)this.nameField);
/*     */     } else {
/* 101 */       this.nameField.method_46421(fieldX);
/* 102 */       this.nameField.method_46419(fieldY);
/* 103 */       this.nameField.method_25358(fieldWidth);
/*     */     } 
/* 105 */     this.nameField.method_1862(false);
/* 106 */     this.nameField.field_22763 = false;
/*     */   }
/*     */   
/*     */   void resetForScreenInit(class_437 screen) {
/* 110 */     closeForScreenTransition();
/* 111 */     this.input = "";
/* 112 */     if (this.nameField != null) {
/* 113 */       this.nameField.method_1852("");
/* 114 */       screen.method_25395(null);
/*     */     } 
/*     */   }
/*     */   
/*     */   void closeForScreenTransition() {
/* 119 */     this.open = false;
/* 120 */     this.creating = false;
/* 121 */     this.inputFocused = false;
/* 122 */     this.confirmClear = false;
/* 123 */     this.showHistory = false;
/* 124 */     this.historyScrollOffset = 0;
/* 125 */     if (this.nameField != null) {
/* 126 */       this.nameField.method_25365(false);
/* 127 */       this.nameField.method_1862(false);
/* 128 */       this.nameField.field_22763 = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   void toggle(class_437 current) {
/* 133 */     this.open = !this.open;
/* 134 */     if (this.open) {
/* 135 */       this.input = "";
/* 136 */       this.status = "";
/* 137 */       this.inputFocused = false;
/* 138 */       this.confirmClear = false;
/* 139 */       this.showHistory = false;
/* 140 */       this.creating = false;
/* 141 */       this.historyScrollOffset = 0;
/* 142 */       this.scrollOffset = 0;
/* 143 */       if (this.nameField != null) {
/* 144 */         this.nameField.method_1852("");
/* 145 */         this.nameField.method_1862(false);
/* 146 */         this.nameField.field_22763 = false;
/* 147 */         this.nameField.method_25365(false);
/*     */       } 
/* 149 */       current.method_25395(null);
/*     */     } else {
/* 151 */       closeInput(current);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void render(class_332 graphics, class_437 current, int mouseX, int mouseY) {
/* 156 */     Layout layout = layout(current);
/* 157 */     drawFrame(graphics, layout, current, mouseX, mouseY);
/* 158 */     if (this.creating) {
/* 159 */       renderCreate(graphics, current, mouseX, mouseY, layout);
/* 160 */     } else if (this.showHistory) {
/* 161 */       renderHistory(graphics, current, mouseX, mouseY, layout);
/*     */     } else {
/* 163 */       renderAccounts(graphics, current, mouseX, mouseY, layout);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void drawFrame(class_332 graphics, Layout layout, class_437 current, int mouseX, int mouseY) {
/* 168 */     graphics.method_25294(0, 0, current.field_22789, current.field_22790, 1610612736);
/* 169 */     glassFill(graphics, layout.x, layout.y, layout.width, layout.height, 
/* 170 */         VisualTheme.panelBackground());
/* 171 */     graphics.method_25294(layout.x + 2, layout.y, layout.x + layout.width - 2, layout.y + 1, 
/* 172 */         VisualTheme.headerBackground());
/* 173 */     graphics.method_25294(layout.x + 1, layout.y + 1, layout.x + layout.width - 1, layout.y + 2, 
/* 174 */         VisualTheme.headerBackground());
/* 175 */     graphics.method_25294(layout.x, layout.y + 2, layout.x + layout.width, layout.y + 30, 
/* 176 */         VisualTheme.headerBackground());
/* 177 */     graphics.method_25294(layout.x + 8, layout.y + 30, layout.x + layout.width - 8, layout.y + 31, 
/* 178 */         VisualTheme.mutedAccent());
/* 179 */     glassFrame(graphics, layout.x, layout.y, layout.width, layout.height, 
/* 180 */         VisualTheme.borderColor());
/*     */     
/* 182 */     MeleMenuScreen.drawMiniClown(graphics, layout.x + 9, layout.y + 6);
/* 183 */     String title = this.creating ? "Criar conta" : (this.showHistory ? "Histórico" : "Contas");
/* 184 */     graphics.method_25303((class_310.method_1551()).field_1772, title, layout.x + 31, layout.y + 10, 
/* 185 */         VisualTheme.accent());
/* 186 */     drawButton(graphics, mouseX, mouseY, layout.closeX, layout.y + 6, 18, 18, "×", -34953);
/*     */   }
/*     */   
/*     */   private void renderAccounts(class_332 graphics, class_437 current, int mouseX, int mouseY, Layout layout) {
/* 190 */     List<String> profiles = OfflineProfileStore.profiles();
/* 191 */     int maxOffset = Math.max(0, profiles.size() - layout.maxRows);
/* 192 */     this.scrollOffset = Math.max(0, Math.min(this.scrollOffset, maxOffset));
/* 193 */     int end = Math.min(profiles.size(), this.scrollOffset + layout.maxRows);
/* 194 */     class_320 user = class_310.method_1551().method_1548();
/*     */     
/* 196 */     for (int i = this.scrollOffset; i < end; i++) {
/* 197 */       String name = profiles.get(i);
/* 198 */       int rowY = layout.listY + (i - this.scrollOffset) * layout.rowHeight;
/*     */       
/* 200 */       boolean active = (user != null && user.method_1674().isEmpty() && user.method_1676().equalsIgnoreCase(name));
/* 201 */       drawProfileRow(graphics, mouseX, mouseY, layout, name, rowY, active);
/*     */     } 
/* 203 */     if (profiles.isEmpty()) {
/* 204 */       graphics.method_25300((class_310.method_1551()).field_1772, "Nenhuma conta salva", current.field_22789 / 2, layout.listY + 12, -4017452);
/*     */     }
/*     */ 
/*     */     
/* 208 */     int statusY = layout.footerY - (OfflineProfileStore.hasPreviousSession() ? 42 : 15);
/* 209 */     if (profiles.size() > layout.maxRows) {
/* 210 */       String page = "" + this.scrollOffset + 1 + "–" + this.scrollOffset + 1 + "/" + end;
/* 211 */       graphics.method_25300((class_310.method_1551()).field_1772, page, current.field_22789 / 2, statusY, -4017452);
/*     */     }
/* 213 */     else if (!this.status.isEmpty()) {
/* 214 */       graphics.method_25300((class_310.method_1551()).field_1772, this.status, current.field_22789 / 2, statusY, this.statusColor);
/*     */     } 
/*     */ 
/*     */     
/* 218 */     drawMainFooter(graphics, mouseX, mouseY, layout);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawProfileRow(class_332 graphics, int mouseX, int mouseY, Layout layout, String name, int rowY, boolean active) {
/* 223 */     int rowX = layout.x + 9;
/* 224 */     int rowWidth = layout.width - 18;
/* 225 */     glassFill(graphics, rowX, rowY, rowWidth, 22, VisualTheme.rowBackground());
/* 226 */     if (active) graphics.method_25294(rowX, rowY, rowX + 2, rowY + 22, -9051227);
/*     */     
/* 228 */     int headX = rowX + 4;
/* 229 */     drawHead(graphics, name, headX, rowY + 2, 18);
/* 230 */     int removeX = layout.x + layout.width - 34;
/* 231 */     int loginX = removeX - 51;
/* 232 */     int nameX = headX + 24;
/* 233 */     int availableNameWidth = Math.max(30, loginX - nameX - 6);
/* 234 */     String shownName = truncate(name, availableNameWidth);
/* 235 */     graphics.method_25303((class_310.method_1551()).field_1772, shownName, nameX, rowY + 7, 
/* 236 */         active ? -9051227 : -1);
/* 237 */     if (active) graphics.method_25294(nameX - 6, rowY + 10, nameX - 3, rowY + 13, -9051227);
/*     */     
/* 239 */     drawButton(graphics, mouseX, mouseY, loginX, rowY + 2, 47, 18, "Usar", -9051227);
/* 240 */     drawButton(graphics, mouseX, mouseY, removeX, rowY + 2, 22, 18, "−", -34953);
/*     */   }
/*     */   
/*     */   private void renderCreate(class_332 graphics, class_437 current, int mouseX, int mouseY, Layout layout) {
/* 244 */     int fieldX = layout.x + 18;
/* 245 */     int fieldY = layout.y + 76;
/* 246 */     int fieldWidth = layout.width - 36;
/* 247 */     graphics.method_25300((class_310.method_1551()).field_1772, "Nome da conta", current.field_22789 / 2, layout.y + 47, -4017452);
/*     */     
/* 249 */     glassFill(graphics, fieldX, fieldY, fieldWidth, 24, VisualTheme.rowBackground());
/* 250 */     graphics.method_25294(fieldX, fieldY, fieldX + fieldWidth, fieldY + 1, 
/* 251 */         this.inputFocused ? VisualTheme.accent() : VisualTheme.borderColor());
/* 252 */     String shown = this.input.isEmpty() ? "Toque para digitar" : this.input;
/* 253 */     int textColor = this.input.isEmpty() ? -4017452 : -1;
/* 254 */     if (this.inputFocused && System.currentTimeMillis() / 500L % 2L == 0L) shown = shown + "_"; 
/* 255 */     graphics.method_25303((class_310.method_1551()).field_1772, shown, fieldX + 7, fieldY + 8, textColor);
/*     */     
/* 257 */     if (!this.status.isEmpty()) graphics.method_25300((class_310.method_1551()).field_1772, this.status, current.field_22789 / 2, layout.footerY - 15, this.statusColor);
/*     */     
/* 259 */     int buttonWidth = 100;
/* 260 */     int gap = 8;
/* 261 */     int startX = current.field_22789 / 2 - (buttonWidth * 2 + gap) / 2;
/* 262 */     drawButton(graphics, mouseX, mouseY, startX, layout.footerY, buttonWidth, 22, "Confirmar", -9051227);
/*     */     
/* 264 */     drawButton(graphics, mouseX, mouseY, startX + buttonWidth + gap, layout.footerY, buttonWidth, 22, "Cancelar", -34953);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderHistory(class_332 graphics, class_437 current, int mouseX, int mouseY, Layout layout) {
/* 269 */     List<OfflineProfileStore.AccountHistoryEntry> history = OfflineProfileStore.history();
/* 270 */     int maxOffset = Math.max(0, history.size() - layout.maxRows);
/* 271 */     this.historyScrollOffset = Math.max(0, Math.min(this.historyScrollOffset, maxOffset));
/* 272 */     int end = Math.min(history.size(), this.historyScrollOffset + layout.maxRows);
/*     */     
/* 274 */     for (int i = this.historyScrollOffset; i < end; i++) {
/* 275 */       OfflineProfileStore.AccountHistoryEntry entry = history.get(i);
/* 276 */       int rowY = layout.listY + (i - this.historyScrollOffset) * layout.rowHeight;
/* 277 */       int rowX = layout.x + 9;
/* 278 */       glassFill(graphics, rowX, rowY, layout.x + layout.width - 9 - rowX, 22, 
/* 279 */           VisualTheme.rowBackground());
/* 280 */       drawHead(graphics, entry.name(), rowX + 4, rowY + 2, 18);
/*     */       
/* 282 */       String date = (entry.createdAtMillis() <= 0L) ? "—" : HISTORY_DATE.format(Instant.ofEpochMilli(entry.createdAtMillis())
/* 283 */           .atZone(ZoneId.systemDefault()));
/* 284 */       int dateX = layout.x + layout.width - 17 - (class_310.method_1551()).field_1772.method_1727(date);
/* 285 */       int nameX = rowX + 30;
/* 286 */       int maxNameWidth = Math.max(24, dateX - nameX - 8);
/* 287 */       graphics.method_25303((class_310.method_1551()).field_1772, truncate(entry.name(), maxNameWidth), nameX, rowY + 7, -1);
/*     */       
/* 289 */       graphics.method_25303((class_310.method_1551()).field_1772, date, dateX, rowY + 7, -4017452);
/*     */     } 
/* 291 */     if (history.isEmpty()) {
/* 292 */       graphics.method_25300((class_310.method_1551()).field_1772, "Histórico vazio", current.field_22789 / 2, layout.listY + 12, -4017452);
/*     */     }
/*     */     
/* 295 */     if (history.size() > layout.maxRows) {
/* 296 */       String page = "" + this.historyScrollOffset + 1 + "–" + this.historyScrollOffset + 1 + "/" + end;
/* 297 */       graphics.method_25300((class_310.method_1551()).field_1772, page, current.field_22789 / 2, layout.footerY - 15, -4017452);
/*     */     }
/* 299 */     else if (!this.status.isEmpty()) {
/* 300 */       graphics.method_25300((class_310.method_1551()).field_1772, this.status, current.field_22789 / 2, layout.footerY - 15, this.statusColor);
/*     */     } 
/*     */ 
/*     */     
/* 304 */     int buttonWidth = 104;
/* 305 */     int gap = 8;
/* 306 */     int startX = current.field_22789 / 2 - (buttonWidth * 2 + gap) / 2;
/* 307 */     drawButton(graphics, mouseX, mouseY, startX, layout.footerY, buttonWidth, 22, "Voltar", 
/* 308 */         VisualTheme.accent());
/* 309 */     drawButton(graphics, mouseX, mouseY, startX + buttonWidth + gap, layout.footerY, buttonWidth, 22, 
/* 310 */         this.confirmClear ? "Confirmar" : "Apagar salvos", 
/* 311 */         this.confirmClear ? -34953 : VisualTheme.accent());
/*     */   }
/*     */   
/*     */   private void drawMainFooter(class_332 graphics, int mouseX, int mouseY, Layout layout) {
/* 315 */     boolean canRestore = OfflineProfileStore.hasPreviousSession();
/* 316 */     int buttonWidth = 100;
/* 317 */     int gap = 8;
/* 318 */     int startX = layout.x + (layout.width - buttonWidth * 2 + gap) / 2;
/* 319 */     drawButton(graphics, mouseX, mouseY, startX, layout.footerY, buttonWidth, 22, "Criar", 
/* 320 */         VisualTheme.accent());
/* 321 */     drawButton(graphics, mouseX, mouseY, startX + buttonWidth + gap, layout.footerY, buttonWidth, 22, "Histórico", 
/* 322 */         VisualTheme.accent());
/* 323 */     if (canRestore) {
/* 324 */       int restoreWidth = Math.min(150, layout.width - 36);
/* 325 */       drawButton(graphics, mouseX, mouseY, layout.x + (layout.width - restoreWidth) / 2, layout.footerY - 25, restoreWidth, 20, "Restaurar conta", -9051227);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void click(double mouseX, double mouseY, class_437 current) {
/* 331 */     Layout layout = layout(current);
/* 332 */     if (!inside(mouseX, mouseY, layout.x, layout.y, layout.width, layout.height)) {
/* 333 */       this.open = false;
/* 334 */       this.confirmClear = false;
/* 335 */       this.showHistory = false;
/* 336 */       closeInput(current);
/*     */       return;
/*     */     } 
/* 339 */     if (inside(mouseX, mouseY, layout.closeX, layout.y + 6, 18, 18)) {
/* 340 */       this.open = false;
/* 341 */       this.showHistory = false;
/* 342 */       closeInput(current);
/*     */       
/*     */       return;
/*     */     } 
/* 346 */     this.inputFocused = false;
/* 347 */     if (this.nameField != null) this.nameField.method_25365(false); 
/* 348 */     current.method_25395(null);
/*     */     
/* 350 */     if (this.creating) {
/* 351 */       clickCreate(mouseX, mouseY, current, layout);
/*     */       return;
/*     */     } 
/* 354 */     if (this.showHistory) {
/* 355 */       clickHistory(mouseX, mouseY, current, layout);
/*     */       
/*     */       return;
/*     */     } 
/* 359 */     boolean canRestore = OfflineProfileStore.hasPreviousSession();
/* 360 */     int buttonWidth = 100;
/* 361 */     int gap = 8;
/* 362 */     int startX = layout.x + (layout.width - buttonWidth * 2 + gap) / 2;
/* 363 */     if (inside(mouseX, mouseY, startX, layout.footerY, buttonWidth, 22)) {
/* 364 */       beginCreate(current);
/*     */       return;
/*     */     } 
/* 367 */     int historyX = startX + buttonWidth + gap;
/* 368 */     if (inside(mouseX, mouseY, historyX, layout.footerY, buttonWidth, 22)) {
/* 369 */       this.showHistory = true;
/* 370 */       this.historyScrollOffset = 0;
/* 371 */       this.confirmClear = false;
/* 372 */       this.status = "";
/*     */       return;
/*     */     } 
/* 375 */     int restoreWidth = Math.min(150, layout.width - 36);
/* 376 */     int restoreX = layout.x + (layout.width - restoreWidth) / 2;
/* 377 */     if (canRestore && inside(mouseX, mouseY, restoreX, layout.footerY - 25, restoreWidth, 20)) {
/*     */       
/* 379 */       if (OfflineProfileStore.restorePreviousSession(class_310.method_1551()))
/* 380 */       { setStatus("Sessão restaurada", -9051227); }
/* 381 */       else { setStatus("Falhou", -34953); }
/*     */       
/*     */       return;
/*     */     } 
/* 385 */     List<String> profiles = OfflineProfileStore.profiles();
/* 386 */     int end = Math.min(profiles.size(), this.scrollOffset + layout.maxRows);
/* 387 */     for (int i = this.scrollOffset; i < end; i++) {
/* 388 */       int rowY = layout.listY + (i - this.scrollOffset) * layout.rowHeight;
/* 389 */       int removeX = layout.x + layout.width - 34;
/* 390 */       int loginX = removeX - 51;
/* 391 */       if (inside(mouseX, mouseY, removeX, rowY + 2, 22, 18)) {
/* 392 */         OfflineProfileStore.remove(profiles.get(i));
/* 393 */         setStatus("Removida", -10166);
/*     */         return;
/*     */       } 
/* 396 */       if (inside(mouseX, mouseY, layout.x + 9, rowY, loginX - layout.x + 9, 22) || 
/*     */         
/* 398 */         inside(mouseX, mouseY, loginX, rowY + 2, 47, 18)) {
/* 399 */         String name = profiles.get(i);
/* 400 */         boolean activated = OfflineProfileStore.activate(class_310.method_1551(), name);
/* 401 */         setStatus(activated ? ("Ativa · " + name) : "Falhou", activated ? -9051227 : -34953);
/* 402 */         if (activated) this.scrollOffset = 0; 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void clickCreate(double mouseX, double mouseY, class_437 current, Layout layout) {
/* 409 */     int fieldX = layout.x + 18;
/* 410 */     int fieldY = layout.y + 76;
/* 411 */     int fieldWidth = layout.width - 36;
/* 412 */     if (inside(mouseX, mouseY, fieldX, fieldY, fieldWidth, 24)) {
/* 413 */       focusNameField(current);
/*     */       return;
/*     */     } 
/* 416 */     int buttonWidth = 100;
/* 417 */     int gap = 8;
/* 418 */     int startX = current.field_22789 / 2 - (buttonWidth * 2 + gap) / 2;
/* 419 */     if (inside(mouseX, mouseY, startX, layout.footerY, buttonWidth, 22)) {
/* 420 */       createOrActivate();
/* 421 */     } else if (inside(mouseX, mouseY, startX + buttonWidth + gap, layout.footerY, buttonWidth, 22)) {
/*     */       
/* 423 */       closeInput(current);
/* 424 */       this.status = "";
/*     */     } 
/*     */   }
/*     */   
/*     */   private void clickHistory(double mouseX, double mouseY, class_437 current, Layout layout) {
/* 429 */     int buttonWidth = 104;
/* 430 */     int gap = 8;
/* 431 */     int startX = current.field_22789 / 2 - (buttonWidth * 2 + gap) / 2;
/* 432 */     if (inside(mouseX, mouseY, startX, layout.footerY, buttonWidth, 22)) {
/* 433 */       this.showHistory = false;
/* 434 */       this.historyScrollOffset = 0;
/* 435 */       this.confirmClear = false;
/* 436 */       this.status = "";
/* 437 */     } else if (inside(mouseX, mouseY, startX + buttonWidth + gap, layout.footerY, buttonWidth, 22)) {
/*     */       
/* 439 */       if (OfflineProfileStore.profiles().isEmpty()) {
/* 440 */         this.confirmClear = false;
/* 441 */         setStatus("Lista vazia", -4017452);
/* 442 */       } else if (this.confirmClear) {
/* 443 */         OfflineProfileStore.clearAll();
/* 444 */         this.confirmClear = false;
/* 445 */         this.scrollOffset = 0;
/* 446 */         setStatus("Perfis apagados", -10166);
/*     */       } else {
/* 448 */         this.confirmClear = true;
/* 449 */         setStatus("Clique novamente", -34953);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void beginCreate(class_437 current) {
/* 455 */     this.creating = true;
/* 456 */     this.input = "";
/* 457 */     this.status = "";
/* 458 */     this.inputFocused = false;
/* 459 */     this.confirmClear = false;
/* 460 */     if (this.nameField != null) {
/* 461 */       this.nameField.method_1852("");
/* 462 */       this.nameField.method_1862(true);
/* 463 */       this.nameField.field_22763 = true;
/* 464 */       this.nameField.method_25365(false);
/*     */     } 
/* 466 */     current.method_25395(null);
/*     */   }
/*     */   
/*     */   private void focusNameField(class_437 current) {
/* 470 */     this.inputFocused = true;
/* 471 */     if (this.nameField != null) {
/* 472 */       this.nameField.method_1862(true);
/* 473 */       this.nameField.field_22763 = true;
/* 474 */       current.method_25395((class_364)this.nameField);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean allowMouseClick(class_437 current, class_11909 event) {
/* 479 */     if (!this.open) return true; 
/* 480 */     if (event.method_74245() != 0) return false; 
/* 481 */     Layout layout = layout(current);
/* 482 */     if (this.creating && inside(event.comp_4798(), event.comp_4799(), layout.x + 18, layout.y + 76, layout.width - 36, 24)) {
/*     */       
/* 484 */       focusNameField(current);
/* 485 */       if (this.nameField != null) this.nameField.method_25402(event, false); 
/* 486 */       return false;
/*     */     } 
/* 488 */     click(event.comp_4798(), event.comp_4799(), current);
/* 489 */     return false;
/*     */   }
/*     */   
/*     */   private void createOrActivate() {
/* 493 */     String name = this.input.trim();
/* 494 */     if (!OfflineProfileStore.isValidName(name)) {
/* 495 */       setStatus("Nome inválido", -34953);
/*     */       
/*     */       return;
/*     */     } 
/* 499 */     boolean alreadySaved = OfflineProfileStore.profiles().stream().anyMatch(profile -> profile.equalsIgnoreCase(name));
/* 500 */     if (!alreadySaved && !OfflineProfileStore.add(name)) {
/* 501 */       setStatus("Falhou", -34953);
/*     */       return;
/*     */     } 
/* 504 */     if (OfflineProfileStore.activate(class_310.method_1551(), name)) {
/* 505 */       this.input = "";
/* 506 */       if (this.nameField != null) this.nameField.method_1852(""); 
/* 507 */       this.creating = false;
/* 508 */       closeInput((class_310.method_1551()).field_1755);
/* 509 */       setStatus("Ativa · " + name, -9051227);
/* 510 */       this.scrollOffset = 0;
/*     */     } else {
/* 512 */       setStatus("Falhou", -34953);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean keyPressed(class_11908 event, class_437 current) {
/* 517 */     int key = event.comp_4795();
/* 518 */     if (key == 256) {
/* 519 */       if (this.creating) {
/* 520 */         closeInput(current);
/* 521 */         this.status = "";
/* 522 */         return false;
/*     */       } 
/* 524 */       if (this.showHistory) {
/* 525 */         this.showHistory = false;
/* 526 */         this.historyScrollOffset = 0;
/* 527 */         this.confirmClear = false;
/* 528 */         this.status = "";
/* 529 */         return false;
/*     */       } 
/* 531 */       this.open = false;
/* 532 */       closeInput(current);
/* 533 */       return false;
/*     */     } 
/* 535 */     if (!this.inputFocused) return false; 
/* 536 */     if (key == 257 || key == 335) {
/* 537 */       createOrActivate();
/* 538 */       return false;
/*     */     } 
/*     */     
/* 541 */     return true;
/*     */   }
/*     */   
/*     */   private void closeInput(class_437 current) {
/* 545 */     this.creating = false;
/* 546 */     this.inputFocused = false;
/* 547 */     if (this.nameField != null) {
/* 548 */       this.nameField.method_25365(false);
/* 549 */       this.nameField.method_1862(false);
/* 550 */       this.nameField.field_22763 = false;
/*     */     } 
/* 552 */     if (current != null) current.method_25395(null); 
/*     */   }
/*     */   
/*     */   private void drawHead(class_332 graphics, String name, int x, int y, int size) {
/* 556 */     for (int py = 0; py < HEAD_PIXELS.length; py++) {
/* 557 */       String row = HEAD_PIXELS[py];
/* 558 */       for (int px = 0; px < row.length(); px++) {
/* 559 */         int color = HEAD_PALETTE[Character.digit(row.charAt(px), 16)];
/* 560 */         int left = x + px * size / row.length();
/* 561 */         int top = y + py * size / HEAD_PIXELS.length;
/* 562 */         int right = x + (px + 1) * size / row.length();
/* 563 */         int bottom = y + (py + 1) * size / HEAD_PIXELS.length;
/* 564 */         graphics.method_25294(left, top, right, bottom, color);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawButton(class_332 graphics, int mouseX, int mouseY, int x, int y, int width, int height, String label, int accent) {
/* 571 */     boolean hover = inside(mouseX, mouseY, x, y, width, height);
/* 572 */     glassFill(graphics, x, y, width, height, 
/* 573 */         hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 574 */     glassFrame(graphics, x, y, width, height, VisualTheme.borderColor());
/* 575 */     graphics.method_25294(x + 3, y + 1, x + width - 3, y + 2, accent);
/* 576 */     graphics.method_25300((class_310.method_1551()).field_1772, label, x + width / 2, y + (height - 9) / 2, accent);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void glassFill(class_332 graphics, int x, int y, int width, int height, int color) {
/* 581 */     if (width < 5 || height < 5) {
/* 582 */       graphics.method_25294(x, y, x + width, y + height, color);
/*     */       return;
/*     */     } 
/* 585 */     graphics.method_25294(x + 2, y, x + width - 2, y + height, color);
/* 586 */     graphics.method_25294(x + 1, y + 1, x + width - 1, y + height - 1, color);
/* 587 */     graphics.method_25294(x, y + 2, x + width, y + height - 2, color);
/*     */   }
/*     */   
/*     */   private static void glassFrame(class_332 graphics, int x, int y, int width, int height, int color) {
/* 591 */     if (width < 5 || height < 5) {
/* 592 */       graphics.method_25294(x, y, x + width, y + height, color);
/*     */       return;
/*     */     } 
/* 595 */     graphics.method_25294(x + 2, y, x + width - 2, y + 1, color);
/* 596 */     graphics.method_25294(x + 1, y + 1, x + width - 1, y + 2, color);
/* 597 */     graphics.method_25294(x, y + 2, x + 1, y + height - 2, color);
/* 598 */     graphics.method_25294(x + width - 1, y + 2, x + width, y + height - 2, color);
/* 599 */     graphics.method_25294(x + 1, y + height - 2, x + width - 1, y + height - 1, color);
/* 600 */     graphics.method_25294(x + 2, y + height - 1, x + width - 2, y + height, color);
/*     */   }
/*     */   
/*     */   private String truncate(String text, int maxWidth) {
/* 604 */     class_327 font = (class_310.method_1551()).field_1772;
/* 605 */     if (font.method_1727(text) <= maxWidth) return text; 
/* 606 */     String shortened = text;
/* 607 */     while (!shortened.isEmpty() && font.method_1727(shortened + "…") > maxWidth) {
/* 608 */       shortened = shortened.substring(0, shortened.length() - 1);
/*     */     }
/* 610 */     return shortened + "…";
/*     */   }
/*     */   
/*     */   private Layout layout(class_437 current) {
/* 614 */     return layout(current, current.field_22789, current.field_22790);
/*     */   }
/*     */   
/*     */   private Layout layout(class_437 current, int screenWidth, int screenHeight) {
/* 618 */     int width = Math.min(360, Math.max(260, screenWidth - 16));
/* 619 */     int height = Math.min(340, Math.max(220, screenHeight - 16));
/* 620 */     int x = (screenWidth - width) / 2;
/* 621 */     int y = (screenHeight - height) / 2;
/* 622 */     int listY = y + 38;
/* 623 */     int footerY = y + height - 30;
/* 624 */     int footerSpace = OfflineProfileStore.hasPreviousSession() ? 52 : 25;
/* 625 */     int maxRows = Math.max(1, Math.min(8, (footerY - listY - footerSpace) / 23));
/* 626 */     return new Layout(x, y, width, height, listY, 23, maxRows, footerY, x + width - 26);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setStatus(String message, int color) {
/* 631 */     this.status = message;
/* 632 */     this.statusColor = color;
/*     */   }
/*     */   
/*     */   private static boolean inside(double x, double y, int left, int top, int width, int height) {
/* 636 */     return (x >= left && y >= top && x < (left + width) && y < (top + height));
/*     */   }
/*     */   private static final class Layout extends Record { private final int x; private final int y; private final int width; private final int height; private final int listY; private final int rowHeight; private final int maxRows; private final int footerY; private final int closeX;
/* 639 */     private Layout(int x, int y, int width, int height, int listY, int rowHeight, int maxRows, int footerY, int closeX) { this.x = x; this.y = y; this.width = width; this.height = height; this.listY = listY; this.rowHeight = rowHeight; this.maxRows = maxRows; this.footerY = footerY; this.closeX = closeX; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/OfflineAccountsOverlay$Layout;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #639	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 639 */       //   0	7	0	this	Lcom/meleclient/OfflineAccountsOverlay$Layout; } public int x() { return this.x; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/OfflineAccountsOverlay$Layout;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #639	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/OfflineAccountsOverlay$Layout; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/OfflineAccountsOverlay$Layout;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #639	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/OfflineAccountsOverlay$Layout;
/* 639 */       //   0	8	1	o	Ljava/lang/Object; } public int y() { return this.y; } public int width() { return this.width; } public int height() { return this.height; } public int listY() { return this.listY; } public int rowHeight() { return this.rowHeight; } public int maxRows() { return this.maxRows; } public int footerY() { return this.footerY; } public int closeX() { return this.closeX; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\OfflineAccountsOverlay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */