/*     */ package com.meleclient;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Locale;
/*     */ import java.util.Properties;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ 
/*     */ public final class Config
/*     */ {
/*  14 */   private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("meleclient.properties");
/*     */ 
/*     */ 
/*     */   
/*     */   public static void load() {
/*     */     try {
/*  20 */       if (Files.exists(FILE, new java.nio.file.LinkOption[0])) {
/*  21 */         Properties p = new Properties();
/*  22 */         InputStream in = Files.newInputStream(FILE, new java.nio.file.OpenOption[0]); 
/*  23 */         try { p.load(in);
/*  24 */           if (in != null) in.close();  } catch (Throwable throwable) { if (in != null)
/*  25 */             try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  VisualTheme.load(p);
/*  26 */         FriendRegistry.load(p.getProperty("friends.names", ""));
/*  27 */         KillAura.loadOptions(p.getProperty("kill_aura.range_index", "3"));
/*  28 */         for (Feature f : Features.ALL) {
/*  29 */           f.favorite = Boolean.parseBoolean(p.getProperty(f.id + ".favorite", "false"));
/*     */           
/*  31 */           f
/*     */             
/*  33 */             .enabled = (f == Features.SPECTATE || f == Features.FREECAM || f == Features.KILL_AURA || f.isAction) ? false : Boolean.parseBoolean(p.getProperty(f.id, "false"));
/*  34 */           if (f.hasModes) {
/*  35 */             String defaultMode = f.primaryModeName.toLowerCase(Locale.ROOT);
/*  36 */             String savedMode = p.getProperty(f.id + ".mode", defaultMode).trim();
/*     */             
/*  38 */             f
/*     */ 
/*     */               
/*  41 */               .manual = (savedMode.equalsIgnoreCase(f.alternateModeName) || (f == Features.FREECAM && savedMode.equalsIgnoreCase("meteor")) || savedMode.equalsIgnoreCase("manual") || savedMode.equalsIgnoreCase("alternate"));
/*     */           } 
/*  43 */           if (f.hasSpeed) {
/*  44 */             String savedSpeed = p.getProperty(f.id + ".speed");
/*  45 */             if (savedSpeed != null) {
/*     */               try {
/*  47 */                 f.speedIndex = Math.max(0, Math.min(
/*  48 */                       Integer.parseInt(savedSpeed), 4));
/*  49 */               } catch (NumberFormatException ignored) {
/*  50 */                 f.speedIndex = 1;
/*     */               } 
/*     */             }
/*     */           } 
/*  54 */           if (f == Features.FLY || f == Features.FREECAM) {
/*  55 */             String savedSliderSpeed = p.getProperty(f.id + ".slider_speed");
/*  56 */             if (savedSliderSpeed != null) {
/*     */               try {
/*  58 */                 f.setSliderSpeed(Double.parseDouble(savedSliderSpeed));
/*  59 */               } catch (NumberFormatException ignored) {
/*  60 */                 f.setSliderSpeed(1.0D);
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*  65 */         PlayerGlow.load(p.getProperty("player_glow.players", ""), p
/*  66 */             .getProperty("player_glow.color", "0"));
/*  67 */         EntityEsp.loadOptions(p);
/*  68 */         BoatFlight.setSmoothServerCorrections(Boolean.parseBoolean(p
/*  69 */               .getProperty("boat_flight.smooth_corrections", "true")));
/*  70 */         BlockEsp.loadOptions(p);
/*     */       } 
/*  72 */     } catch (IOException iOException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static void save() {
/*     */     
/*  78 */     try { Properties p = new Properties();
/*  79 */       VisualTheme.save(p);
/*  80 */       p.setProperty("friends.names", FriendRegistry.serialize());
/*  81 */       KillAura.saveOptions(p);
/*  82 */       for (Feature f : Features.ALL) {
/*     */ 
/*     */         
/*  85 */         boolean persistedEnabled = (f == Features.SPECTATE || f == Features.FREECAM || f == Features.KILL_AURA || f.isAction) ? false : f.enabled;
/*  86 */         p.setProperty(f.id, Boolean.toString(persistedEnabled));
/*  87 */         p.setProperty(f.id + ".favorite", Boolean.toString(f.favorite));
/*  88 */         if (f.hasModes) {
/*  89 */           String mode = f.manual ? f.alternateModeName : f.primaryModeName;
/*  90 */           p.setProperty(f.id + ".mode", mode.toLowerCase(Locale.ROOT));
/*     */         } 
/*  92 */         if (f.hasSpeed) {
/*  93 */           p.setProperty(f.id + ".speed", Integer.toString(f.speedIndex));
/*     */         }
/*  95 */         if (f == Features.FLY || f == Features.FREECAM) {
/*  96 */           p.setProperty(f.id + ".slider_speed", Double.toString(f.sliderSpeed));
/*     */         }
/*     */       } 
/*  99 */       p.setProperty("player_glow.players", PlayerGlow.serializeSelected());
/* 100 */       p.setProperty("player_glow.color", Integer.toString(PlayerGlow.colorIndex()));
/* 101 */       EntityEsp.saveOptions(p);
/* 102 */       p.setProperty("boat_flight.smooth_corrections", Boolean.toString(BoatFlight.smoothServerCorrections()));
/* 103 */       BlockEsp.saveOptions(p);
/* 104 */       OutputStream out = Files.newOutputStream(FILE, new java.nio.file.OpenOption[0]); 
/* 105 */       try { p.store(out, "Meleclient");
/* 106 */         if (out != null) out.close();  } catch (Throwable throwable) { if (out != null)
/* 107 */           try { out.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException) {}
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Config.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */