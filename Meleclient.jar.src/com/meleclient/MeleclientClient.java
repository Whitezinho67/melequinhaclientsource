/*     */ package com.meleclient;
/*     */ 
/*     */ import net.fabricmc.api.ClientModInitializer;
/*     */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
/*     */ import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3675;
/*     */ 
/*     */ 
/*     */ public class MeleclientClient
/*     */   implements ClientModInitializer
/*     */ {
/*     */   public static class_304 OPEN_MENU;
/*     */   public static class_304 BOAT_FLIGHT_DESCEND;
/*     */   
/*     */   public void onInitializeClient() {
/*  19 */     Config.load();
/*  20 */     ClientNotice.initialize();
/*  21 */     OfflineAccountsMenu.initialize();
/*  22 */     Xray.refresh();
/*  23 */     EntityEsp.initialize();
/*  24 */     BlockEsp.initialize();
/*  25 */     NoFall.registerServerDamageHook();
/*     */     
/*  27 */     class_304.class_11900 category = class_304.class_11900.method_74698(class_2960.method_60655("meleclient", "main"));
/*     */     
/*  29 */     OPEN_MENU = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.menu_open", class_3675.class_307.field_1668, 261, category));
/*     */ 
/*     */     
/*  32 */     Features.WATER_MLG.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_mlg", class_3675.class_307.field_1668, 74, category));
/*     */     
/*  34 */     Features.BOAT_MLG.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_boat", class_3675.class_307.field_1668, 75, category));
/*     */     
/*  36 */     Features.SLIME_MLG.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_mlg_slime", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  38 */     Features.COBWEB_MLG.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_mlg_cobweb", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  40 */     Features.WIND_CHARGE_MLG.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_mlg_wind_charge", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  42 */     Features.BOAT_FLIGHT.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_boat_flight", class_3675.class_307.field_1668, 66, category));
/*     */     
/*  44 */     BOAT_FLIGHT_DESCEND = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.boat_flight_descend", class_3675.class_307.field_1668, 340, category));
/*     */     
/*  46 */     Features.CLICK_TP.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_click_tp", class_3675.class_307.field_1668, 80, category));
/*     */     
/*  48 */     Features.NO_FALL.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_no_fall", class_3675.class_307.field_1668, 78, category));
/*     */     
/*  50 */     Features.DOUBLE_JUMP.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_djump", class_3675.class_307.field_1668, 72, category));
/*     */     
/*  52 */     Features.FLY.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_fly", class_3675.class_307.field_1668, 85, category));
/*     */     
/*  54 */     Features.SAFE_WALK.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_safe_walk", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  56 */     Features.WATER_WALK.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_water_walk", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  58 */     Features.KILL_AURA.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_kill_aura", class_3675.class_307.field_1668, -1, category)); Features.MELE_BOT.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_mele_bot", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  60 */     Features.PLAYER_GLOW.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_player_glow", class_3675.class_307.field_1668, 71, category));
/*     */     
/*  62 */     Features.SPECTATE.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_spectate", class_3675.class_307.field_1668, 86, category));
/*     */     
/*  64 */     Features.XRAY.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_xray", class_3675.class_307.field_1668, -1, category));
/*     */     
/*  66 */     Features.FREECAM.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_freecam", class_3675.class_307.field_1668, 295, category));
/*     */     
/*  68 */     Features.ESP.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_esp", class_3675.class_307.field_1668, -1, category));
/*     */ 
/*     */     
/*  71 */     ClientTickEvents.START_CLIENT_TICK.register(BoatFlight::tick);
/*  72 */     ClientTickEvents.START_CLIENT_TICK.register(Fly::tick);
/*  73 */     ClientTickEvents.END_CLIENT_TICK.register(MeleclientClient::onTick);
/*  74 */     GiroDeCabecaClient.FEATURE.key = KeyBindingHelper.registerKeyBinding(new class_304("key.meleclient.toggle_giro", class_3675.class_307.field_1668, 89, category));
/*     */   }
/*     */   private static void onTick(class_310 mc) {
/*  77 */     while (OPEN_MENU.method_1436()) {
/*  78 */       if (mc.field_1755 == null) {
/*  79 */         mc.method_1507(new MeleMenuScreen());
/*     */       }
/*     */     } 
/*     */     
/*  83 */     for (Feature f : Features.ALL) {
/*  84 */       if (f.key == null)
/*  85 */         continue;  while (f.key.method_1436()) {
/*  86 */         if (f == Features.SPECTATE) {
/*  87 */           if (Spectate.isActive()) { Spectate.stop(mc); continue; }
/*  88 */            mc.method_1507(new SpectateScreen(mc.field_1755));
/*     */           continue;
/*     */         } 
/*  91 */         f.toggle();
/*     */       } 
/*     */     } 
/*     */     
/*  95 */     AutoMlg.tick(mc);
/*  96 */     NoFall.tick(mc);
/*  97 */     DoubleJump.tick(mc);
/*  98 */     FreeCam.tick(mc);
/*  99 */     Spectate.tick(mc);
/* 100 */     KillAura.tick(mc); MeleBot.tick(mc);
/* 101 */     WaterWalk.tick(mc);
/*     */   }
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\MeleclientClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */