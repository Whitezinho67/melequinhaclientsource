/*    */ package com.meleclient;
/*    */ 
/*    */ import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
/*    */ import net.minecraft.class_1282;
/*    */ import net.minecraft.class_1309;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_746;
/*    */ import net.minecraft.class_8111;
/*    */ 
/*    */ public final class NoFall
/*    */ {
/* 14 */   private static final ThreadLocal<Boolean> APPLYING_DISGUISE_DAMAGE = ThreadLocal.withInitial(() -> Boolean.valueOf(false));
/*    */ 
/*    */ 
/*    */   
/*    */   public static void registerServerDamageHook() {
/* 19 */     ServerLivingEntityEvents.ALLOW_DAMAGE.register(NoFall::allowFallDamage);
/*    */   }
/*    */ 
/*    */   
/*    */   private static boolean allowFallDamage(class_1309 entity, class_1282 source, float amount) {
/*    */     class_3222 serverPlayer;
/* 25 */     if (!((Boolean)APPLYING_DISGUISE_DAMAGE.get()).booleanValue() && Features.NO_FALL.enabled && amount > 0.0F && source
/*    */ 
/*    */       
/* 28 */       .method_49708(class_8111.field_42345) && entity instanceof class_3222)
/* 29 */     { serverPlayer = (class_3222)entity; }
/* 30 */     else { return true; }
/*    */ 
/*    */     
/* 33 */     class_310 mc = class_310.method_1551();
/* 34 */     if (mc.method_1576() == null || mc.field_1724 == null || 
/* 35 */       !mc.field_1724.method_5667().equals(serverPlayer.method_5667()))
/*    */     {
/* 37 */       return true;
/*    */     }
/*    */     
/* 40 */     if (Features.NO_FALL.manual) {
/*    */       
/* 42 */       APPLYING_DISGUISE_DAMAGE.set(Boolean.valueOf(true));
/*    */       try {
/* 44 */         serverPlayer.method_64397(serverPlayer.method_51469(), source, 1.0F);
/*    */       } finally {
/* 46 */         APPLYING_DISGUISE_DAMAGE.remove();
/*    */       } 
/*    */     } 
/*    */     
/* 50 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean shouldSpoofGround(class_310 mc) {
/* 55 */     if (!Features.NO_FALL.enabled || Features.NO_FALL.manual || mc.field_1724 == null) return false; 
/* 56 */     class_746 class_746 = mc.field_1724;
/* 57 */     if ((class_746.method_31549()).field_7477 || class_746.method_6047().method_7909() instanceof net.minecraft.class_9362) {
/* 58 */       return false;
/*    */     }
/*    */     
/* 61 */     if (Features.FLY.enabled) return true;
/*    */ 
/*    */     
/* 64 */     if (class_746.method_6128()) return false; 
/* 65 */     return ((class_746.method_18798()).field_1351 <= -0.5D);
/*    */   }
/*    */   
/*    */   public static void tick(class_310 mc) {
/* 69 */     class_746 class_746 = mc.field_1724;
/* 70 */     if (!Features.NO_FALL.enabled || class_746 == null || mc.field_1687 == null || class_746
/* 71 */       .method_24828() || class_746.method_5799() || class_746.method_5854() != null) {
/*    */       return;
/*    */     }
/*    */ 
/*    */     
/* 76 */     if (mc.method_1576() != null && Features.NO_FALL.manual && ((class_1657)class_746).field_6017 > 3.0D)
/*    */     {
/* 78 */       ((class_1657)class_746).field_6017 = 4.0D;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\NoFall.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */