/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5498;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_742;
/*     */ 
/*     */ 
/*     */ public final class Spectate
/*     */ {
/*     */   private static boolean active;
/*     */   private static UUID targetId;
/*  16 */   private static String targetName = "";
/*     */   
/*     */   private static class_5498 previousCameraType;
/*     */ 
/*     */   
/*     */   public static boolean isActive() {
/*  22 */     return active;
/*     */   }
/*     */   
/*     */   public static String targetName() {
/*  26 */     return targetName;
/*     */   }
/*     */   
/*     */   public static boolean isLoaded(UUID uuid) {
/*  30 */     class_310 mc = class_310.method_1551();
/*  31 */     return (findLoadedPlayer(mc, uuid) != null);
/*     */   }
/*     */   
/*     */   public static boolean start(class_310 mc, UUID uuid, String name) {
/*  35 */     if (mc.field_1724 == null || mc.field_1687 == null) return false; 
/*  36 */     if (FreeCam.isActive()) FreeCam.stop(mc); 
/*  37 */     if (mc.field_1724.method_5854() != null) {
/*  38 */       mc.field_1724.method_7353(ClientNotice.literal("Meleclient: saia do veículo antes de iniciar o Spectate."), false);
/*     */       
/*  40 */       return false;
/*     */     } 
/*     */     
/*  43 */     class_742 target = findLoadedPlayer(mc, uuid);
/*  44 */     if (target == null || target == mc.field_1724) {
/*  45 */       mc.field_1724.method_7353(ClientNotice.literal("Meleclient: esse jogador não está carregado no seu cliente; ele precisa estar no seu alcance de renderização."), false);
/*     */       
/*  47 */       return false;
/*     */     } 
/*     */     
/*  50 */     if (!active) previousCameraType = mc.field_1690.method_31044(); 
/*  51 */     targetId = uuid;
/*  52 */     targetName = (name == null || name.isBlank()) ? target.method_5477().getString() : name;
/*  53 */     active = true;
/*  54 */     Features.SPECTATE.enabled = true;
/*  55 */     mc.field_1690.method_31043(class_5498.field_26665);
/*  56 */     mc.method_1504((class_1297)target);
/*  57 */     mc.field_1724.method_18799(class_243.field_1353);
/*  58 */     mc.field_1724.method_7353(ClientNotice.literal("Spectate local: acompanhando " + targetName + ". Use a tecla Spectate (configurável) ou desative no menu para voltar."), false);
/*     */ 
/*     */     
/*  61 */     Config.save();
/*  62 */     return true;
/*     */   }
/*     */   
/*     */   public static void tick(class_310 mc) {
/*  66 */     if (!active)
/*  67 */       return;  if (mc.field_1724 == null || mc.field_1687 == null || targetId == null) {
/*  68 */       stop(mc);
/*     */       
/*     */       return;
/*     */     } 
/*  72 */     class_742 target = findLoadedPlayer(mc, targetId);
/*  73 */     if (target == null || target == mc.field_1724) {
/*  74 */       stop(mc);
/*  75 */       if (mc.field_1724 != null) {
/*  76 */         mc.field_1724.method_7353(ClientNotice.literal("Spectate encerrado: o jogador saiu ou deixou de estar carregado."), false);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  82 */     if (mc.field_1690.method_31044() != class_5498.field_26665) {
/*  83 */       mc.field_1690.method_31043(class_5498.field_26665);
/*     */     }
/*  85 */     if (mc.method_1560() != target) mc.method_1504((class_1297)target); 
/*  86 */     mc.field_1724.method_18799(class_243.field_1353);
/*     */   }
/*     */   
/*     */   public static void stop(class_310 mc) {
/*  90 */     if (!active && !Features.SPECTATE.enabled)
/*  91 */       return;  active = false;
/*  92 */     targetId = null;
/*  93 */     targetName = "";
/*  94 */     if (mc != null) {
/*  95 */       if (mc.field_1724 != null) mc.method_1504((class_1297)mc.field_1724); 
/*  96 */       if (mc.field_1690 != null && previousCameraType != null) {
/*  97 */         mc.field_1690.method_31043(previousCameraType);
/*     */       }
/*     */     } 
/* 100 */     previousCameraType = null;
/* 101 */     Features.SPECTATE.enabled = false;
/* 102 */     Config.save();
/*     */   }
/*     */   
/*     */   private static class_742 findLoadedPlayer(class_310 mc, UUID uuid) {
/* 106 */     if (mc == null || mc.field_1687 == null || uuid == null) return null; 
/* 107 */     class_638 level = mc.field_1687;
/* 108 */     for (class_742 player : level.method_18456()) {
/* 109 */       if (uuid.equals(player.method_5667())) return player; 
/*     */     } 
/* 111 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Spectate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */