/*    */ package com.meleclient;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ public final class Features {
/*  7 */   public static final Feature MLG_GROUP = new Feature("mlg_group", "MLGs  ›", "Movimento", "Opções de MLG", false, false, true);
/*    */   
/*  9 */   public static final Feature WATER_MLG = new Feature("mlg", "MLG Água", "MLGs", "Auto ou Manual", true);
/*    */   
/* 11 */   public static final Feature BOAT_MLG = new Feature("boat", "MLG Barco", "MLGs", "Auto ou Manual", true);
/*    */   
/* 13 */   public static final Feature SLIME_MLG = new Feature("mlg_slime", "Bloco de Slime", "MLGs", "Auto ou Manual", true);
/*    */   
/* 15 */   public static final Feature COBWEB_MLG = new Feature("mlg_cobweb", "Teia", "MLGs", "Auto ou Manual", true);
/*    */   
/* 17 */   public static final Feature WIND_CHARGE_MLG = new Feature("mlg_wind_charge", "Bolinha de Vento", "MLGs", "Auto ou Manual", true, false, "Auto", "Manual", "Usa a hotbar", "Item na mão + olhar para baixo");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 23 */   public static final Feature BOAT_FLIGHT = new Feature("boat_flight", "Voo de Barco", "Movimento", "Voe com o barco; ajuste a velocidade no submenu", false, true);
/*    */   
/* 25 */   public static final Feature CLICK_TP = new Feature("click_tp", "Click TP", "Movimento", "Teleporte até o bloco apontado");
/*    */   
/* 27 */   public static final Feature NO_FALL = new Feature("no_fall", "No Fall", "Movimento", "Reduz dano de queda", true, false, "Normal", "Disfarce", "Reduz dano de queda", "Dano visual reduzido");
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 32 */   public static final Feature DOUBLE_JUMP = new Feature("djump", "Double Jump", "Movimento", "Pulos extras no ar");
/*    */   
/* 34 */   public static final Feature FLY = new Feature("fly", "Fly", "Movimento", "Voo com controle de velocidade", false, true);
/*    */   
/* 36 */   public static final Feature SAFE_WALK = new Feature("safe_walk", "Safe Walk", "Movimento", "Evita cair das bordas");
/*    */   
/* 38 */   public static final Feature WATER_WALK = new Feature("water_walk", "Andar na Água", "Movimento", "Mantém você na superfície da água");
/*    */   
/* 40 */   public static final Feature KILL_AURA = new Feature("kill_aura", "Aura Kill", "Combate", "Ataca o jogador visível mais próximo");
/*    */   
/* 42 */   public static final Feature FRIENDS = new Feature("friends", "👥 Friends", "👥 Friends", "Lista local de amigos", false, false, true);
/*    */   
/* 44 */   public static final Feature PLAYER_GLOW = new Feature("player_glow", "Glow", "Player", "Realça jogadores", true, false, "Todos", "Alguns", "Realça todos", "Escolha jogadores e cor");
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 49 */   public static final Feature SPECTATE = new Feature("spectate", "Spectate", "Player", "Veja pela câmera de outro jogador");
/*    */   
/* 51 */   public static final Feature TP_PLAYER = new Feature("tp_player", "Tp Player", "Player", "Escolha um jogador", false, false, true);
/*    */   
/* 53 */   public static final Feature XRAY = new Feature("xray", "Xray", "Visual", "Destaque de minérios");
/*    */   
/* 55 */   public static final Feature ESP = new Feature("esp", "ESP", "Visual", "Caixa e vida dos jogadores");
/*    */   
/* 57 */   public static final Feature BLOCK_ESP = new Feature("block_esp", "Block ESP", "Visual", "Destaca blocos escolhidos através de paredes");
/*    */   
/* 59 */   public static final Feature FREECAM = new Feature("freecam", "FreeCam", "Visual", "Câmera livre em dois modos", true, true, "Glazed", "Mira Livre", "Mira do corpo; mantém a física", "Mira da câmera; alcance validado pelo servidor");
/*    */ 
/*    */   
/*    */   public static final List<Feature> ALL;
/*    */ 
/*    */   
/* 65 */   public static final Feature MELE_BOT = new Feature("mele_bot", "MeleBot", "Combate", "Ataca ao mirar."); static { List<Feature> list = List.of(new Feature[] { FRIENDS, MLG_GROUP, WATER_MLG, BOAT_MLG, SLIME_MLG, COBWEB_MLG, WIND_CHARGE_MLG, BOAT_FLIGHT, CLICK_TP, NO_FALL, DOUBLE_JUMP, FLY, SAFE_WALK, WATER_WALK, KILL_AURA, PLAYER_GLOW, SPECTATE, TP_PLAYER, XRAY, FREECAM, ESP, BLOCK_ESP }); } static { (new ArrayList<>(list)).add(MELE_BOT); ALL = new ArrayList<>(list); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void disableAll() {
/* 73 */     class_310 mc = class_310.method_1551();
/* 74 */     boolean xrayWasEnabled = XRAY.enabled;
/* 75 */     if (FreeCam.isActive()) FreeCam.stop(mc); 
/* 76 */     if (Spectate.isActive()) Spectate.stop(mc); 
/* 77 */     Fly.stop(mc);
/* 78 */     for (Feature feature : ALL) feature.enabled = false; 
/* 79 */     if (xrayWasEnabled) Xray.refresh(); 
/* 80 */     Config.save();
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\Features.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */