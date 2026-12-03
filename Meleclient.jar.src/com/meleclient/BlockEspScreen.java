/*     */ package com.meleclient;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_11908;
/*     */ import net.minecraft.class_11909;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ 
/*     */ public final class BlockEspScreen extends class_437 {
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
/*     */   private static final int ROW_H = 20;
/*  32 */   private static final List<BlockEntry> BLOCKS = BlockEsp.allBlocks().stream()
/*  33 */     .map(BlockEntry::new)
/*  34 */     .sorted(Comparator.comparing(BlockEntry::name, String.CASE_INSENSITIVE_ORDER)
/*  35 */       .thenComparing(BlockEntry::id))
/*  36 */     .toList();
/*     */   
/*     */   private final class_437 parent;
/*     */   private class_342 searchBox;
/*     */   private int panelX;
/*     */   
/*     */   public BlockEspScreen(class_437 parent) {
/*  43 */     super((class_2561)class_2561.method_43470("Meleclient | Block ESP"));
/*  44 */     this.parent = parent;
/*     */   }
/*     */   private int panelY; private int panelW; private int panelH; private int scroll;
/*     */   
/*     */   protected void method_25426() {
/*  49 */     layout();
/*  50 */     this
/*  51 */       .searchBox = new class_342(this.field_22793, this.panelX + 8, this.panelY + 27, this.panelW - 16, 18, (class_2561)class_2561.method_43470("Buscar bloco"));
/*  52 */     this.searchBox.method_47404((class_2561)class_2561.method_43470("Buscar bloco pelo nome ou ID..."));
/*  53 */     this.searchBox.method_1880(64);
/*  54 */     this.searchBox.method_1858(true);
/*  55 */     this.searchBox.method_1868(-1);
/*  56 */     method_37063((class_364)this.searchBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25421() {
/*  61 */     return false;
/*     */   }
/*     */   
/*     */   private void layout() {
/*  65 */     this.panelW = Math.min(340, Math.max(1, this.field_22789 - 16));
/*  66 */     this.panelH = Math.min(440, Math.max(1, this.field_22790 - 16));
/*  67 */     this.panelX = (this.field_22789 - this.panelW) / 2;
/*  68 */     this.panelY = (this.field_22790 - this.panelH) / 2;
/*     */   }
/*     */   
/*  71 */   private int listTop() { return this.panelY + 84; }
/*  72 */   private int listBottom() { return this.panelY + this.panelH - 21; }
/*  73 */   private int visibleRows() { return Math.max(1, (listBottom() - listTop()) / 20); }
/*  74 */   private int colorRowY() { return this.panelY + 49; } private int colorStartX() {
/*  75 */     return this.panelX + 74;
/*     */   }
/*     */   private static boolean inside(double mx, double my, int x, int y, int w, int h) {
/*  78 */     return (mx >= x && mx < (x + w) && my >= y && my < (y + h));
/*     */   }
/*     */   
/*     */   private static void frame(class_332 g, int x, int y, int w, int h, int color) {
/*  82 */     g.method_25294(x, y, x + w, y + 1, color);
/*  83 */     g.method_25294(x, y + h - 1, x + w, y + h, color);
/*  84 */     g.method_25294(x, y, x + 1, y + h, color);
/*  85 */     g.method_25294(x + w - 1, y, x + w, y + h, color);
/*     */   }
/*     */   
/*     */   private String fit(String text, int maxWidth) {
/*  89 */     if (this.field_22793.method_1727(text) <= maxWidth) return text; 
/*  90 */     int end = text.length();
/*  91 */     for (; end > 0 && this.field_22793.method_1727(text.substring(0, end) + "…") > maxWidth; end--);
/*  92 */     return (end == 0) ? "…" : (text.substring(0, end) + "…");
/*     */   }
/*     */   
/*     */   private List<BlockEntry> filteredBlocks() {
/*  96 */     String query = (this.searchBox == null) ? "" : this.searchBox.method_1882().trim().toLowerCase(Locale.ROOT);
/*  97 */     return BLOCKS.stream().filter(entry -> (query.isEmpty() || entry.nameLower.contains(query) || entry.idLower.contains(query)))
/*     */       
/*  99 */       .sorted(Comparator.comparing(entry -> Boolean.valueOf(!BlockEsp.isSelected(entry.block)))
/* 100 */         .thenComparing(BlockEntry::name, String.CASE_INSENSITIVE_ORDER)
/* 101 */         .thenComparing(BlockEntry::id))
/* 102 */       .toList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 g, int mouseX, int mouseY, float delta) {
/* 107 */     layout();
/* 108 */     g.method_25294(0, 0, this.field_22789, this.field_22790, 369098752);
/* 109 */     g.method_25294(this.panelX, this.panelY, this.panelX + this.panelW, this.panelY + this.panelH, VisualTheme.panelBackground());
/* 110 */     g.method_25294(this.panelX + 1, this.panelY + 3, this.panelX + this.panelW - 1, this.panelY + 23, 
/* 111 */         VisualTheme.headerBackground());
/* 112 */     frame(g, this.panelX, this.panelY, this.panelW, this.panelH, VisualTheme.borderColor());
/* 113 */     g.method_25294(this.panelX, this.panelY + 1, this.panelX + this.panelW, this.panelY + 3, VisualTheme.accent());
/* 114 */     MeleMenuScreen.drawMiniClown(g, this.panelX + 8, this.panelY + 6);
/* 115 */     g.method_25303(this.field_22793, "BLOCK ESP  /  BLOCOS", this.panelX + 25, this.panelY + 8, VisualTheme.accent());
/* 116 */     g.method_25303(this.field_22793, "×", this.panelX + this.panelW - 15, this.panelY + 7, VisualTheme.accent());
/* 117 */     g.method_25303(this.field_22793, "COR", this.panelX + 8, colorRowY() + 4, VisualTheme.accent());
/*     */     
/* 119 */     int swatchSize = 12;
/* 120 */     int swatchGap = Math.max(2, Math.min(6, (this.panelW - 100 - BlockEsp.colorCount() * swatchSize) / 
/* 121 */           Math.max(1, BlockEsp.colorCount() - 1)));
/* 122 */     for (int i = 0; i < BlockEsp.colorCount(); i++) {
/* 123 */       int x = colorStartX() + i * (swatchSize + swatchGap);
/* 124 */       boolean selected = (i == BlockEsp.colorIndex());
/* 125 */       g.method_25294(x, colorRowY() + 2, x + swatchSize, colorRowY() + 2 + swatchSize, BlockEsp.color(i));
/* 126 */       if (selected) frame(g, x - 2, colorRowY(), swatchSize + 4, swatchSize + 4, -1);
/*     */     
/*     */     } 
/* 129 */     String selectionLabel = "Marcados: " + BlockEsp.selectedCount();
/* 130 */     g.method_25303(this.field_22793, selectionLabel, this.panelX + 8, this.panelY + 69, -9051227);
/* 131 */     int clearW = 55;
/* 132 */     int clearX = this.panelX + this.panelW - clearW - 8;
/* 133 */     boolean clearHover = inside(mouseX, mouseY, clearX, this.panelY + 65, clearW, 15);
/* 134 */     g.method_25294(clearX, this.panelY + 65, clearX + clearW, this.panelY + 80, 
/* 135 */         clearHover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 136 */     frame(g, clearX, this.panelY + 65, clearW, 15, VisualTheme.borderColor());
/* 137 */     g.method_25300(this.field_22793, "LIMPAR", clearX + clearW / 2, this.panelY + 68, 
/* 138 */         VisualTheme.accent());
/*     */     
/* 140 */     List<BlockEntry> filtered = filteredBlocks();
/* 141 */     this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, filtered.size() - visibleRows())));
/* 142 */     int end = Math.min(filtered.size(), this.scroll + visibleRows());
/* 143 */     g.method_44379(this.panelX + 4, listTop(), this.panelX + this.panelW - 4, listBottom());
/* 144 */     if (filtered.isEmpty()) {
/* 145 */       g.method_25303(this.field_22793, "Nenhum bloco encontrado.", this.panelX + 10, listTop() + 5, -3091752);
/*     */     } else {
/* 147 */       for (int j = this.scroll; j < end; j++) {
/* 148 */         BlockEntry entry = filtered.get(j);
/* 149 */         int y = listTop() + (j - this.scroll) * 20;
/* 150 */         boolean selected = BlockEsp.isSelected(entry.block);
/* 151 */         boolean hover = inside(mouseX, mouseY, this.panelX + 5, y, this.panelW - 10, 19);
/* 152 */         g.method_25294(this.panelX + 5, y, this.panelX + this.panelW - 5, y + 20 - 1, 
/* 153 */             hover ? VisualTheme.hoverBackground() : VisualTheme.rowBackground());
/* 154 */         class_1799 icon = new class_1799((class_1935)entry.block.method_8389());
/* 155 */         if (!icon.method_7960() && entry.block.method_8389() != class_1802.field_8162) {
/* 156 */           g.method_51445(icon, this.panelX + 8, y + 2);
/*     */         } else {
/* 158 */           g.method_25294(this.panelX + 10, y + 4, this.panelX + 22, y + 16, -10135184);
/* 159 */           frame(g, this.panelX + 10, y + 4, 12, 12, VisualTheme.borderColor());
/*     */         } 
/* 161 */         int boxX = this.panelX + 30;
/* 162 */         int boxY = y + 5;
/* 163 */         g.method_25294(boxX, boxY, boxX + 10, boxY + 10, 
/* 164 */             selected ? VisualTheme.accent() : VisualTheme.panelBackground());
/* 165 */         frame(g, boxX, boxY, 10, 10, 
/* 166 */             selected ? VisualTheme.accent() : VisualTheme.borderColor());
/* 167 */         if (selected) g.method_25303(this.field_22793, "✓", boxX + 1, boxY - 2, -15658984); 
/* 168 */         g.method_25303(this.field_22793, fit(entry.name, this.panelW - 146), this.panelX + 46, y + 2, 
/* 169 */             selected ? -1 : -3091752);
/* 170 */         int idX = this.panelX + this.panelW - 8 - this.field_22793.method_1727(fit(entry.id, 94));
/* 171 */         g.method_25303(this.field_22793, fit(entry.id, 94), idX, y + 2, -6517075);
/*     */       } 
/*     */     } 
/* 174 */     g.method_44380();
/*     */     
/* 176 */     int footerY = this.panelY + this.panelH - 14;
/* 177 */     String footer = "Clique nos blocos para marcar  •  ESC volta  •  " + filtered.size() + "/" + BLOCKS.size();
/* 178 */     g.method_25303(this.field_22793, fit(footer, this.panelW - 16), this.panelX + 8, footerY + 3, -3091752);
/* 179 */     super.method_25394(g, mouseX, mouseY, delta);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(class_11909 event, boolean doubleClick) {
/* 184 */     layout();
/* 185 */     double mx = event.comp_4798(), my = event.comp_4799();
/* 186 */     if (event.method_74245() == 0) {
/* 187 */       if (inside(mx, my, this.panelX + this.panelW - 20, this.panelY + 3, 16, 17)) {
/* 188 */         class_310.method_1551().method_1507(this.parent);
/* 189 */         return true;
/*     */       } 
/* 191 */       int swatchSize = 12;
/* 192 */       int swatchGap = Math.max(2, Math.min(6, (this.panelW - 100 - BlockEsp.colorCount() * swatchSize) / 
/* 193 */             Math.max(1, BlockEsp.colorCount() - 1)));
/* 194 */       for (int i = 0; i < BlockEsp.colorCount(); i++) {
/* 195 */         int x = colorStartX() + i * (swatchSize + swatchGap);
/* 196 */         if (inside(mx, my, x - 2, colorRowY(), swatchSize + 4, swatchSize + 4)) {
/* 197 */           BlockEsp.setColorIndex(i);
/* 198 */           return true;
/*     */         } 
/*     */       } 
/* 201 */       int clearW = 55;
/* 202 */       int clearX = this.panelX + this.panelW - clearW - 8;
/* 203 */       if (inside(mx, my, clearX, this.panelY + 65, clearW, 15)) {
/* 204 */         BlockEsp.clearSelection();
/* 205 */         this.scroll = 0;
/* 206 */         return true;
/*     */       } 
/* 208 */       if (inside(mx, my, this.panelX + 5, listTop(), this.panelW - 10, 
/* 209 */           Math.max(1, listBottom() - listTop()))) {
/* 210 */         List<BlockEntry> filtered = filteredBlocks();
/* 211 */         int index = this.scroll + (int)((my - listTop()) / 20.0D);
/* 212 */         if (index >= 0 && index < filtered.size()) {
/* 213 */           BlockEsp.toggleSelected(((BlockEntry)filtered.get(index)).block);
/* 214 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/* 218 */     return super.method_25402(event, doubleClick);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
/* 223 */     layout();
/* 224 */     if (inside(mouseX, mouseY, this.panelX + 5, listTop(), this.panelW - 10, 
/* 225 */         Math.max(1, listBottom() - listTop()))) {
/* 226 */       int max = Math.max(0, filteredBlocks().size() - visibleRows());
/* 227 */       this.scroll = Math.max(0, Math.min(max, this.scroll - (int)Math.signum(scrollY) * 3));
/* 228 */       return true;
/*     */     } 
/* 230 */     return super.method_25401(mouseX, mouseY, scrollX, scrollY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25404(class_11908 event) {
/* 235 */     if (event.comp_4795() == 256) {
/* 236 */       class_310.method_1551().method_1507(this.parent);
/* 237 */       return true;
/*     */     } 
/* 239 */     return super.method_25404(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25419() {
/* 244 */     class_310.method_1551().method_1507(this.parent);
/*     */   }
/*     */   
/*     */   private static final class BlockEntry {
/*     */     final class_2248 block;
/*     */     final String name;
/*     */     final String id;
/*     */     final String nameLower;
/*     */     final String idLower;
/*     */     
/*     */     BlockEntry(class_2248 block) {
/* 255 */       this.block = block;
/* 256 */       this.id = BlockEsp.blockId(block);
/* 257 */       class_1799 icon = new class_1799((class_1935)block.method_8389());
/* 258 */       this
/* 259 */         .name = (icon.method_7960() || block.method_8389() == class_1802.field_8162) ? this.id : icon.method_7964().getString();
/* 260 */       this.nameLower = this.name.toLowerCase(Locale.ROOT);
/* 261 */       this.idLower = this.id.toLowerCase(Locale.ROOT);
/*     */     }
/*     */     
/* 264 */     String name() { return this.name; } String id() {
/* 265 */       return this.id;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\BlockEspScreen.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */