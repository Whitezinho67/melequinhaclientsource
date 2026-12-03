/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_11909;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_3675;
/*     */ import net.minecraft.class_437;
/*     */ 
/*     */ 
/*     */ public final class MlgMenuScreen
/*     */   extends class_437
/*     */ {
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
/*     */   private static final int ROW_H = 27;
/*  29 */   private static final List<Feature> MLG_FEATURES = List.of(Features.WATER_MLG, Features.BOAT_MLG, Features.SLIME_MLG, Features.COBWEB_MLG, Features.WIND_CHARGE_MLG);
/*     */   
/*     */   private final class_437 parent;
/*     */   private Feature waitingKey;
/*     */   private int panelX;
/*     */   private int panelY;
/*     */   private int panelW;
/*     */   private int panelH;
/*     */   
/*     */   public MlgMenuScreen(class_437 parent) {
/*  39 */     super((class_2561)class_2561.method_43470("Meleclient | MLGs"));
/*  40 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  45 */     return false;
/*     */   }
/*     */   
/*     */   private void layout() {
/*  49 */     this.panelW = Math.min(500, Math.max(300, this.field_22789 - 24));
/*  50 */     this.panelH = Math.min(260, 62 + MLG_FEATURES.size() * 27 + 24);
/*  51 */     this.panelX = Math.max(8, (this.field_22789 - this.panelW) / 2);
/*  52 */     this.panelY = Math.max(8, (this.field_22790 - this.panelH) / 2);
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  56 */     g.method_25294(x, y, x + w, y + 1, color);
/*  57 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  58 */     g.method_25294(x, y, x + 1, y + h, color);
/*  59 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  63 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  67 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  68 */     int end = text.length();
/*  69 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  70 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/*  75 */     layout();
/*  76 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/*  77 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/*  78 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 23, 
/*  79 */         VisualTheme.headerBackground());
/*  80 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/*  81 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/*  82 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 7);
/*  83 */     g.method_25303(this.field_22793, "MLGs  /  QUEDAS", this.panelX + 27, this.panelY + 9, VisualTheme.accent());
/*  84 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 18, this.panelY + 8, VisualTheme.accent());
/*  85 */     g.method_25303(this.field_22793, fit("Auto: hotbar; Manual: item na mão + mirar para baixo · alcance: 98 blocos.", this.panelW - 20), this.panelX + 10, this.panelY + 26, -3091752);
/*     */ 
/*     */     
/*  88 */     int nameW = Math.max(90, this.panelW - 206);
/*  89 */     int modeX = this.panelX + 10 + nameW + 6;
/*  90 */     int keyX = modeX + 82;
/*  91 */     int keyW = Math.max(48, this.panelX + this.panelW - 10 - keyX);
/*  92 */     int startY = this.panelY + 44;
/*  93 */     for (int i = 0; i < MLG_FEATURES.size(); i++) {
/*  94 */       Feature feature = MLG_FEATURES.get(i);
/*  95 */       int y = startY + i * 27;
/*  96 */       boolean hover = inside(mouseX, mouseY, this.panelX + 7, y, this.panelW - 14, 25);
/*  97 */       g.method_25294(this.panelX + 7, y, this.panelX + this.panelW - 7, y + 27 - 2, 
/*  98 */           hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/*  99 */       if (feature.enabled) g.method_25294(this.panelX + 7, y, this.panelX + 9, y + 27 - 2, -9051227);
/*     */       
/* 101 */       String status = feature.enabled ? "LIGADO" : "DESLIGADO";
/* 102 */       g.method_25303(this.field_22793, fit(feature.name + "  ·  " + feature.name, nameW), this.panelX + 12, y + 8, 
/* 103 */           feature.enabled ? -1 : -3091752);
/*     */       
/* 105 */       int modeW = 76;
/* 106 */       g.method_25294(modeX, y + 4, modeX + modeW, y + 27 - 6, VisualTheme.rowBackground());
/* 107 */       frame(g, modeX, y + 4, modeW, 17, VisualTheme.borderColor());
/* 108 */       String mode = feature.modeName().toUpperCase();
/* 109 */       g.method_25303(this.field_22793, mode, modeX + (modeW - this.field_22793.method_1727(mode)) / 2, y + 8, 
/* 110 */           VisualTheme.accent());
/*     */ 
/*     */       
/* 113 */       String bind = (feature.key == null || feature.key.method_1415()) ? "SEM BIND" : feature.key.method_16007().getString();
/* 114 */       bind = fit((this.waitingKey == feature) ? "APERTE TECLA" : bind, keyW - 6);
/* 115 */       g.method_25294(keyX, y + 4, keyX + keyW, y + 27 - 6, -718727116);
/* 116 */       frame(g, keyX, y + 4, keyW, 17, 
/* 117 */           (this.waitingKey == feature) ? VisualTheme.accent() : VisualTheme.borderColor());
/* 118 */       g.method_25303(this.field_22793, bind, keyX + (keyW - this.field_22793.method_1727(bind)) / 2, y + 8, 
/* 119 */           (this.waitingKey == feature) ? VisualTheme.accent() : -3091752);
/*     */     } 
/*     */     
/* 122 */     int footerY = this.panelY + this.panelH - 14;
/* 123 */     g.method_25303(this.field_22793, (this.waitingKey == null) ? 
/* 124 */         "Esquerdo: ligar/desligar ou mudar modo  ·  ESC: voltar" : 
/* 125 */         "Aperte uma tecla  ·  ESC remove o bind", this.panelX + 10, footerY + 3, 
/* 126 */         (this.waitingKey == null) ? -3091752 : -10166);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 131 */     layout();
/* 132 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 133 */     if (event.method_74245() == 0 && inside(mx, my, this.panelX + this.panelW - 23, this.panelY + 3, 18, 18)) {
/* 134 */       class_310.method_1551().method_1507(this.parent);
/* 135 */       return true;
/*     */     } 
/*     */     
/* 138 */     int nameW = Math.max(90, this.panelW - 206);
/* 139 */     int modeX = this.panelX + 10 + nameW + 6;
/* 140 */     int keyX = modeX + 82;
/* 141 */     int keyW = Math.max(48, this.panelX + this.panelW - 10 - keyX);
/* 142 */     int startY = this.panelY + 44;
/* 143 */     for (int i = 0; i < MLG_FEATURES.size(); ) {
/* 144 */       int y = startY + i * 27;
/* 145 */       if (!inside(mx, my, this.panelX + 7, y, this.panelW - 14, 25)) { i++; continue; }
/* 146 */        Feature feature = MLG_FEATURES.get(i);
/* 147 */       if (event.method_74245() == 1 || (event
/* 148 */         .method_74245() == 0 && mx >= modeX && mx < keyX)) {
/* 149 */         feature.toggleMode();
/* 150 */       } else if (event.method_74245() == 0 && mx >= keyX && mx < (keyX + keyW)) {
/* 151 */         if (feature.key != null) this.waitingKey = feature; 
/* 152 */       } else if (event.method_74245() == 0) {
/* 153 */         feature.toggle();
/*     */       } 
/* 155 */       return true;
/*     */     } 
/* 157 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 162 */     if (this.waitingKey != null) {
/* 163 */       class_304 key = this.waitingKey.key;
/* 164 */       if (key != null) {
/* 165 */         int code = event.comp_4795();
/* 166 */         key.method_1422((code == 256) ? 
/* 167 */             class_3675.field_16237 : class_3675.class_307.field_1668.method_1447(code));
/* 168 */         class_304.method_1426();
/* 169 */         (class_310.method_1551()).field_1690.method_1640();
/*     */       } 
/* 171 */       this.waitingKey = null;
/* 172 */       return true;
/*     */     } 
/* 174 */     if (event.comp_4795() == 256 || event.comp_4795() == 261) {
/* 175 */       class_310.method_1551().method_1507(this.parent);
/* 176 */       return true;
/*     */     } 
/* 178 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 183 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\MlgMenuScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */