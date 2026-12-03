package com.meleclient;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class MeleBot {
  public static void tick(class_310 paramclass_310) {
    if (Features.MELE_BOT.enabled && paramclass_310 != null && paramclass_310.field_1687 != null && paramclass_310.field_1761 != null && paramclass_310.field_1755 == null) {
      class_746 class_746 = paramclass_310.field_1724;
      if (class_746 != null && paramclass_310.field_1765 instanceof class_3966 && ((class_3966)paramclass_310.field_1765).method_17782() instanceof class_1657) {
        class_1657 class_1657 = (class_1657)((class_3966)paramclass_310.field_1765).method_17782();
        if (class_1657 != class_746 && class_1657.method_5805() && !FriendRegistry.contains(class_1657.method_5477().getString()) && class_746.method_7261(0.5F) >= 1.0F) {
          paramclass_310.field_1761.method_2918((class_1657)class_746, (class_1297)class_1657);
          class_746.method_6104(class_1268.field_5808);
        } 
      } 
    } 
  }
}


/* Location:              D:\Meleclient.jar!\com\meleclient\MeleBot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */