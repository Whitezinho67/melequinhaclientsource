/*     */ package com.meleclient;
/*     */ import com.meleclient.alien.AlienBodyModel;
/*     */ import com.meleclient.alien.AlienEyesModel;
/*     */ import com.meleclient.alien.AlienFeatureRenderer;
/*     */ import com.meleclient.alien.AlienRibsModel;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
/*     */ import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
/*     */ import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
/*     */ import net.minecraft.class_10055;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1299;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_2828;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3883;
/*     */ import net.minecraft.class_3887;
/*     */ import net.minecraft.class_5617;
/*     */ import net.minecraft.class_591;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_922;
/*     */ 
/*     */ public final class GiroDeCabecaClient implements ClientModInitializer {
/*  27 */   public static final Feature FEATURE = new Feature("giro_cabeca", "Giro", "Movimento", "Gira rapidamente o personagem; o servidor pode limitar a rotação.");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  33 */   public static final Feature SPIN_360 = new Feature("spin_360", "360*", "Combate", "Gira após atacar um jogador e retorna à mira; sentido aleatório.");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   public static final Feature ET_FEATURE = new Feature("et_3d", "ET 3D", "Visual", "Troca o visual local por um alien 3D no modo escolhido.", true, false, "Todos", "Só eu", "Transforma visualmente todos os jogadores neste cliente.", "Transforma apenas seu personagem, quando ele está visível em terceira pessoa.");
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean wasEnabled;
/*     */ 
/*     */ 
/*     */   
/*     */   private static float angle;
/*     */ 
/*     */ 
/*     */   
/*     */   private static long spin360StartedAt;
/*     */ 
/*     */   
/*  54 */   private static float spin360Direction = 1.0F;
/*     */   
/*     */   private static final long SPIN_360_DURATION_NANOS = 330000000L;
/*     */   
/*     */   public void onInitializeClient() {
/*  59 */     if (!Features.ALL.contains(FEATURE)) {
/*  60 */       Features.ALL.add(FEATURE);
/*     */     }
/*  62 */     if (!Features.ALL.contains(SPIN_360)) {
/*  63 */       Features.ALL.add(SPIN_360);
/*     */     }
/*  65 */     if (!Features.ALL.contains(ET_FEATURE)) {
/*  66 */       Features.ALL.add(ET_FEATURE);
/*     */     }
/*     */     
/*  69 */     EntityModelLayerRegistry.registerModelLayer(AlienBodyModel.LAYER, AlienBodyModel::getTexturedModelData);
/*  70 */     EntityModelLayerRegistry.registerModelLayer(AlienEyesModel.LAYER, AlienEyesModel::getTexturedModelData);
/*  71 */     EntityModelLayerRegistry.registerModelLayer(AlienRibsModel.LAYER, AlienRibsModel::getTexturedModelData);
/*  72 */     LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, renderer, helper, context) -> {
/*     */           if (entityType == class_1299.field_6097) {
/*     */             class_3883<class_10055, class_591> playerContext = (class_3883<class_10055, class_591>)renderer;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             helper.register((class_3887)new AlienFeatureRenderer(playerContext, context.method_32167(AlienBodyModel.LAYER), context.method_32167(AlienEyesModel.LAYER), context.method_32167(AlienRibsModel.LAYER)));
/*     */           } 
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     ClientTickEvents.END_CLIENT_TICK.register(GiroDeCabecaClient::tick);
/*     */   }
/*     */   public static void registerSpinKeyBinding() {
/*     */     try {
/*     */       class_304 menuBinding;
/*  91 */       Field featureKey = Feature.class.getField("key");
/*  92 */       if (featureKey.get(SPIN_360) != null) {
/*     */         return;
/*     */       }
/*  95 */       Object rawMenuBinding = MeleclientClient.class.getField("OPEN_MENU").get(null);
/*  96 */       if (rawMenuBinding instanceof class_304) { menuBinding = (class_304)rawMenuBinding; }
/*  97 */       else { System.err.println("[Meleclient] O atalho do menu ainda não foi inicializado; 360* aguardará.");
/*     */         return; }
/*     */       
/* 100 */       class_304 spinBinding = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_spin_360", class_3675.class_307.field_1668, -1, menuBinding
/*     */ 
/*     */ 
/*     */             
/* 104 */             .method_1423()));
/*     */       
/* 106 */       featureKey.set(SPIN_360, spinBinding);
/* 107 */     } catch (ReflectiveOperationException|RuntimeException exception) {
/* 108 */       System.err.println("[Meleclient] Falha ao registrar bind do 360*: " + exception.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean shouldRenderAlien(class_10055 state) {
/* 113 */     if (!ET_FEATURE.enabled) {
/* 114 */       return false;
/*     */     }
/* 116 */     if (!ET_FEATURE.manual) {
/* 117 */       return true;
/*     */     }
/* 119 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/* 120 */     return (localPlayer != null && state.field_53528 == localPlayer.method_5628());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void triggerSpin360(class_1657 attacker, class_1297 target) {
/* 125 */     class_310 client = class_310.method_1551();
/* 126 */     if (!SPIN_360.enabled || FEATURE.enabled || attacker == null || attacker != client.field_1724 || !(target instanceof class_1657) || target == attacker || spin360StartedAt != 0L) {
/*     */       return;
/*     */     }
/*     */     
/* 130 */     spin360Direction = ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F;
/* 131 */     spin360StartedAt = System.nanoTime();
/*     */   }
/*     */   
/*     */   public static boolean isSpin360Active() {
/* 135 */     return (SPIN_360.enabled && spin360StartedAt != 0L);
/*     */   }
/*     */   
/*     */   private static void tick(class_310 client) {
/* 139 */     class_746 player = client.field_1724;
/* 140 */     if (player == null || client.method_1562() == null) {
/* 141 */       wasEnabled = false;
/* 142 */       spin360StartedAt = 0L;
/*     */       
/*     */       return;
/*     */     } 
/* 146 */     if (spin360StartedAt != 0L) {
/* 147 */       if (!SPIN_360.enabled || FEATURE.enabled) {
/* 148 */         spin360StartedAt = 0L;
/*     */       } else {
/* 150 */         float progress = (float)(System.nanoTime() - spin360StartedAt) / 3.3E8F;
/* 151 */         float yaw = player.method_36454();
/* 152 */         if (progress >= 1.0F) {
/* 153 */           spin360StartedAt = 0L;
/*     */         } else {
/* 155 */           progress = Math.max(0.0F, progress);
/* 156 */           yaw += spin360Direction * 360.0F * progress;
/*     */         } 
/* 158 */         player.method_5847(yaw);
/* 159 */         player.method_5636(yaw);
/* 160 */         client.method_1562().method_52787((class_2596)new class_2828.class_2831(yaw, player
/* 161 */               .method_36455(), player.method_24828(), false));
/*     */         
/* 163 */         if (spin360StartedAt != 0L) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 169 */     if (FEATURE.enabled) {
/* 170 */       if (!wasEnabled) {
/* 171 */         angle = player.method_36454();
/* 172 */         wasEnabled = true;
/*     */       } 
/*     */       
/* 175 */       angle = wrap(angle + 36.0F);
/* 176 */       player.method_5847(angle);
/* 177 */       player.method_5636(angle);
/* 178 */       client.method_1562().method_52787((class_2596)new class_2828.class_2831(angle, player
/* 179 */             .method_36455(), player.method_24828(), false));
/*     */     }
/* 181 */     else if (wasEnabled) {
/* 182 */       float yaw = player.method_36454();
/* 183 */       player.method_5847(yaw);
/* 184 */       player.method_5636(yaw);
/* 185 */       client.method_1562().method_52787((class_2596)new class_2828.class_2831(yaw, player
/* 186 */             .method_36455(), player.method_24828(), false));
/*     */       
/* 188 */       wasEnabled = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static float wrap(float degrees) {
/* 193 */     float wrapped = degrees % 360.0F;
/* 194 */     return (wrapped < 0.0F) ? (wrapped + 360.0F) : wrapped;
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\GiroDeCabecaClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */