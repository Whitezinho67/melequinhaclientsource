/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import java.util.Properties;
/*    */ import net.minecraft.class_1268;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ public final class KillAura {
/* 13 */   private static final double[] RANGES = new double[] { 3.0D, 3.5D, 4.0D, 4.5D, 5.0D, 5.5D, 6.0D };
/* 14 */   private static int rangeIndex = 3;
/*    */ 
/*    */ 
/*    */   
/*    */   public static double range() {
/* 19 */     return RANGES[Math.max(0, Math.min(rangeIndex, RANGES.length - 1))];
/*    */   }
/*    */   
/*    */   public static String rangeName() {
/* 23 */     return String.format(Locale.ROOT, "%.1fm", new Object[] { Double.valueOf(range()) });
/*    */   }
/*    */   
/*    */   public static void cycleRange() {
/* 27 */     rangeIndex = (rangeIndex + 1) % RANGES.length;
/* 28 */     Config.save();
/*    */   }
/*    */   
/*    */   public static void loadOptions(String savedIndex) {
/*    */     try {
/* 33 */       rangeIndex = Math.max(0, Math.min(Integer.parseInt(savedIndex), RANGES.length - 1));
/* 34 */     } catch (NumberFormatException ignored) {
/* 35 */       rangeIndex = 3;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void saveOptions(Properties properties) {
/* 40 */     properties.setProperty("kill_aura.range_index", Integer.toString(rangeIndex));
/*    */   }
/*    */   
/*    */   public static void tick(class_310 mc) {
/* 44 */     if (Features.KILL_AURA.enabled && mc != null && mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null && mc.field_1755 == null)
/*    */     {
/* 46 */       if (!FreeCam.isActive() && !Spectate.isActive()) {
/*    */         
/* 48 */         class_746 self = mc.field_1724;
/* 49 */         if (self.method_29504() || self.method_7325() || self.method_68878() || self
/* 50 */           .method_5854() != null || self.field_3944 == null)
/*    */           return; 
/* 52 */         class_1657 target = findTarget(mc, self);
/* 53 */         if (target == null)
/*    */           return; 
/* 55 */         aimVisiblyAt(self, target);
/* 56 */         if (self.method_7261(0.5F) < 1.0F)
/*    */           return; 
/* 58 */         mc.field_1761.method_2918((class_1657)self, (class_1297)target);
/* 59 */         self.method_6104(class_1268.field_5808);
/*    */         return;
/*    */       }  } 
/*    */   } private static class_1657 findTarget(class_310 mc, class_746 self) {
/* 63 */     class_1657 closest = null;
/* 64 */     double closestDistance = range() * range();
/*    */     
/* 66 */     for (class_1657 candidate : mc.field_1687.method_18456()) {
/* 67 */       if (candidate == self || !candidate.method_5805() || candidate.method_7325() || candidate
/* 68 */         .method_68878() || FriendRegistry.contains(candidate.method_5477().getString())) {
/*    */         continue;
/*    */       }
/*    */       
/* 72 */       double distance = self.method_5858((class_1297)candidate);
/* 73 */       if (distance > closestDistance || !self.method_6057((class_1297)candidate))
/* 74 */         continue;  closest = candidate;
/* 75 */       closestDistance = distance;
/*    */     } 
/* 77 */     return closest;
/*    */   }
/*    */   
/*    */   private static void aimVisiblyAt(class_746 self, class_1657 target) {
/* 81 */     class_243 delta = target.method_5829().method_1005().method_1020(self.method_33571());
/* 82 */     double horizontal = Math.sqrt(delta.field_1352 * delta.field_1352 + delta.field_1350 * delta.field_1350);
/* 83 */     float yaw = (float)(Math.toDegrees(Math.atan2(delta.field_1350, delta.field_1352)) - 90.0D);
/* 84 */     float pitch = (float)-Math.toDegrees(Math.atan2(delta.field_1351, horizontal));
/* 85 */     self.method_36456(yaw);
/* 86 */     self.method_36457(pitch);
/* 87 */     self.method_5847(yaw);
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\KillAura.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */