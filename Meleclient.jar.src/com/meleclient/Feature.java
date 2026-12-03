/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ public final class Feature {
/*     */   public static final int DEFAULT_SPEED_INDEX = 1;
/*     */   public static final int SPEED_LEVEL_COUNT = 5;
/*     */   public static final double FLY_SLIDER_MIN = 0.5D;
/*     */   public static final double FLY_SLIDER_MAX = 8.0D;
/*  12 */   private static final double[] SPEED_MULTIPLIERS = new double[] { 0.5D, 1.0D, 1.5D, 2.0D, 3.0D };
/*     */   
/*     */   public final String id;
/*     */   
/*     */   public final String name;
/*     */   public final String category;
/*     */   public final String description;
/*     */   public final boolean hasModes;
/*     */   public final boolean hasSpeed;
/*     */   public final boolean isAction;
/*     */   public final String primaryModeName;
/*     */   public final String alternateModeName;
/*     */   public final String primaryModeHelp;
/*     */   public final String alternateModeHelp;
/*     */   public boolean enabled = false;
/*     */   public boolean favorite = false;
/*     */   public boolean manual = false;
/*  29 */   public int speedIndex = 1;
/*  30 */   public double sliderSpeed = 1.0D;
/*     */   public class_304 key;
/*     */   
/*     */   public Feature(String id, String name, String category, String description) {
/*  34 */     this(id, name, category, description, false, false, false, "Auto", "Manual", "", "");
/*     */   }
/*     */ 
/*     */   
/*     */   public Feature(String id, String name, String category, String description, boolean hasModes) {
/*  39 */     this(id, name, category, description, hasModes, false, false, "Auto", "Manual", "Auto: usa o item que estiver na hotbar", "Manual: item na mão + olhar para baixo");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Feature(String id, String name, String category, String description, boolean hasModes, boolean hasSpeed) {
/*  47 */     this(id, name, category, description, hasModes, hasSpeed, false, "Auto", "Manual", "Auto: usa o item que estiver na hotbar", "Manual: item na mão + olhar para baixo");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Feature(String id, String name, String category, String description, boolean hasModes, boolean hasSpeed, boolean isAction) {
/*  56 */     this(id, name, category, description, hasModes, hasSpeed, isAction, "Auto", "Manual", "", "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Feature(String id, String name, String category, String description, boolean hasModes, boolean hasSpeed, String primaryModeName, String alternateModeName, String primaryModeHelp, String alternateModeHelp) {
/*  64 */     this(id, name, category, description, hasModes, hasSpeed, false, primaryModeName, alternateModeName, primaryModeHelp, alternateModeHelp);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Feature(String id, String name, String category, String description, boolean hasModes, boolean hasSpeed, boolean isAction, String primaryModeName, String alternateModeName, String primaryModeHelp, String alternateModeHelp) {
/*  72 */     this.id = id;
/*  73 */     this.name = name;
/*  74 */     this.category = category;
/*  75 */     this.description = description;
/*  76 */     this.hasModes = hasModes;
/*  77 */     this.hasSpeed = hasSpeed;
/*  78 */     this.isAction = isAction;
/*  79 */     this.primaryModeName = primaryModeName;
/*  80 */     this.alternateModeName = alternateModeName;
/*  81 */     this.primaryModeHelp = primaryModeHelp;
/*  82 */     this.alternateModeHelp = alternateModeHelp;
/*     */   }
/*     */   
/*     */   public void toggle() {
/*  86 */     if (this.isAction)
/*  87 */       return;  this.enabled = !this.enabled;
/*  88 */     if (this == Features.XRAY) Xray.refresh(); 
/*  89 */     if (this == Features.BLOCK_ESP) BlockEsp.requestScan(); 
/*  90 */     Config.save();
/*  91 */     ClientNotice.featureToggle(class_310.method_1551(), this);
/*     */   }
/*     */   
/*     */   public void toggleFavorite() {
/*  95 */     this.favorite = !this.favorite;
/*  96 */     Config.save();
/*     */   }
/*     */   
/*     */   public void toggleMode() {
/* 100 */     if (!this.hasModes)
/* 101 */       return;  this.manual = !this.manual;
/* 102 */     Config.save();
/*     */   }
/*     */   
/*     */   public void cycleSpeed() {
/* 106 */     if (!this.hasSpeed)
/* 107 */       return;  this.speedIndex = (this.speedIndex + 1) % 5;
/* 108 */     Config.save();
/*     */   }
/*     */   
/*     */   public void increaseSpeed() {
/* 112 */     if (!this.hasSpeed)
/* 113 */       return;  int next = Math.min(this.speedIndex + 1, 4);
/* 114 */     if (next == this.speedIndex)
/* 115 */       return;  this.speedIndex = next;
/* 116 */     Config.save();
/*     */   }
/*     */   
/*     */   public void decreaseSpeed() {
/* 120 */     if (!this.hasSpeed)
/* 121 */       return;  int next = Math.max(this.speedIndex - 1, 0);
/* 122 */     if (next == this.speedIndex)
/* 123 */       return;  this.speedIndex = next;
/* 124 */     Config.save();
/*     */   }
/*     */   
/*     */   public double speedMultiplier() {
/* 128 */     int safeIndex = Math.max(0, Math.min(this.speedIndex, 4));
/* 129 */     return SPEED_MULTIPLIERS[safeIndex];
/*     */   }
/*     */   
/*     */   public String speedName() {
/* 133 */     switch (Math.max(0, Math.min(this.speedIndex, 4))) { case 0: case 1: case 2: case 3:  }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       "3.0x";
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSliderSpeed(double value) {
/* 143 */     double bounded = Math.max(0.5D, Math.min(value, 8.0D));
/* 144 */     this.sliderSpeed = Math.round(bounded * 10.0D) / 10.0D;
/*     */   }
/*     */   
/*     */   public String sliderSpeedName() {
/* 148 */     return String.format(Locale.ROOT, "%.1fx", new Object[] { Double.valueOf(this.sliderSpeed) });
/*     */   }
/*     */   
/*     */   public String modeName() {
/* 152 */     return this.manual ? this.alternateModeName : this.primaryModeName;
/*     */   }
/*     */   
/*     */   public String modeHelpText() {
/* 156 */     return this.manual ? this.alternateModeHelp : this.primaryModeHelp;
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Feature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */