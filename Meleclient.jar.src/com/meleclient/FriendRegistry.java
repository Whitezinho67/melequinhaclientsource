/*    */ package com.meleclient;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.TreeMap;
/*    */ import java.util.regex.Pattern;
/*    */ 
/*    */ 
/*    */ public final class FriendRegistry
/*    */ {
/* 11 */   private static final Pattern VALID_NAME = Pattern.compile("[A-Za-z0-9_]{1,16}");
/* 12 */   private static final TreeMap<String, String> FRIENDS = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */ 
/*    */ 
/*    */   
/*    */   public static synchronized void load(String serialized) {
/* 17 */     FRIENDS.clear();
/* 18 */     if (serialized == null || serialized.isBlank())
/* 19 */       return;  for (String candidate : serialized.split(",")) {
/* 20 */       String name = candidate.trim();
/* 21 */       if (VALID_NAME.matcher(name).matches()) FRIENDS.putIfAbsent(name, name); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static synchronized boolean add(String rawName) {
/* 26 */     if (rawName == null) return false; 
/* 27 */     String name = rawName.trim();
/* 28 */     if (!VALID_NAME.matcher(name).matches() || FRIENDS.containsKey(name)) return false; 
/* 29 */     FRIENDS.put(name, name);
/* 30 */     Config.save();
/* 31 */     return true;
/*    */   }
/*    */   
/*    */   public static synchronized boolean remove(String name) {
/* 35 */     if (name == null || FRIENDS.remove(name) == null) return false; 
/* 36 */     Config.save();
/* 37 */     return true;
/*    */   }
/*    */   
/*    */   public static synchronized boolean contains(String name) {
/* 41 */     return (name != null && FRIENDS.containsKey(name.trim()));
/*    */   }
/*    */   
/*    */   public static synchronized List<String> names() {
/* 45 */     return new ArrayList<>(FRIENDS.values());
/*    */   }
/*    */   
/*    */   public static synchronized int size() {
/* 49 */     return FRIENDS.size();
/*    */   }
/*    */   
/*    */   public static synchronized String serialize() {
/* 53 */     return String.join(",", FRIENDS.values());
/*    */   }
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\FriendRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */