/*    */ package com.meleclient;
/*    */ 
/*    */ import com.meleclient.mixin.ScreenWidgetInvoker;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ import java.util.WeakHashMap;
/*    */ import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_364;
/*    */ import net.minecraft.class_4185;
/*    */ import net.minecraft.class_437;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class OfflineAccountsMenu
/*    */ {
/* 20 */   private static final Map<class_437, OfflineAccountsOverlay> OVERLAYS = new WeakHashMap<>();
/*    */   
/*    */   private static boolean initialized;
/*    */ 
/*    */   
/*    */   public static synchronized void initialize() {
/* 26 */     if (initialized)
/* 27 */       return;  initialized = true;
/* 28 */     ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
/*    */           synchronized (OVERLAYS) {
/*    */             for (OfflineAccountsOverlay overlay : OVERLAYS.values()) {
/*    */               overlay.closeForScreenTransition();
/*    */             }
/*    */           } 
/*    */         });
/* 35 */     ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
/*    */           OfflineAccountsOverlay overlay;
/*    */           if (!(screen instanceof net.minecraft.class_429) && !(screen instanceof net.minecraft.class_500)) {
/*    */             removeExistingAccountButtons(screen);
/*    */             return;
/*    */           } 
/*    */           synchronized (OVERLAYS) {
/*    */             overlay = OVERLAYS.get(screen);
/*    */             if (overlay == null) {
/*    */               overlay = new OfflineAccountsOverlay();
/*    */               OVERLAYS.put(screen, overlay);
/*    */             } 
/*    */           } 
/*    */           overlay.register(screen);
/*    */           overlay.attachInput(screen, scaledWidth, scaledHeight);
/*    */           overlay.resetForScreenInit(screen);
/*    */           removeExistingAccountButtons(screen);
/*    */           int x = Math.min(112, Math.max(4, scaledWidth - 82));
/*    */           OfflineAccountsOverlay captured = overlay;
/*    */           class_4185 button = class_4185.method_46430((class_2561)class_2561.method_43470("Contas"), ()).method_46434(x, 8, 74, 20).method_46431();
/*    */           ((ScreenWidgetInvoker)screen).meleclient$addRenderableWidget((class_364)button);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void removeExistingAccountButtons(class_437 screen) {
/* 65 */     List<class_364> old = new ArrayList<>(screen.method_25396());
/* 66 */     for (class_364 child : old) {
/* 67 */       if (child instanceof class_4185) { class_4185 button = (class_4185)child;
/* 68 */         String label = button.method_25369().getString().trim().toLowerCase(Locale.ROOT);
/* 69 */         if (label.equals("contas") || label.equals("accounts") || label.equals("account manager"))
/* 70 */           ((ScreenWidgetInvoker)screen).meleclient$removeWidget(child);  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\OfflineAccountsMenu.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */