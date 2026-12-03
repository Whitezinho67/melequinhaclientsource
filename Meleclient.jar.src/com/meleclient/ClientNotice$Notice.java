/*    */ package com.meleclient;
/*    */ final class Notice extends Record { private final String label;
/*    */   private final String state;
/*    */   private final int stateColor;
/*    */   private final long expiresAt;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/meleclient/ClientNotice$Notice;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/meleclient/ClientNotice$Notice;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/meleclient/ClientNotice$Notice;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/meleclient/ClientNotice$Notice;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/meleclient/ClientNotice$Notice;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #19	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/meleclient/ClientNotice$Notice;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 19 */   private Notice(String label, String state, int stateColor, long expiresAt) { this.label = label; this.state = state; this.stateColor = stateColor; this.expiresAt = expiresAt; } public String label() { return this.label; } public String state() { return this.state; } public int stateColor() { return this.stateColor; } public long expiresAt() { return this.expiresAt; }
/*    */    }


/* Location:              D:\Meleclient.jar!\com\meleclient\ClientNotice$Notice.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */