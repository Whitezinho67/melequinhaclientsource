package com.meleclient.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_5520;
import net.minecraft.class_7574;
import net.minecraft.class_7853;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_310.class})
public interface MinecraftUserAccessor {
  @Mutable
  @Accessor("field_1726")
  void meleclient$setUser(class_320 paramclass_320);
  
  @Mutable
  @Accessor("field_26902")
  void meleclient$setUserApiService(UserApiService paramUserApiService);
  
  @Mutable
  @Accessor("field_26842")
  void meleclient$setPlayerSocialManager(class_5520 paramclass_5520);
  
  @Mutable
  @Accessor("field_39068")
  void meleclient$setProfileKeyPairManager(class_7853 paramclass_7853);
  
  @Mutable
  @Accessor("field_39492")
  void meleclient$setReportingContext(class_7574 paramclass_7574);
  
  @Mutable
  @Accessor("field_45899")
  void meleclient$setProfileFuture(CompletableFuture<ProfileResult> paramCompletableFuture);
}


/* Location:              D:\Meleclient.jar!\com\meleclient\mixin\MinecraftUserAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */