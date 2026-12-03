/*     */ package com.meleclient;
/*     */ import com.meleclient.mixin.MinecraftUserAccessor;
/*     */ import com.mojang.authlib.minecraft.UserApiService;
/*     */ import com.mojang.authlib.yggdrasil.ProfileResult;
/*     */ import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.regex.Pattern;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_320;
/*     */ import net.minecraft.class_4844;
/*     */ import net.minecraft.class_5520;
/*     */ import net.minecraft.class_7569;
/*     */ import net.minecraft.class_7574;
/*     */ import net.minecraft.class_7853;
/*     */ 
/*     */ public final class OfflineProfileStore {
/*  29 */   private static final Pattern VALID_NAME = Pattern.compile("[A-Za-z0-9_]{1,16}");
/*  30 */   private static final Path FILE = FabricLoader.getInstance().getConfigDir()
/*  31 */     .resolve("meleclient-offline-profiles.txt");
/*  32 */   private static final Path HISTORY_FILE = FabricLoader.getInstance().getConfigDir()
/*  33 */     .resolve("meleclient-offline-history.tsv");
/*  34 */   private static final List<String> PROFILES = new ArrayList<>();
/*  35 */   private static final List<AccountHistoryEntry> HISTORY = new ArrayList<>(); private static boolean loaded; private static boolean historyLoaded; private static class_320 sessionBeforeOffline;
/*     */   
/*     */   public static final class AccountHistoryEntry extends Record { private final String name;
/*     */     private final long createdAtMillis;
/*     */     
/*  40 */     public AccountHistoryEntry(String name, long createdAtMillis) { this.name = name; this.createdAtMillis = createdAtMillis; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #40	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  40 */       //   0	7	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #40	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #40	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;
/*  40 */       //   0	8	1	o	Ljava/lang/Object; } public long createdAtMillis() { return this.createdAtMillis; }
/*     */      }
/*     */ 
/*     */   
/*     */   public static synchronized List<String> profiles() {
/*  45 */     loadIfNeeded();
/*  46 */     return List.copyOf(PROFILES);
/*     */   }
/*     */   
/*     */   public static synchronized List<AccountHistoryEntry> history() {
/*  50 */     loadHistoryIfNeeded();
/*  51 */     return List.copyOf(HISTORY);
/*     */   }
/*     */   
/*     */   public static boolean isValidName(String name) {
/*  55 */     return (name != null && VALID_NAME.matcher(name.trim()).matches());
/*     */   }
/*     */   
/*     */   public static synchronized boolean add(String rawName) {
/*  59 */     loadIfNeeded();
/*  60 */     loadHistoryIfNeeded();
/*  61 */     if (!isValidName(rawName)) return false; 
/*  62 */     String name = rawName.trim();
/*  63 */     if (PROFILES.stream().anyMatch(existing -> existing.equalsIgnoreCase(name))) return false; 
/*  64 */     PROFILES.add(name);
/*  65 */     save();
/*  66 */     HISTORY.add(0, new AccountHistoryEntry(name, System.currentTimeMillis()));
/*  67 */     saveHistory();
/*  68 */     return true;
/*     */   }
/*     */   
/*     */   public static synchronized void remove(String name) {
/*  72 */     loadIfNeeded();
/*  73 */     loadHistoryIfNeeded();
/*  74 */     PROFILES.removeIf(existing -> existing.equalsIgnoreCase(name));
/*  75 */     save();
/*     */   }
/*     */   
/*     */   public static synchronized void clearAll() {
/*  79 */     loadIfNeeded();
/*  80 */     loadHistoryIfNeeded();
/*  81 */     PROFILES.clear();
/*  82 */     save();
/*     */   }
/*     */   
/*     */   public static synchronized boolean activate(class_310 minecraft, String name) {
/*  86 */     loadIfNeeded();
/*  87 */     loadHistoryIfNeeded();
/*  88 */     if (minecraft == null || minecraft.field_1687 != null || PROFILES
/*  89 */       .stream().noneMatch(profile -> profile.equalsIgnoreCase(name))) return false;
/*     */     
/*  91 */     class_320 offline = new class_320(name, class_4844.method_43344(name), "", Optional.empty(), Optional.empty());
/*  92 */     if (!applySession(minecraft, offline)) return false; 
/*  93 */     if (sessionBeforeOffline == null) sessionBeforeOffline = minecraft.method_1548(); 
/*  94 */     ((MinecraftUserAccessor)minecraft).meleclient$setUser(offline);
/*  95 */     PROFILES.removeIf(existing -> existing.equalsIgnoreCase(name));
/*  96 */     PROFILES.add(0, name);
/*  97 */     save();
/*  98 */     return true;
/*     */   }
/*     */   
/*     */   public static synchronized boolean restorePreviousSession(class_310 minecraft) {
/* 102 */     if (minecraft == null || minecraft.field_1687 != null || sessionBeforeOffline == null) return false; 
/* 103 */     class_320 previous = sessionBeforeOffline;
/* 104 */     if (!applySession(minecraft, previous)) return false; 
/* 105 */     ((MinecraftUserAccessor)minecraft).meleclient$setUser(previous);
/* 106 */     sessionBeforeOffline = null;
/* 107 */     return true;
/*     */   }
/*     */   
/*     */   public static synchronized boolean hasPreviousSession() {
/* 111 */     return (sessionBeforeOffline != null);
/*     */   }
/*     */   
/*     */   private static boolean applySession(class_310 minecraft, class_320 user) {
/*     */     try {
/* 116 */       YggdrasilAuthenticationService auth = new YggdrasilAuthenticationService(minecraft.method_1487());
/* 117 */       UserApiService api = auth.createUserApiService(user.method_1674());
/* 118 */       class_5520 social = new class_5520(minecraft, api);
/* 119 */       class_7853 keyManager = class_7853.method_46532(api, user, minecraft.field_1697
/* 120 */           .toPath());
/* 121 */       class_7574 reporting = class_7574.method_44599(class_7569.method_44586(), api);
/* 122 */       CompletableFuture<ProfileResult> profileFuture = CompletableFuture.supplyAsync(() -> minecraft.method_73361().comp_837().fetchProfile(user.method_44717(), true), 
/*     */           
/* 124 */           (Executor)class_156.method_18349());
/*     */       
/* 126 */       MinecraftUserAccessor accessor = (MinecraftUserAccessor)minecraft;
/* 127 */       accessor.meleclient$setUserApiService(api);
/* 128 */       accessor.meleclient$setPlayerSocialManager(social);
/* 129 */       accessor.meleclient$setProfileKeyPairManager(keyManager);
/* 130 */       accessor.meleclient$setReportingContext(reporting);
/* 131 */       accessor.meleclient$setProfileFuture(profileFuture);
/* 132 */       return true;
/* 133 */     } catch (RuntimeException exception) {
/* 134 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void loadIfNeeded() {
/* 139 */     if (loaded)
/* 140 */       return;  loaded = true;
/*     */     try {
/* 142 */       if (!Files.exists(FILE, new java.nio.file.LinkOption[0]))
/* 143 */         return;  for (Iterator<String> iterator = Files.readAllLines(FILE, StandardCharsets.UTF_8).iterator(); iterator.hasNext(); ) { String line = iterator.next();
/* 144 */         String name = line.trim();
/* 145 */         if (isValidName(name) && PROFILES.stream().noneMatch(p -> p.equalsIgnoreCase(name))) {
/* 146 */           PROFILES.add(name);
/*     */         } }
/*     */     
/* 149 */     } catch (IOException iOException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadHistoryIfNeeded() {
/* 155 */     if (historyLoaded)
/* 156 */       return;  loadIfNeeded();
/* 157 */     historyLoaded = true;
/* 158 */     boolean changed = false;
/*     */     try {
/* 160 */       if (Files.exists(HISTORY_FILE, new java.nio.file.LinkOption[0])) {
/* 161 */         for (String line : Files.readAllLines(HISTORY_FILE, StandardCharsets.UTF_8)) {
/* 162 */           long createdAt; String[] parts = line.split("\\t", 2);
/* 163 */           if (parts.length != 2 || !isValidName(parts[0]))
/*     */             continue; 
/*     */           try {
/* 166 */             createdAt = Long.parseLong(parts[1]);
/* 167 */           } catch (NumberFormatException ignored) {
/* 168 */             createdAt = 0L;
/*     */           } 
/* 170 */           HISTORY.add(new AccountHistoryEntry(parts[0], Math.max(0L, createdAt)));
/*     */         } 
/*     */       }
/* 173 */     } catch (IOException iOException) {}
/*     */ 
/*     */     
/* 176 */     for (Iterator<String> iterator = PROFILES.iterator(); iterator.hasNext(); ) { String name = iterator.next();
/* 177 */       if (HISTORY.stream().noneMatch(entry -> entry.name().equalsIgnoreCase(name))) {
/* 178 */         HISTORY.add(new AccountHistoryEntry(name, 0L));
/* 179 */         changed = true;
/*     */       }  }
/*     */     
/* 182 */     HISTORY.sort((left, right) -> Long.compare(right.createdAtMillis(), left.createdAtMillis()));
/* 183 */     if (changed || !Files.exists(HISTORY_FILE, new java.nio.file.LinkOption[0])) saveHistory(); 
/*     */   }
/*     */   
/*     */   private static void save() {
/*     */     try {
/* 188 */       Files.createDirectories(FILE.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 189 */       Files.write(FILE, (Iterable)PROFILES, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/* 190 */     } catch (IOException iOException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void saveHistory() {
/*     */     try {
/* 197 */       Files.createDirectories(HISTORY_FILE.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/*     */ 
/*     */       
/* 200 */       List<String> lines = HISTORY.stream().map(entry -> entry.name() + "\t" + entry.name()).toList();
/* 201 */       Files.write(HISTORY_FILE, (Iterable)lines, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/* 202 */     } catch (IOException iOException) {}
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\OfflineProfileStore.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */