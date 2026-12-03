/*    */ package com.meleclient;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class AccountHistoryEntry
/*    */   extends Record
/*    */ {
/*    */   private final String name;
/*    */   private final long createdAtMillis;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #40	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #40	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #40	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/meleclient/OfflineProfileStore$AccountHistoryEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public AccountHistoryEntry(String name, long createdAtMillis) {
/* 40 */     this.name = name; this.createdAtMillis = createdAtMillis; } public String name() { return this.name; } public long createdAtMillis() { return this.createdAtMillis; }
/*    */ 
/*    */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\OfflineProfileStore$AccountHistoryEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */